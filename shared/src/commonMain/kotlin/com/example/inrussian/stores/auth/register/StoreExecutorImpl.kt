package com.example.inrussian.stores.auth.register

import co.touchlab.kermit.Logger
import com.arkivanov.mvikotlin.extensions.coroutines.CoroutineExecutor
import com.example.inrussian.domain.Validator
import com.example.inrussian.domain.models.ErrorType
import com.example.inrussian.domain.models.models.auth.LoginModel
import com.example.inrussian.domain.statesToRegisterModel
import com.example.inrussian.domain.statesToUserProfile
import com.example.inrussian.repository.auth.AuthRepository
import com.example.inrussian.repository.main.user.UserRepository
import com.example.inrussian.stores.auth.register.RegisterStore.Action
import com.example.inrussian.stores.auth.register.RegisterStore.Intent
import com.example.inrussian.stores.auth.register.RegisterStore.Label
import com.example.inrussian.stores.auth.register.RegisterStore.Msg
import com.example.inrussian.stores.auth.register.RegisterStore.Msg.Loading
import com.example.inrussian.stores.auth.register.RegisterStore.Msg.UpdateCitizenship
import com.example.inrussian.stores.auth.register.RegisterStore.Msg.UpdateEducation
import com.example.inrussian.stores.auth.register.RegisterStore.Msg.UpdateLanguage
import com.example.inrussian.stores.auth.register.RegisterStore.Msg.UpdatePersonalData
import com.example.inrussian.stores.auth.register.RegisterStore.Msg.UpdateRegister
import com.example.inrussian.stores.auth.register.RegisterStore.State
import com.example.inrussian.utils.ErrorDecoder
import kotlinx.coroutines.launch
import kotlin.time.ExperimentalTime

class StoreExecutorImpl(
    private val errorDecoder: ErrorDecoder,
    private val validator: Validator,
    private val authRepository: AuthRepository,
    private val userRepository: UserRepository,
) : CoroutineExecutor<Intent, Action, State, Msg, Label>() {

    override fun executeAction(action: Action) {
    }

    @OptIn(ExperimentalTime::class)
    override fun executeIntent(intent: Intent) {
        scope.launch {
            when (intent) {
                Intent.SignUpClick -> {
                    scope.launch {
                        val state = state()

                        try {
                            dispatch(Loading)
                            state.registerState?.let {
                                validator.validateEmail(state.registerState.email)
                                validator.validatePassword(state.registerState.password)
                                validator.validateConfirmPassword(
                                    state.registerState.password,
                                    state.registerState.confirmPassword
                                )

                                authRepository.login(
                                    LoginModel(
                                        email = state.registerState.email,
                                        password = state.registerState.password
                                    )
                                )
                                updateUser()
                            }

                        } catch (e: ErrorType) {
                            errorDecoder.decode(e)
                        }
                    }
                }

                is Intent.UpdateCitizenship -> {
                    dispatch(UpdateCitizenship(intent.state))
                }

                is Intent.UpdateEducation -> {
                    dispatch(UpdateEducation(intent.state))

                }

                is Intent.UpdateLanguage -> dispatch(UpdateLanguage(intent.state))
                is Intent.UpdatePersonalData -> {
                    dispatch(UpdatePersonalData(intent.state))
                }

                is Intent.UpdateRegister -> dispatch(UpdateRegister(intent.state))
            }
        }
    }

    private fun updateUser() {
        scope.launch {
            val state = state()

            try {
                if (listOf(
                        state.registerState,
                        state.citizenshipState,
                        state.educationState,
                        state.languageState,
                        state.personalDataState
                    ).any { it != null }
                ) {
                    val token = authRepository.register(
                        statesToRegisterModel(
                            registerState = state.registerState!!,
                            personalDataState = state.personalDataState!!,
                            languageState = state.languageState!!,
                        )
                    )
                    authRepository.setToken(token.accessToken)
                    authRepository.saveRefreshToken(token.refreshToken)
                    val newUser = statesToUserProfile(
                        registerState = state.registerState,
                        educationState = state.educationState!!,
                        personalDataState = state.personalDataState,
                        citizenshipState = state.citizenshipState!!
                    )
                    Logger.d { newUser.toString() }
                    Logger.d {
                        userRepository.createProfile(
                            newUser
                        ).toString()
                    }

                    publish(Label.SubmittedSuccessfully)
                }

            } catch (e: ErrorType) {
                Logger.d { "error: $e" }
            } catch (e: Exception) {
                Logger.d { e.message.toString() }
            }
        }
    }


}