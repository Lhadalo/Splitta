package com.oladahl.splitta.screens.overview

import com.oladahl.splitta.domain.model.Person

sealed interface OverviewScreenAction {
    data object OnFabClick : OverviewScreenAction
    data class OnPersonClick(val person: Person) : OverviewScreenAction
    data class OnPersonLongClick(val person: Person) : OverviewScreenAction
    data object OnDismissRequest : OverviewScreenAction
    data object OnPersonEdit : OverviewScreenAction
    data object OnPersonDelete : OverviewScreenAction
}