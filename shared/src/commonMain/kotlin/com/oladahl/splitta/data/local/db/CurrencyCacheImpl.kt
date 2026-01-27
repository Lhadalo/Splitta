package com.oladahl.splitta.data.local.db

import com.oladahl.splitta.domain.cache.CurrencyCache
import com.oladahl.splitta.domain.model.Currency
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext

class CurrencyCacheImpl(
    private val databaseDriverFactory: DatabaseDriverFactory
) : CurrencyCache {
    private val database = PersonDatabase(databaseDriverFactory.createDriver())
    private val dbQueries = database.currenciesDatabaseQueries

    override suspend fun insertCurrencies(currencies: List<Currency>) {
        withContext(Dispatchers.IO) {
            currencies.forEach { currency ->
                dbQueries.insertOrReplaceCurrency(
                    code = currency.code,
                    rate = currency.rate
                )
            }
        }
    }

    override suspend fun getAllCurrencies(): List<Currency> {
        val currenciesList = dbQueries.getAllCurrencies().executeAsList()
        val currencies = currenciesList
            .map { currency ->
                Currency(
                    id = currency.id,
                    code = currency.code,
                    rate = currency.rate
                )
            }
        return currencies
    }

    override suspend fun deleteAllCurrencies() {
        withContext(Dispatchers.IO) {
            dbQueries.deleteAllCurrencies()
        }
    }
}