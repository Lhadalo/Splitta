package com.oladahl.splitta.data.local.preferences

import kotlinx.coroutines.flow.Flow

interface AppPreferences {
    fun saveLastUpdated(lastUpdated: String)

    fun getLastUpdated(): Long?
    fun saveCurrentPersonId(personId: String)
    fun getCurrentPersonId(): String
    fun getCurrentPersonIdAsFlow(): Flow<String>
}