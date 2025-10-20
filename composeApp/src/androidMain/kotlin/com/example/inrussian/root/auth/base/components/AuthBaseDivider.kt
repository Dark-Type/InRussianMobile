package com.example.inrussian.root.auth.base.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.inrussian.ui.theme.LocalExtraColors
import inrussian.composeapp.generated.resources.Res
import inrussian.composeapp.generated.resources.enter_with_ss
import org.jetbrains.compose.resources.stringResource

@Composable
fun AuthBaseDivider() {
    val currentColors = LocalExtraColors.current

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(top = 24.dp, bottom = 12.dp)
    ) {
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            thickness = 1.dp,
            color = currentColors.stroke
        )
        Text(
            stringResource(Res.string.enter_with_ss),
            Modifier.padding(horizontal = 10.dp),
            textAlign = TextAlign.Center,
            color = currentColors.stroke
        )
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            thickness = 1.dp,
            color = currentColors.stroke
        )
    }
}