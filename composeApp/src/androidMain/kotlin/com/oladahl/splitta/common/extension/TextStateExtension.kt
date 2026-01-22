package com.oladahl.splitta.common.extension

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.snapshotFlow

fun TextFieldState.textAsFlow() = snapshotFlow { text.toString() }

fun TextFieldState.textAsString() = text.toString()