package com.example.news.domain.usecase

import com.example.news.data.mapper.toRefreshConfig
import com.example.news.data.repository.NewsRepositoryImpl
import com.example.news.data.repository.SettingsRepositoryImpl
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

class StartRefreshDataUseCase @Inject constructor(
    private val newsRepositoryImpl: NewsRepositoryImpl,
    private val settingsRepositoryImpl: SettingsRepositoryImpl
) {
    suspend operator fun invoke() {
        settingsRepositoryImpl.getAllSettings().map {
            it.toRefreshConfig()
        }.distinctUntilChanged()
            .onEach {refreshConfig ->
            newsRepositoryImpl.startBackgroundRefresh(refreshConfig)
        }.collect()
    }
}