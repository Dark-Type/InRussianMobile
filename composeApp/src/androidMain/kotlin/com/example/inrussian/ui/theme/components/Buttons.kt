package com.example.inrussian.ui.theme.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inrussian.ui.theme.DarkGrey
import com.example.inrussian.ui.theme.Orange
import inrussian.composeapp.generated.resources.Res
import inrussian.composeapp.generated.resources.back_arrow
import inrussian.composeapp.generated.resources.front_arror
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.vectorResource


@Composable
fun CommonButton(
    text: String,
    enable: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Button(
        onClick = onClick,
        enabled = enable,
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Orange,
            disabledContainerColor = DarkGrey
        ), modifier = modifier.fillMaxWidth()
    ) {
        Text(text, Modifier.padding(vertical = 6.dp), color = Color.White)
    }
}

@Composable
fun BackButton(enable: Boolean, onClick: () -> Unit) {
    IconButton({ if (enable) onClick() }) {
        Icon(
            vectorResource(Res.drawable.back_arrow),
            "",
            tint = if (enable) Orange else DarkGrey.copy(alpha = 0.8f)
        )
    }
}


@Composable
fun ContinueButton(enable: Boolean, onClick: () -> Unit) {

    IconButton({ if (enable) onClick() }) {
        Icon(
            vectorResource(Res.drawable.front_arror),
            "",
            tint = if (enable) Orange else DarkGrey.copy(alpha = 0.8f)
        )
    }
}

@Composable
fun BaseButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    colors: ButtonColors = ButtonDefaults.buttonColors(),
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        colors = colors,
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(text, fontSize = 16.sp, modifier = Modifier.padding(vertical = 4.dp))
    }
}

@Composable
fun BaseButton(
    text: String,
    onClick: () -> Unit,
    icon: DrawableResource,
    modifier: Modifier = Modifier,
    colors: ButtonColors = ButtonDefaults.buttonColors(),
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        colors = colors,
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text, fontSize = 16.sp, modifier = Modifier.padding(vertical = 4.dp))
            Spacer(Modifier.width(14.dp))
            Icon(
                painter = painterResource(icon),
                contentDescription = "",
                modifier = Modifier.size(24.dp),
                tint = Color.Unspecified
            )
        }
    }
}
