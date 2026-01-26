package com.oladahl.splitta.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.oladahl.splitta.navigation.navigator.NavigatorViewModel
import com.oladahl.splitta.screens.add_person.AddPersonRoute
import com.oladahl.splitta.screens.overview.OverviewRoute
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf


@Composable
fun SplittaNavigation() {
    val navigatorViewModel = koinViewModel<NavigatorViewModel>()

    NavDisplay(
        backStack = navigatorViewModel.backStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<Route.Overview> {
                OverviewRoute()
            }
            entry<Route.AddPerson> {
                AddPersonRoute(viewModel = koinViewModel { parametersOf(null) })
            }
            entry<Route.EditPerson> {
                AddPersonRoute(viewModel = koinViewModel { parametersOf(it.personId) })
            }
        }
    )
}