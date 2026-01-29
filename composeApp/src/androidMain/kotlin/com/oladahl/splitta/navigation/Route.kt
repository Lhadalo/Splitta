package com.oladahl.splitta.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route : NavKey {

    @Serializable
    object Overview : Route

    @Serializable
    object AddPerson : Route

    @Serializable
    class EditPerson(val personId: String) : Route

    @Serializable
    object Currencies : Route

    @Serializable
    object AddExpense : Route
}