package com.oladahl.splitta.di

import com.oladahl.splitta.domain.use_case.AddPersonUseCase
import com.oladahl.splitta.domain.use_case.GetExchangeRatesUseCase
import org.koin.dsl.module

val useCaseModule = module {
    single { GetExchangeRatesUseCase(get()) }
    single { AddPersonUseCase(get()) }
}