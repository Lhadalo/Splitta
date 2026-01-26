package com.oladahl.splitta.screens.overview

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Immutable
import com.oladahl.splitta.domain.model.Person

@Immutable
data class OverviewState(
    val profile: Person? = null,
    val persons: List<Person> = emptyList(),
    val isPresentingEditPerson: Boolean = false,
    val isPresentingPersonDeleted: Boolean = false,
    val isPresentingAddOptions: Boolean = false,
    val snackbarHostState: SnackbarHostState = SnackbarHostState()
)