package com.example.news.domain.usecase

import com.example.news.domain.repository.SettingsRepository
import javax.inject.Inject

class UpdateWifiUseCase @Inject constructor(
    private val repository: SettingsRepository
) {
    suspend operator fun invoke(wifiSettings: Boolean) {
        repository.updateWifiEnabled(wifiSettings)
    }
}