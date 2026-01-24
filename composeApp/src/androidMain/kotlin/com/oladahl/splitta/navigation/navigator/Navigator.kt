package com.oladahl.splitta.navigation.navigator

import androidx.navigation3.runtime.NavKey
import kotlinx.coroutines.flow.Flow

/**
 * Event handler for sending a NavigationAction that triggers a navigation.
 */
interface Navigator<T : NavKey> {
    val navigationActions: Flow<NavigationAction<T>>

    fun navigateTo(route: T)

    fun navigateToRoot(route: T)

    fun navigateBack()
}

sealed interface NavigationAction<out T : NavKey> {
    data class Navigate<T : NavKey>(val route: T) : NavigationAction<T>

    data class NavigateToRoot<T : NavKey>(val route: T) : NavigationAction<T>

    data object NavigateBack : NavigationAction<Nothing>
}