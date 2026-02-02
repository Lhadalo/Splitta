package com.oladahl.splitta.di

import com.oladahl.splitta.navigation.navigator.NavigatorViewModel
import com.oladahl.splitta.screens.add_expense.AddExpenseViewModel
import com.oladahl.splitta.screens.add_person.AddPersonViewModel
import com.oladahl.splitta.screens.currency.CurrenciesViewModel
import com.oladahl.splitta.screens.overview.OverviewViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::NavigatorViewModel)
    viewModelOf(::CurrenciesViewModel)
    viewModelOf(::AddPersonViewModel)
    viewModelOf(::OverviewViewModel)
    viewModelOf(::AddExpenseViewModel)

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