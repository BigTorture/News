package com.example.news.domain.usecase

import com.example.news.domain.entity.Interval
import com.example.news.domain.repository.SettingsRepository
import javax.inject.Inject

class ChangeIntervalUseCase @Inject constructor(
    private val repository: SettingsRepository
) {
    suspend operator fun invoke(interval: Interval) {
        repository.changeInterval(interval.minutes)
    }
}