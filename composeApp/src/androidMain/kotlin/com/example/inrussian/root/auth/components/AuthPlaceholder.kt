package com.example.inrussian.root.auth.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import inrussian.composeapp.generated.resources.Res
import inrussian.composeapp.generated.resources.placeholder
import org.jetbrains.compose.resources.painterResource

@Composable
fun ColumnScope.AuthPlaceholder() {
    Box(
        modifier = Modifier
            .weight(1f)
            .fillMaxWidth()
    ) {
        Image(
            painter = painterResource(Res.drawable.placeholder),
            "",
            modifier = Modifier.fillMaxSize()
        )
    }
}
