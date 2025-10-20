package com.example.inrussian.components.auth.register

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.mvikotlin.extensions.coroutines.labels
import com.example.inrussian.stores.auth.register.RegisterStore
import com.example.inrussian.stores.auth.register.RegisterStore.Intent
import com.example.inrussian.utils.asValue
import com.example.inrussian.utils.componentCoroutineScope
import dev.icerock.moko.resources.StringResource
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch

interface RegisterComponent {
    data class State(
        val email: String = "",
        val emailError: StringResource? = null,
        val password: String = "",
        val showPassword: Boolean = false,
        val passwordError: StringResource? = null,
        val confirmPassword: String = "",
        val showConfirmPassword: Boolean = false,
        val confirmPasswordError: StringResource? = null,
    ) {
        val isButtonActive: Boolean
            get() = email.isNotBlank() && emailError == null &&
                    password.isNotBlank() && passwordError == null &&
                    confirmPassword.isNotBlank() && confirmPasswordError == null &&
                    password == confirmPassword
    }

    fun onRegister(email: String, password: String)
    fun onBackClicked()
    fun changeEmail(email: String)
    fun changePassword(password: String)
    fun changeConfirmPassword(confirmPassword: String)
    fun onShowPasswordClick()
    fun onShowConfirmPasswordClick()
    fun onEmailDeleteClick()
    val state: Value<State>
}

sealed class RegisterOutput {
    object AuthenticationSuccess : RegisterOutput()
    object NavigateBack : RegisterOutput()
}

class DefaultRegisterComponent(
    componentContext: ComponentContext,
    private val onOutput: (RegisterOutput) -> Unit,
    private val store: RegisterStore,
) : RegisterComponent, ComponentContext by componentContext {
    @OptIn(ExperimentalCoroutinesApi::class)
    override var state: MutableValue<RegisterComponent.State> =
        MutableValue(RegisterComponent.State())

    val scope = componentCoroutineScope()

    init {
        scope.launch {
            store.labels.collect {
                when (it) {
                    RegisterStore.Label.SubmittedSuccessfully ->
                        onOutput(RegisterOutput.AuthenticationSuccess)
                }
            }
        }
    }

    override fun onRegister(email: String, password: String) {
        store.accept(Intent.UpdateRegister(state.value))
        store.accept(Intent.SignUpClick)
    }

    override fun onBackClicked() {
        onOutput(RegisterOutput.NavigateBack)
    }

    override fun changeEmail(email: String) {
        state.value = state.value.copy(email = email)
    }

    override fun changePassword(password: String) {
        state.value = state.value.copy(password = password)
    }

    override fun changeConfirmPassword(confirmPassword: String) {
        state.value = state.value.copy(confirmPassword = confirmPassword)
    }

    override fun onShowPasswordClick() {
        state.value = state.value.copy(showPassword = !state.value.showPassword)
    }

    override fun onShowConfirmPasswordClick() {
        state.value = state.value.copy(showConfirmPassword = !state.value.showConfirmPassword)
    }

    override fun onEmailDeleteClick() {
        state.value = state.value.copy(email = "")
    }
}