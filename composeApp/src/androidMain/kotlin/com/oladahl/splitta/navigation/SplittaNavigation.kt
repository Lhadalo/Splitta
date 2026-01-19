package com.oladahl.splitta.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.oladahl.splitta.screens.add_person.AddPersonRoute
import com.oladahl.splitta.screens.overview.OverviewRoute

@Composable
fun SplittaNavigation() {
    val backStack = rememberNavBackStack(Route.Overview)

    NavDisplay(
        backStack = backStack,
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