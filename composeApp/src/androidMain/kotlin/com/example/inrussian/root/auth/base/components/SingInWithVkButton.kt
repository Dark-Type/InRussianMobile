package com.example.inrussian.root.auth.base.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.inrussian.ui.theme.LightBlue
import com.example.inrussian.ui.theme.components.BaseButton
import inrussian.composeapp.generated.resources.Res
import inrussian.composeapp.generated.resources.sign_in_with_vk
import inrussian.composeapp.generated.resources.vk
import org.jetbrains.compose.resources.stringResource

@Composable
fun SingInWithVkButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    BaseButton(
        text = stringResource(Res.string.sign_in_with_vk),
        onClick = onClick,
        icon = Res.drawable.vk,
        colors = ButtonDefaults.buttonColors(
            contentColor = Color.White
        ).copy(
            containerColor = LightBlue,
            disabledContainerColor = LightBlue.copy(alpha = 0.8f)
        ),
        modifier = modifier.fillMaxWidth()
    )
}
