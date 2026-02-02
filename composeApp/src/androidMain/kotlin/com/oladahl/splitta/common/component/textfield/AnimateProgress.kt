package com.oladahl.splitta.common.component.textfield

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MotionScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun animateProgressAsState(state: TextFieldState): State<Float> {
    val hasText by remember { derivedStateOf { state.text.isNotEmpty() } }
    return animateFloatAsState(
        targetValue = if (hasText) 1f else 0f,
        label = "placeholderProgress",
        animationSpec = MotionScheme.standard().slowSpatialSpec()
    )
}