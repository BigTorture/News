package com.example.news.presentation.utils

import com.example.news.domain.entity.Interval
import com.example.news.domain.entity.Language

fun formatLanguage(language: Language): String {
    return when (language) {
        Language.ENGLISH -> {
            "English"
        }
        Language.RUSSIAN -> {
            "Русский"
        }
        Language.FRENCH -> {
            "Français"
        }
        Language.GERMAN -> {
            "Deutsch"
        }
    }
}

fun formatInterval(interval: Interval): String {
    return when (interval) {
        Interval.MIN_15 -> {
            "15 minutes"
        }
        Interval.MIN_30 -> {
            "30 minutes"
        }
        Interval.HOUR_1 -> {
            "1 hour"
        }
        Interval.HOUR_2 -> {
            "2 hours"
        }
        Interval.HOUR_4 -> {
            "4 hours"
        }
        Interval.HOUR_8 -> {
            "8 hours"
        }
        Interval.HOUR_24 -> {
            "24 hours"
        }
    }
}