package com.example.news.domain.repository

import com.example.news.domain.entity.Language
import com.example.news.domain.entity.Settings
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {

    fun getAllSettings(): Flow<Settings>

    suspend fun changeLanguage(language: Language)

    suspend fun changeInterval(minutes:Int)

    suspend fun updateNotificationsEnabled(notification: Boolean)

    suspend fun updateWifiEnabled(wifiSetting: Boolean)
}