package com.oladahl.splitta.screens.overview

import com.oladahl.splitta.domain.model.Person
import com.oladahl.splitta.screens.overview.component.AddOption

sealed interface OverviewScreenAction {
    data object OnFabClick : OverviewScreenAction
    data class OnPersonClick(val person: Person) : OverviewScreenAction
    data class OnPersonLongClick(val person: Person) : OverviewScreenAction
    data object OnDismissRequest : OverviewScreenAction
    data object OnPersonEdit : OverviewScreenAction
    data object OnPersonDelete : OverviewScreenAction
    data class OnAddOptionClick(val option: AddOption) : OverviewScreenAction
    data object OnChangeCurrency : OverviewScreenAction
    data object OnContextMenuClick : OverviewScreenAction
    data class OnContextMenuOptionClick(val option: ContextMenuOption) : OverviewScreenAction
}