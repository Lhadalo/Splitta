package com.oladahl.splitta.navigation.navigator

import androidx.navigation3.runtime.NavKey
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow

class NavigatorImpl<T : NavKey> : Navigator<T> {
    private val _actions = Channel<NavigationAction<T>>()
    override val navigationActions = _actions.receiveAsFlow()

    override fun navigateTo(route: T) {
        _actions.trySend(NavigationAction.Navigate(route))
    }

    override fun navigateToRoot(route: T) {
        _actions.trySend(NavigationAction.NavigateToRoot(route))
    }

    override fun navigateBack() {
        _actions.trySend(NavigationAction.NavigateBack)
    }
}