package com.oladahl.splitta.data.remote.repository

import com.oladahl.splitta.data.remote.api.CurrencyApi
import com.oladahl.splitta.data.remote.dto.toCurrency
import com.oladahl.splitta.domain.NetworkResult
import com.oladahl.splitta.domain.model.Currency
import com.oladahl.splitta.domain.model.CurrencyCode
import com.oladahl.splitta.domain.repository.CurrencyRepository

class CurrencyRepositoryImpl(private val api: CurrencyApi) : CurrencyRepository {
    override suspend fun getLatestExchangeRates(): NetworkResult<List<Currency>> {
        when(val result = api.getLatestExchangeRates()) {
            is NetworkResult.Error -> {
                // Pass down the exception
                return NetworkResult.Error(result.exception)
            }
            is NetworkResult.Success -> {
                // Filter to only contain supported currencies. Remove cryptocurrency for instance.
                val availableCodes = result.data.data.keys
                    .filter {
                        CurrencyCode.entries
                            .map { code -> code.name }
                            .contains(it)
                    }

                // Filter the result to the available codes. Also map to domain model.
                val availableCurrencies = result.data.data
                    .filterKeys { availableCodes.contains(it) }
                    .map { it.value.toCurrency() }

                return NetworkResult.Success(availableCurrencies)
            }
        }
    }
}