package com.example.news.data.background

import android.content.Context
import android.util.Log
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.news.domain.usecase.GetAllSettingsUseCase
import com.example.news.domain.usecase.UpdateArticlesForAllSubscriptionUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.flow.first

@HiltWorker
class RefreshDataWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParameters: WorkerParameters,
    private val updateArticlesForAllSubscriptionUseCase: UpdateArticlesForAllSubscriptionUseCase,
    private val getAllSettingsUseCase: GetAllSettingsUseCase,
    private val notificationsHelper: NotificationsHelper
) : CoroutineWorker(context, workerParameters) {

    override suspend fun doWork(): Result {
        Log.d("doWork", "Work has started")
        val settings = getAllSettingsUseCase().first()
        val updatedTopics = updateArticlesForAllSubscriptionUseCase()
        if (updatedTopics.isNotEmpty() && settings.notificationsEnabled) {
            notificationsHelper.showArticleNotification(updatedTopics)
        }
        Log.d("doWork" ,"Work has finished")
        return Result.success()
    }

}