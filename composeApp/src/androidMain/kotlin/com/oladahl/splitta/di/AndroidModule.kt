package com.oladahl.splitta.di

import com.oladahl.splitta.navigation.Route
import com.oladahl.splitta.navigation.navigator.Navigator
import com.oladahl.splitta.navigation.navigator.NavigatorImpl
import com.oladahl.splitta.navigation.navigator.NavigatorViewModel
import com.oladahl.splitta.screens.add_person.AddPersonViewModel
import com.oladahl.splitta.screens.conversion.CurrenciesViewModel
import com.oladahl.splitta.screens.overview.OverviewViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

fun androidModules() = listOf(viewModelModule, appModule)

val appModule = module {
    single<Navigator<Route>> { NavigatorImpl() }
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