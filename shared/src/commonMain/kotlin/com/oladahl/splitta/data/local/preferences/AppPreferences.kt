package com.oladahl.splitta.data.local.preferences

import com.oladahl.splitta.domain.model.CurrencyCode
import kotlinx.coroutines.flow.Flow

interface AppPreferences {
    fun saveLastUpdated(lastUpdated: String)

    fun getLastUpdated(): Long?

    fun saveCurrentPersonId(personId: String)

    fun getCurrentPersonId(): String

    fun getCurrentPersonIdAsFlow(): Flow<String>

    fun saveCurrentCurrencyCode(currencyCode: String)

    fun getCurrentCurrencyCode(): CurrencyCode

    fun getCurrentCurrencyCodeAsFlow(): Flow<CurrencyCode>
}