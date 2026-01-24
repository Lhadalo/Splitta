package com.oladahl.splitta.navigation.navigator

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oladahl.splitta.navigation.Route
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class NavigatorViewModel(private val navigator: Navigator<Route>) : ViewModel() {
    private val _backStack = mutableStateListOf<Route>(Route.Overview)
    val backStack: List<Route> = _backStack

    init {
        observeNavigationActions()
    }

    fun navigateTo(route: Route) {
        _backStack.add(route)
    }

    fun navigateToRoot(route: Route) {
        _backStack.clear()
        _backStack.add(route)
    }

    fun navigateBack() {
        if (_backStack.size > 1) {
            _backStack.removeLastOrNull()
        }
    }

    private fun observeNavigationActions() {
        navigator.navigationActions
            .onEach { action ->
                when (action) {
                    is NavigationAction.Navigate -> navigateTo(action.route)
                    is NavigationAction.NavigateToRoot -> navigateToRoot(action.route)
                    NavigationAction.NavigateBack -> navigateBack()
                }
            }
            .launchIn(viewModelScope)
    }
}