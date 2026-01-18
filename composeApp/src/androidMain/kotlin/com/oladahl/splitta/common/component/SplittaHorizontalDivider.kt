package com.oladahl.splitta.common.component

import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class Thickness {
    Normal,
    Thick,
    ExtraThick
}

@Composable
fun SplittaHorizontalDivider(
    modifier: Modifier = Modifier,
    thickness: Thickness = Thickness.Normal,
    color: Color = MaterialTheme.colorScheme.surfaceContainer,
) {
    val thickness: Dp = when (thickness) {
        Thickness.Normal -> 1.dp
        Thickness.Thick -> 2.dp
        Thickness.ExtraThick -> 3.dp
    }
    HorizontalDivider(
        modifier = modifier,
        color = color,
        thickness = thickness
    )
}