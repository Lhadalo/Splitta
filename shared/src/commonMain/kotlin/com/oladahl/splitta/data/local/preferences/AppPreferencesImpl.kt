package com.oladahl.splitta.data.local.preferences

import com.russhwolf.settings.ExperimentalSettingsApi
import com.russhwolf.settings.ObservableSettings
import com.russhwolf.settings.Settings
import com.russhwolf.settings.coroutines.toFlowSettings
import kotlinx.coroutines.flow.Flow

@OptIn(ExperimentalSettingsApi::class)
class AppPreferencesImpl(private val settings: Settings) : AppPreferences {
    companion object {
        const val TIMESTAMP_KEY = "last_updated_timestamp"
        const val TAGET_CURRENCY_KEY = "target_currency"
        const val SOURCE_CURRENCY_KEY = "source_currency"
        const val CURRENT_PERSON_KEY = "current_person"
    }

    private val flowSettings = (settings as ObservableSettings).toFlowSettings()


    override fun saveCurrentPersonId(personId: String) {
        settings.putString(CURRENT_PERSON_KEY, personId)
    }

    override fun getCurrentPersonId(): String {
        return settings.getString(CURRENT_PERSON_KEY, "")
    }

    override fun getCurrentPersonIdAsFlow(): Flow<String> {
        return flowSettings.getStringFlow(CURRENT_PERSON_KEY, "")
    }
}