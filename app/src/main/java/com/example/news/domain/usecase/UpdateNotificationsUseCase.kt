package com.example.news.domain.usecase

import com.example.news.domain.repository.SettingsRepository
import javax.inject.Inject

class UpdateNotificationsUseCase @Inject constructor(
    private val repository: SettingsRepository
) {
    suspend operator fun invoke(notification: Boolean) {
        repository.updateNotificationsEnabled(notification)
    }
}