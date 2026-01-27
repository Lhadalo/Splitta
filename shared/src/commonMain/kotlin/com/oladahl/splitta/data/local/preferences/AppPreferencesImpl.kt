package com.oladahl.splitta.data.local.preferences

import com.oladahl.splitta.domain.model.CurrencyCode
import com.russhwolf.settings.ExperimentalSettingsApi
import com.russhwolf.settings.ObservableSettings
import com.russhwolf.settings.Settings
import com.russhwolf.settings.coroutines.toFlowSettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlin.time.Instant

@OptIn(ExperimentalSettingsApi::class)
class AppPreferencesImpl(private val settings: Settings) : AppPreferences {
    companion object {
        const val TIMESTAMP_KEY = "last_updated_timestamp"
        const val TAGET_CURRENCY_KEY = "target_currency"
        const val SOURCE_CURRENCY_KEY = "source_currency"
        const val CURRENT_PERSON_KEY = "current_person"
        const val CURRENT_CURRENCY_CODE_KEY = "current_currency_code"
    }

    private val flowSettings = (settings as ObservableSettings).toFlowSettings()

    override fun saveLastUpdated(lastUpdated: String) {
        settings.putLong(TIMESTAMP_KEY, Instant.parse(lastUpdated).toEpochMilliseconds())
    }

    override fun getLastUpdated(): Long? {
        return settings.getLongOrNull(TIMESTAMP_KEY)
    }

    override fun saveCurrentPersonId(personId: String) {
        settings.putString(CURRENT_PERSON_KEY, personId)
    }

    override fun getCurrentPersonId(): String {
        return settings.getString(CURRENT_PERSON_KEY, "")
    }

    override fun getCurrentPersonIdAsFlow(): Flow<String> {
        return flowSettings.getStringFlow(CURRENT_PERSON_KEY, "")
    }

    override fun saveCurrentCurrencyCode(currencyCode: String) {
        settings.putString(CURRENT_CURRENCY_CODE_KEY, currencyCode)
    }

    override fun getCurrentCurrencyCode(): CurrencyCode {
        return CurrencyCode.valueOf(
            settings.getString(
                CURRENT_CURRENCY_CODE_KEY,
                CurrencyCode.Default.name
            )
        )
    }

    override fun getCurrentCurrencyCodeAsFlow(): Flow<CurrencyCode> {
        return flowSettings.getStringFlow(CURRENT_CURRENCY_CODE_KEY, CurrencyCode.Default.name)
            .map { CurrencyCode.valueOf(it) }
    }
}