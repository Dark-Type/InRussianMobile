package com.example.inrussian.stores.auth.register

import co.touchlab.kermit.Logger
import com.arkivanov.mvikotlin.core.store.Reducer
import com.arkivanov.mvikotlin.core.store.SimpleBootstrapper
import com.arkivanov.mvikotlin.core.store.Store
import com.arkivanov.mvikotlin.core.store.StoreFactory
import com.arkivanov.mvikotlin.extensions.coroutines.CoroutineExecutor
import com.example.inrussian.components.main.profile.UserProfile
import com.example.inrussian.domain.Validator
import com.example.inrussian.models.ErrorType
import com.example.inrussian.models.RegisterError
import com.example.inrussian.models.models.auth.LoginModel
import com.example.inrussian.models.models.auth.RegisterModel
import com.example.inrussian.models.models.auth.SystemLanguage
import com.example.inrussian.repository.auth.AuthRepository
import com.example.inrussian.repository.main.user.UserRepository
import com.example.inrussian.stores.auth.register.RegisterStore.Action
import com.example.inrussian.stores.auth.register.RegisterStore.Intent
import com.example.inrussian.stores.auth.register.RegisterStore.Label
import com.example.inrussian.stores.auth.register.RegisterStore.Msg
import com.example.inrussian.stores.auth.register.RegisterStore.Msg.Confirm
import com.example.inrussian.stores.auth.register.RegisterStore.Msg.*
import com.example.inrussian.stores.auth.register.RegisterStore.State
import com.example.inrussian.utils.ErrorDecoder
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.datetime.atStartOfDayIn
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atStartOfDayIn
import org.openapitools.client.models.UserProfileModel
import kotlin.time.Clock.System.now
import kotlin.time.ExperimentalTime

class RegisterStoreFactory(
    private val storeFactory: StoreFactory,
    private val errorDecoder: ErrorDecoder,
    private val validator: Validator,
    private val authRepository: AuthRepository,
    private val userRepository: UserRepository,
) {
    fun create(): RegisterStore =
        object : RegisterStore, Store<Intent, State, Label> by storeFactory.create(
            name = "RegisterStore",
            initialState = State(),
            bootstrapper = SimpleBootstrapper(),
            executorFactory = ::ExecutorImpl,
            reducer = ReducerImpl,
        ) {

        }

    private inner class ExecutorImpl : CoroutineExecutor<Intent, Action, State, Msg, Label>() {

        override fun executeAction(action: Action) {
        }

        @OptIn(ExperimentalTime::class)
        override fun executeIntent(intent: Intent) {
            scope.launch {
                Logger.d { state().toString() }
                when (intent) {
                    Intent.SignUpClick -> {
                        scope.launch {
                            val state = state()

                            try {
                                dispatch(Msg.Loading)
                                state.registerState?.let {
                                    validator.validateEmail(state.registerState.email)
                                    validator.validatePassword(state.registerState.password)
                                    validator.validateConfirmPassword(
                                        state.registerState.password,
                                        state.registerState.confirmPassword
                                    )
                                    Logger.d { "start response" }

                                    val response = authRepository.login(
                                        LoginModel(
                                            email = state.registerState.email,
                                            password = state.registerState.password
                                        )
                                    )
                                }

                            } catch (e: ErrorType) {

                            }
                        }
                    }

                    is Intent.UpdateCitizenship -> {
                        dispatch(UpdateCitizenship(intent.state))
                    }

                    is Intent.UpdateEducation -> {
                        dispatch(UpdateEducation(intent.state))
                        scope.launch {
                            val state = state()

                            try {

                                val token = authRepository.register(
                                    RegisterModel(
                                        email = state.registerState?.email ?: "",
                                        password = state.registerState?.password ?: "",
                                        phone = state.personalDataState?.phoneNumber,
                                        systemLanguage = SystemLanguage.valueOf(
                                            state.languageState?.selectedLanguage ?: "RUSSIAN"
                                        )
                                    )
                                )
                                authRepository.setToken(token.accessToken)
                                authRepository.saveRefreshToken(token.refreshToken)

                                delay(500)

                                Logger.d { "start response: " }
                                val newUser = UserProfile(
                                    surname = state.personalDataState?.surname ?: "",
                                    name = state.personalDataState?.name ?: "",
                                    patronymic = state.personalDataState?.patronymic,
                                    gender = UserProfileModel.Gender.valueOf(
                                        state.personalDataState?.gender?.name ?: ""
                                    ),
                                    dob = state.personalDataState?.birthDate?.let { parseToIso(it) }
                                        ?: "",
                                    dor = now().toString(),
                                    citizenship = state.citizenshipState?.citizenship,
                                    nationality = state.citizenshipState?.nationality,
                                    countryOfResidence = state.citizenshipState?.countryOfResidence,
                                    cityOfResidence = state.citizenshipState?.cityOfResidence,
                                    countryDuringEducation = state.citizenshipState?.countryDuringEducation,
                                    periodSpent = UserProfileModel.PeriodSpent.valueOf(
                                        state.citizenshipState?.timeSpentInRussia?.name ?: ""
                                    ),
                                    kindOfActivity = state.educationState?.kindOfActivity,
                                    education = state.educationState?.education,
                                    purposeOfRegister = state.educationState?.purposeOfRegistration,
                                    email = state.registerState?.email ?: ""
                                )
                                Logger.d { newUser.toString() }
                                Logger.d {
                                    userRepository.createProfile(
                                        newUser
                                    ).toString()
                                }

                                publish(Label.SubmittedSuccessfully)

                            } catch (e: ErrorType) {
                                Logger.d { "error: $e" }
                            } catch (e: Exception) {
                                Logger.d { e.message.toString() }
                            }
                        }
                    }

                    is Intent.UpdateLanguage -> dispatch(UpdateLanguage(intent.state))
                    is Intent.UpdatePersonalData -> {
                        Logger.d { "UpdatePersonalData : ${intent.state}" }
                        dispatch(UpdatePersonalData(intent.state))
                    }

                    is Intent.UpdateRegister -> dispatch(UpdateRegister(intent.state))
                }
            }
        }

    }


    private object ReducerImpl : Reducer<State, Msg> {
        override fun State.reduce(msg: Msg): State = when (msg) {
            Confirm -> copy(loading = true)
            is UpdateCitizenship -> copy(citizenshipState = msg.state)
            is UpdateEducation -> copy(educationState = msg.state)
            is UpdateLanguage -> copy(languageState = msg.state)
            is UpdatePersonalData -> copy(personalDataState = msg.state)
            Loading -> copy(loading = false)
            is UpdateRegister -> copy(registerState = msg.state)
        }
    }

    private companion object {

        @OptIn(ExperimentalTime::class)
        fun parseToIso(input: String): String {
            val parts = input.split("-")
            require(parts.size == 3) { "Неверный формат даты: $input" }

            val day = parts[0].toInt()
            val month = parts[1].toInt()
            val year = parts[2].toInt()

            val localDate = LocalDate(year, month, day)

            val instant = localDate.atStartOfDayIn(TimeZone.UTC)

            return instant.toString()
        }
    }
}
