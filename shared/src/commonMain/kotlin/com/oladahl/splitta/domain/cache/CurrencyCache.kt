package com.oladahl.splitta.domain.cache

import com.oladahl.splitta.domain.model.Currency

interface CurrencyCache {
    suspend fun insertCurrencies(currencies: List<Currency>)
    suspend fun getAllCurrencies(): List<Currency>
    suspend fun deleteAllCurrencies()
}