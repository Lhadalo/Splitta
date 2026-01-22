package com.oladahl.splitta

import com.oladahl.splitta.di.appModules
import com.oladahl.splitta.di.platformModule
import com.oladahl.splitta.domain.NetworkResult
import com.oladahl.splitta.domain.cache.PersonCache
import com.oladahl.splitta.domain.model.Currency
import com.oladahl.splitta.domain.repository.CurrencyRepository
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import org.koin.core.context.startKoin

class DependencyHelper : KoinComponent {
    private val _personCache: PersonCache by inject()

    private val _repository: CurrencyRepository by inject()

    val repository: CurrencyRepositorySwift
        get() = CurrencyRepositorySwift(_repository)
}

data class CurrencyResult(
    val currencies: List<Currency>?,
    val error: Exception?
)

class CurrencyRepositorySwift(
    private val delegate: CurrencyRepository
) {
    suspend fun getLatestExchangeRates(): CurrencyResult {
        return when (val internal = delegate.getLatestExchangeRates()) {
            is NetworkResult.Error -> {
                CurrencyResult(
                    currencies = null,
                    error = internal.exception
                )
            }

            is NetworkResult.Success -> {
                CurrencyResult(
                    currencies = internal.data,
                    error = null
                )
            }
        }
    }
}

fun initKoin() {
    startKoin {
        modules(appModules() + platformModule())
    }
}