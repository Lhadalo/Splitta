package com.oladahl.splitta.di

import com.oladahl.splitta.common.util.AndroidConnectivityObserver
import com.oladahl.splitta.navigation.Route
import com.oladahl.splitta.navigation.navigator.Navigator
import com.oladahl.splitta.navigation.navigator.NavigatorImpl
import com.oladahl.splitta.util.ConnectivityObserver
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

fun androidModules() = listOf(viewModelModule, appModule)

val appModule = module {
    single<Navigator<Route>> { NavigatorImpl() }
    single<ConnectivityObserver> { AndroidConnectivityObserver(androidContext()) }
}