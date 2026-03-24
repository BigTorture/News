package com.example.news.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.news.data.mapper.toInterval
import com.example.news.domain.entity.Language
import com.example.news.domain.entity.Settings
import com.example.news.domain.repository.SettingsRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class SettingsRepositoryImpl @Inject constructor(
    @param: ApplicationContext private val context: Context
) : SettingsRepository {

    private val languageKey = stringPreferencesKey("language")
    private val intervalKey = intPreferencesKey("interval")
    private val notificationKey = booleanPreferencesKey("notifications_enabled")
    private val wifiOnlyKey = booleanPreferencesKey("wifi_Only")

    override fun getAllSettings(): Flow<Settings> {
        return context.dataStore.data.map {preferences ->
                Settings(
                    language = Language.valueOf(preferences[languageKey] ?: Settings.DEFAULT_LANGUAGE.name),
                    notificationsEnabled = preferences[notificationKey] ?: Settings.DEFAULT_NOTIFICATIONS_ENABLED,
                    wifiOnly = preferences[wifiOnlyKey] ?: Settings.DEFAULT_WIFI_ONLY,
                    interval = preferences[intervalKey]?.toInterval() ?: Settings.DEFAULT_INTERVAL
                )
        }
    }

    override suspend fun changeLanguage(language: Language) {
        context.dataStore.edit {
            it[languageKey] = language.name
        }
    }

    override suspend fun changeInterval(minutes: Int) {
        context.dataStore.edit {
            it[intervalKey] = minutes
        }
    }

    override suspend fun updateNotificationsEnabled(notification: Boolean) {
        context.dataStore.edit {
            it[notificationKey] = notification
        }
    }

    override suspend fun updateWifiEnabled(wifiSetting: Boolean) {
        context.dataStore.edit {
            it[wifiOnlyKey] = wifiSetting
        }
    }
}