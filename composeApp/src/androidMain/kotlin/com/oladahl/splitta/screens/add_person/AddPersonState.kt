package com.oladahl.splitta.screens.add_person

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.Immutable
import com.oladahl.splitta.common.util.UiText

@Immutable
data class AddPersonState(
    val firstName: TextFieldState = TextFieldState(),
    val firstNameError: UiText? = null,
    val lastName: TextFieldState = TextFieldState(),
    val lastNameError: UiText? = null,
    val balance: TextFieldState = TextFieldState(),
    val isEdit: Boolean = false,
    val isCurrentUser: Boolean = false
)