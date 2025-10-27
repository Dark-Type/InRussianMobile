package com.example.inrussian.stores.auth.login

import co.touchlab.kermit.Logger
import com.arkivanov.mvikotlin.core.store.Reducer
import com.arkivanov.mvikotlin.core.store.SimpleBootstrapper
import com.arkivanov.mvikotlin.core.store.Store
import com.arkivanov.mvikotlin.core.store.StoreFactory
import com.arkivanov.mvikotlin.extensions.coroutines.CoroutineExecutor
import com.example.inrussian.domain.models.ErrorType
import com.example.inrussian.domain.models.LoginError
import com.example.inrussian.domain.models.models.auth.LoginModel
import com.example.inrussian.repository.auth.AuthRepository
import com.example.inrussian.utils.ErrorDecoder
import kotlinx.coroutines.launch
import org.example.library.SharedRes

class LoginStoreFactory(
    private val storeFactory: StoreFactory,
    private val errorDecoder: ErrorDecoder,
    private val repository: AuthRepository,
) {
    fun create(): LoginStore =
        object : LoginStore,
            Store<LoginStore.Intent, LoginStore.State, LoginStore.Label> by storeFactory.create(
                name = "LoginStore",
                initialState = LoginStore.State(),
                bootstrapper = SimpleBootstrapper(),
                executorFactory = ::ExecutorImpl,
                reducer = ReducerImpl,
            ) {}

    private inner class ExecutorImpl :
        CoroutineExecutor<LoginStore.Intent, LoginStore.Action, LoginStore.State, LoginStore.Msg, LoginStore.Label>() {

        override fun executeAction(action: LoginStore.Action) {
        }

        override fun executeIntent(intent: LoginStore.Intent) {
            when (intent) {
                LoginStore.Intent.LoginClick -> {
                    scope.launch {
                        val state = state()
                        try {
                            try {
                                dispatch(LoginStore.Msg.Loading)
                                Logger.i {
                                    LoginModel(
                                        email = state.email,
                                        password = state.password
                                    ).toString()
                                }
                                val token = repository.login(
                                    LoginModel(
                                        email = state.email,
                                        password = state.password
                                    )
                                )
                                Logger.d { "token got" }
                                repository.setToken(token.accessToken)
                                Logger.d { "token saved" }
                                repository.saveRefreshToken(token.refreshToken)
                                Logger.d { "refresh token saved" }

                                publish(LoginStore.Label.SubmittedSuccessfully)

                            } catch (e: ErrorType) {
                                Logger.i { e.message.toString() }
                                if (e is LoginError) {
                                    when (e) {
                                        ErrorType.InvalidEmail -> dispatch(
                                            LoginStore.Msg.EmailError(
                                                errorDecoder.decode(
                                                    e
                                                )
                                            )
                                        )

                                        ErrorType.InvalidPassword -> dispatch(
                                            LoginStore.Msg.PasswordError(
                                                errorDecoder.decode(
                                                    e
                                                )
                                            )
                                        )

                                        ErrorType.UnAuthorize -> dispatch(
                                            LoginStore.Msg.PasswordError(
                                                errorDecoder.decode(
                                                    e
                                                )
                                            )
                                        )
                                    }
                                }
                                publish(LoginStore.Label.SubmissionFailed)

                            }
                        } catch (e: Throwable) {
                            Logger.i { e.message.toString() }
                            dispatch(
                                LoginStore.Msg.EmailError(
                                    SharedRes.strings.invalid_email
                                )
                            )
                        }
                        dispatch(LoginStore.Msg.FinishLoading)

                    }
                }

                is LoginStore.Intent.EmailChange -> {
                    Logger.i { "changeEmail" }
                    dispatch(LoginStore.Msg.EmailChanged(intent.email))
                }

                LoginStore.Intent.EmailImageClick -> dispatch(LoginStore.Msg.EmailChanged(""))
                is LoginStore.Intent.PasswordChange -> dispatch(
                    LoginStore.Msg.PasswordChanged(
                        intent.password
                    )
                )

                LoginStore.Intent.PasswordImageClick -> dispatch(LoginStore.Msg.PasswordTransform)
            }
        }
    }


    private object ReducerImpl : Reducer<LoginStore.State, LoginStore.Msg> {
        override fun LoginStore.State.reduce(msg: LoginStore.Msg): LoginStore.State = when (msg) {
            LoginStore.Msg.Confirm -> copy(loading = true)
            is LoginStore.Msg.EmailChanged -> {
                Logger.i { "changeEmail2" }
                copy(
                    email = msg.email,
                    emailError = null,
                )
            }

            is LoginStore.Msg.EmailError -> copy(emailError = msg.messageId)
            LoginStore.Msg.Loading -> copy(
                loading = true, emailError = null, passwordError = null,
            )

            is LoginStore.Msg.PasswordChanged -> copy(
                password = msg.password,
                passwordError = null,
            )

            is LoginStore.Msg.PasswordError -> copy(passwordError = msg.messageId)

            LoginStore.Msg.PasswordTransform -> copy(showPassword = !showPassword)
            LoginStore.Msg.DeleteEmail -> copy(email = "")
            LoginStore.Msg.FinishLoading -> copy(loading = false)
        }
    }


    companion object {
        private const val TAG = "AuthStoreFactory"
    }
}