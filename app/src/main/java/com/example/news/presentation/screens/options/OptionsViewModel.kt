package com.example.news.presentation.screens.options

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.news.domain.entity.Interval
import com.example.news.domain.entity.Language
import com.example.news.domain.entity.Settings
import com.example.news.domain.usecase.ChangeIntervalUseCase
import com.example.news.domain.usecase.ChangeLanguageUseCase
import com.example.news.domain.usecase.GetAllSettingsUseCase
import com.example.news.domain.usecase.UpdateNotificationsUseCase
import com.example.news.domain.usecase.UpdateWifiUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OptionsViewModel @Inject constructor(
    val getAllSettingsUseCase: GetAllSettingsUseCase,
    val changeLanguageUseCase: ChangeLanguageUseCase,
    val changeIntervalUseCase: ChangeIntervalUseCase,
    val updateNotificationsUseCase: UpdateNotificationsUseCase,
    val updateWifiUseCase: UpdateWifiUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow(OptionsState())
    val state = _state.asStateFlow()

    init {
        getAllSettingsUseCase().onEach { settings ->
            _state.update {
                it.copy(
                    language = settings.language,
                    interval = settings.interval,
                    notificationsEnabled = settings.notificationsEnabled,
                    wifiEnabled = settings.wifiOnly
                )
            }
        }.launchIn(viewModelScope)
    }

    fun processCommands(optionsCommand: OptionsCommand) {
        when (optionsCommand) {
            is OptionsCommand.IntervalChoice -> {
                viewModelScope.launch {
                    changeIntervalUseCase(optionsCommand.interval)
                }
            }

            is OptionsCommand.LanguageChoice -> {
                viewModelScope.launch {
                    changeLanguageUseCase(optionsCommand.language)
                }
            }

            is OptionsCommand.NotificationsToggle -> {
                viewModelScope.launch {
                    updateNotificationsUseCase(optionsCommand.enabled)
                }
            }

            is OptionsCommand.WifiOnlyToggle -> {
                viewModelScope.launch {
                    updateWifiUseCase(optionsCommand.enabled)
                }
            }
        }
    }
}

sealed interface OptionsCommand {
    data class LanguageChoice(val language: Language) : OptionsCommand

    data class IntervalChoice(val interval: Interval) : OptionsCommand

    data class NotificationsToggle(val enabled: Boolean) : OptionsCommand

    data class WifiOnlyToggle(val enabled: Boolean) : OptionsCommand
}

data class OptionsState(
    val language: Language = Settings.DEFAULT_LANGUAGE,
    val interval: Interval = Settings.DEFAULT_INTERVAL,
    val notificationsEnabled: Boolean = Settings.DEFAULT_NOTIFICATIONS_ENABLED,
    val wifiEnabled: Boolean = Settings.DEFAULT_WIFI_ONLY,
    val languages: List<Language> = Language.entries,
    val intervals: List<Interval> = Interval.entries,
)