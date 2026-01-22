package com.oladahl.splitta.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.oladahl.splitta.screens.add_person.AddPersonRoute
import com.oladahl.splitta.screens.overview.OverviewRoute

@Composable
fun SplittaNavigation() {
    val backStack = rememberNavBackStack(Route.Overview)

    NavDisplay(
        backStack = backStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<Route.Overview> {
                OverviewRoute(
                    navigateToAddPerson = {
                        backStack.add(Route.AddPerson)
                    }
                )
            }
            entry<Route.AddPerson> {
                AddPersonRoute()
            }
        }
    )
}