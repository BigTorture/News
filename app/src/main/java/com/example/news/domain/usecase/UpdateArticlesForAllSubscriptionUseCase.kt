package com.example.news.domain.usecase

import com.example.news.domain.repository.NewsRepository
import com.example.news.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class UpdateArticlesForAllSubscriptionUseCase @Inject constructor(
    private val repository: NewsRepository,
    private val settingsRepository: SettingsRepository,
) {
    suspend operator fun invoke(): List<String> {
        val settings = settingsRepository.getAllSettings().first()
        return  repository.updateArticlesForAllSubscriptions(settings.language)
    }
}