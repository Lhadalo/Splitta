package com.oladahl.splitta.domain.repository

import com.oladahl.splitta.domain.NetworkResult
import com.oladahl.splitta.domain.model.Currency

interface CurrencyRepository {
    suspend fun getLatestExchangeRates(): NetworkResult<List<Currency>>
}