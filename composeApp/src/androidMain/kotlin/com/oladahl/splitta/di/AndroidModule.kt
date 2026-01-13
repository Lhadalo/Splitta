package com.oladahl.splitta.di

import com.oladahl.splitta.screens.conversion.ConversionViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val androidModule = module {
    viewModelOf(::ConversionViewModel)
}