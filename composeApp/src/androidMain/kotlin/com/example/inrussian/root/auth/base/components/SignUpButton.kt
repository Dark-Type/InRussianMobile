package com.example.inrussian.root.auth.base.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.inrussian.ui.theme.Blue
import com.example.inrussian.ui.theme.LightBlue
import com.example.inrussian.ui.theme.components.BaseButton
import inrussian.composeapp.generated.resources.Res
import inrussian.composeapp.generated.resources.sign_up
import org.jetbrains.compose.resources.stringResource

@Composable
fun SignUpButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    BaseButton(
        text = stringResource(Res.string.sign_up),
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        ButtonDefaults.buttonColors(
            contentColor = Color.White
        ).copy(containerColor = Blue, disabledContainerColor = LightBlue.copy(alpha = 0.8f)),
    )
}
