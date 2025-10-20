package com.example.inrussian.root.auth.register

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.arkivanov.decompose.value.MutableValue
import com.example.inrussian.components.auth.register.RegisterComponent
import com.example.inrussian.ui.theme.components.BackButton
import com.example.inrussian.ui.theme.components.CommonButton
import com.example.inrussian.ui.theme.components.CommonTextField
import inrussian.composeapp.generated.resources.Res
import inrussian.composeapp.generated.resources.cancel
import inrussian.composeapp.generated.resources.confirm_password
import inrussian.composeapp.generated.resources.email
import inrussian.composeapp.generated.resources.eye_off
import inrussian.composeapp.generated.resources.eye_show
import inrussian.composeapp.generated.resources.password
import inrussian.composeapp.generated.resources.placeholder
import inrussian.composeapp.generated.resources.sign_up
import com.example.inrussian.ui.theme.LocalExtraColors
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource

@Composable
fun RegisterUi(component: RegisterComponent) {
    val state by component.state.subscribeAsState()

    val context = LocalContext.current
    val currentColors = LocalExtraColors.current

    Column(
        modifier = Modifier
            .background(currentColors.baseBackground)
            .padding(horizontal = 16.dp)
    ) {
        BackButton(enable = true, onClick = component::onBackClicked)

        Image(
            painter = painterResource(
                resource = Res.drawable.placeholder
            ),
            contentDescription = "",
            modifier = Modifier.weight(1f)
        )


        CommonTextField(
            value = state.email,
            onValueChange = component::changeEmail,
            label = stringResource(Res.string.email),
            icon = if (state.email.isBlank()) null
            else vectorResource(Res.drawable.cancel),
            onIconClick = component::onEmailDeleteClick,
            error = state.emailError?.getString(context)
        )

        CommonTextField(
            value = state.password,
            onValueChange = component::changePassword,
            label = stringResource(Res.string.password),
            icon = if (state.password.isBlank()) null
            else if (state.showPassword) vectorResource(Res.drawable.eye_off)
            else vectorResource(Res.drawable.eye_show),
            onIconClick = component::onShowPasswordClick,
            visualTransformation = if (!state.showPassword) PasswordVisualTransformation() else null,

            error = state.passwordError?.getString(context)
        )

        CommonTextField(
            value = state.confirmPassword,
            onValueChange = component::changeConfirmPassword,
            label = stringResource(Res.string.confirm_password),
            icon = if (state.confirmPassword.isBlank()) null
            else if (state.showConfirmPassword) vectorResource(Res.drawable.eye_off)
            else vectorResource(Res.drawable.eye_show),
            onIconClick = component::onShowConfirmPasswordClick,
            visualTransformation = if (!state.showConfirmPassword)
                PasswordVisualTransformation()
            else null,
            error = state.confirmPasswordError?.getString(context)
        )
        Spacer(modifier = Modifier.height(20.dp))

        CommonButton(
            onClick = { component.onRegister(state.email, state.password) },
            text = stringResource(Res.string.sign_up),
            enable = state.isButtonActive
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}

class RegisterUi : RegisterComponent {
    override fun onRegister(email: String, password: String) {
        TODO("Not yet implemented")
    }

    override fun onBackClicked() {
        TODO("Not yet implemented")
    }

    override fun changeEmail(email: String) {
        TODO("Not yet implemented")
    }

    override fun changePassword(password: String) {
        TODO("Not yet implemented")
    }

    override fun changeConfirmPassword(confirmPassword: String) {
        TODO("Not yet implemented")
    }

    override fun onShowPasswordClick() {
        TODO("Not yet implemented")
    }

    override fun onShowConfirmPasswordClick() {
        TODO("Not yet implemented")
    }

    override fun onEmailDeleteClick() {
        TODO("Not yet implemented")
    }

    override val state = MutableValue(RegisterComponent.State())

    @Preview(showBackground = true, showSystemUi = true)
    @Composable
    fun PreviewRegisterUi() {
        RegisterUi(this)
    }
}
