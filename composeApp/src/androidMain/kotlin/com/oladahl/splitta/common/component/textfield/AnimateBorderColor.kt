package com.oladahl.splitta.common.component.textfield

import androidx.compose.animation.animateColorAsState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.graphics.Color

@Composable
fun animateBorderColorAsState(
    isFocused: Boolean,
    hasError: Boolean
): State<Color> {
    return animateColorAsState(
        targetValue =
            if (hasError) MaterialTheme.colorScheme.error
            else {
                if (isFocused) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.outline
            }
    )
}