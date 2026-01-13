package com.oladahl.splitta.data.remote.repository

import com.oladahl.splitta.data.remote.api.CurrencyApi
import com.oladahl.splitta.data.remote.dto.toCurrency
import com.oladahl.splitta.domain.NetworkResult
import com.oladahl.splitta.domain.model.Currency
import com.oladahl.splitta.domain.repository.CurrencyRepository

class CurrencyRepositoryImpl(private val api: CurrencyApi) : CurrencyRepository {
    override suspend fun getLatestExchangeRates(): NetworkResult<List<Currency>> {
        when(val result = api.getLatestExchangeRates()) {
            is NetworkResult.Error -> {
                return NetworkResult.Error(result.exception)
            }
            is NetworkResult.Success -> {
                val data = result.data.data.values
                    .map { it.toCurrency() }

                return NetworkResult.Success(data)
            }
        }
    }
}