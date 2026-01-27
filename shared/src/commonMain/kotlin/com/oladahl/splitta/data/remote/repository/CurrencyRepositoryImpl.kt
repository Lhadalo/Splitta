package com.oladahl.splitta.data.remote.repository

import com.oladahl.splitta.data.local.preferences.AppPreferences
import com.oladahl.splitta.data.remote.api.CurrencyApi
import com.oladahl.splitta.data.remote.dto.toCurrency
import com.oladahl.splitta.domain.NetworkResult
import com.oladahl.splitta.domain.cache.CurrencyCache
import com.oladahl.splitta.domain.model.Currency
import com.oladahl.splitta.domain.model.CurrencyCode
import com.oladahl.splitta.domain.repository.CurrencyRepository
import com.oladahl.splitta.util.AppLogger
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlin.time.Instant

class CurrencyRepositoryImpl(
    private val api: CurrencyApi,
    private val cache: CurrencyCache,
    private val preferences: AppPreferences
) : CurrencyRepository {
    override suspend fun getLatestExchangeRates(): NetworkResult<List<Currency>> {
        // TODO: This will not return any data if there is no internet connection and more than 1 day
        val isDataFresh = isDataFresh()
        if (isDataFresh) {
            AppLogger.debug("CurrencyRepository", "Data is fresh, returning from cache")
            val currencies = cache.getAllCurrencies()
            return NetworkResult.Success(currencies)
        }

        AppLogger.debug("CurrencyRepository", "Data is not fresh, fetching from API")
        when (val result = api.getLatestExchangeRates()) {
            is NetworkResult.Error -> {
                // Pass down the exception
                return NetworkResult.Error(result.exception)
            }

            is NetworkResult.Success -> {
                val lastUpdated = result.data.meta.lastUpdatedAt
                preferences.saveLastUpdated(lastUpdated)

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
                    .also {
                        cache.insertCurrencies(availableCurrencies)
                    }
            }
        }
    }

    private fun isDataFresh(): Boolean {
        val savedTimestamp = preferences.getLastUpdated() ?: return false

        val savedDateTime: LocalDateTime = Instant
            .fromEpochMilliseconds(savedTimestamp)
            .toLocalDateTime(TimeZone.currentSystemDefault())

        val currentDateTime: LocalDateTime = Clock.System.now()
            .toLocalDateTime(TimeZone.currentSystemDefault())

        return (currentDateTime.date.dayOfYear - savedDateTime.date.dayOfYear) < 1
    }
}