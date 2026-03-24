package com.example.news.domain.usecase

import com.example.news.domain.entity.Language
import com.example.news.domain.repository.NewsRepository
import com.example.news.domain.repository.SettingsRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.coroutineContext

class AddSubscriptionUseCase @Inject constructor(
    private val repository: NewsRepository,
    private val settingsRepository: SettingsRepository,
) {
    suspend operator fun invoke(topic: String) {
        repository.addSubscription(topic)
        CoroutineScope(coroutineContext).launch {
            val settings = settingsRepository.getAllSettings().first()
            repository.updateArticlesForTopic(topic, settings.language)
        }
    }
}