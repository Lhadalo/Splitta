package com.oladahl.splitta.screens.overview

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Immutable
import com.oladahl.splitta.domain.model.Person

@Immutable
data class OverviewState(
    val currentUser: Person? = null,
    val users: List<Person> = emptyList(),
    val isPresentingEditPerson: Boolean = false,
    val isPresentingPersonDeleted: Boolean = false,
    val isPresentingAddOptions: Boolean = false,
    val isPresentingCurrencies: Boolean = false,
    val isPresentingContextMenu: Boolean = false,
    val snackbarHostState: SnackbarHostState = SnackbarHostState()
)