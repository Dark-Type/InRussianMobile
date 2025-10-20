package com.example.inrussian.root.auth.base

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.inrussian.components.auth.base.BaseAuthComponent
import com.example.inrussian.root.auth.base.components.AuthBaseDivider
import com.example.inrussian.root.auth.base.components.SignInButton
import com.example.inrussian.root.auth.base.components.SignUpButton
import com.example.inrussian.root.auth.base.components.SingInWithVkButton
import com.example.inrussian.root.auth.base.components.SingInWithYaButton
import com.example.inrussian.root.auth.components.AuthPlaceholder

@Composable
fun BaseAuthUi(component: BaseAuthComponent) {

    Column(
        modifier = Modifier
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        AuthPlaceholder()

        SignUpButton(onClick = component::onRegisterClicked)

        Spacer(modifier = Modifier.height(14.dp))

        SignInButton(component::onLoginClicked)

        AuthBaseDivider()

        SingInWithVkButton(
            onClick = component::onVkClicked
        )

        Spacer(modifier = Modifier.height(14.dp))

        SingInWithYaButton(
            onClick = component::onYandexClicked
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}

class BaseAuth() : BaseAuthComponent {


    @Composable
    @Preview(showBackground = true, showSystemUi = true)
    fun PreviewBaseAuthUi() {
        BaseAuthUi(this)
    }

    override fun onLoginClicked() {
        TODO("Not yet implemented")
    }

    override fun onRegisterClicked() {
        TODO("Not yet implemented")
    }

    override fun onVkClicked() {
        TODO("Not yet implemented")
    }

    override fun onYandexClicked() {
        TODO("Not yet implemented")
    }
}
