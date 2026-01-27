package com.oladahl.splitta.di

import com.oladahl.splitta.common.util.AndroidConnectivityObserver
import com.oladahl.splitta.navigation.Route
import com.oladahl.splitta.navigation.navigator.Navigator
import com.oladahl.splitta.navigation.navigator.NavigatorImpl
import com.oladahl.splitta.navigation.navigator.NavigatorViewModel
import com.oladahl.splitta.screens.add_person.AddPersonViewModel
import com.oladahl.splitta.screens.currency.CurrenciesViewModel
import com.oladahl.splitta.screens.overview.OverviewViewModel
import com.oladahl.splitta.util.ConnectivityObserver
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

fun androidModules() = listOf(viewModelModule, appModule)

val appModule = module {
    single<Navigator<Route>> { NavigatorImpl() }
    single<ConnectivityObserver> { AndroidConnectivityObserver(androidContext()) }
}

val viewModelModule = module {
    viewModelOf(::NavigatorViewModel)
    viewModelOf(::CurrenciesViewModel)
    viewModelOf(::AddPersonViewModel)
    viewModelOf(::OverviewViewModel)

    viewModel { (personId: String?) ->
        AddPersonViewModel(
            get(),
            get(),
            get(),
            get(),
            personId
        )
    }
}