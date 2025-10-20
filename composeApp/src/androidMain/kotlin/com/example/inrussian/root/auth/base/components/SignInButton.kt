package com.example.inrussian.root.auth.base.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.inrussian.ui.theme.Orange
import com.example.inrussian.ui.theme.components.BaseButton
import inrussian.composeapp.generated.resources.Res
import inrussian.composeapp.generated.resources.sign_in
import org.jetbrains.compose.resources.stringResource

@Composable
fun SignInButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    BaseButton(
        text = stringResource(Res.string.sign_in),
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            contentColor = Color.White
        ).copy(containerColor = Orange, disabledContainerColor = Orange.copy(alpha = 0.8f)),
    )
}
