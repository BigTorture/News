package com.example.news.data.mapper

import androidx.datastore.preferences.core.Preferences
import com.example.news.data.local.ArticleDbModel
import com.example.news.data.remote.NewsResponseDto
import com.example.news.domain.entity.Article
import com.example.news.domain.entity.Interval
import com.example.news.domain.entity.Language
import com.example.news.domain.entity.Settings
import java.text.SimpleDateFormat


fun NewsResponseDto.toDbModels(topic: String): List<ArticleDbModel> {
    return articles.map {
        ArticleDbModel(
            title = it.title,
            description = it.description,
            imageUrl = it.urlToImage,
            sourceName = it.source.name,
            publishedAt = it.publishedAt.toTimesTamp(),
            url = it.url,
            topic = topic
        )
    }
}

fun List<ArticleDbModel>.toEntities(): List<Article> {
    return map {
        Article(
            title = it.title,
            description = it.description,
            imageUrl = it.imageUrl,
            sourceName = it.sourceName,
            publishedAt = it.publishedAt,
            url = it.url,
        )
    }.distinct()
}

fun Int.toInterval(): Interval {
    return Interval.entries.first { it.minutes == this }
}


fun String.toTimesTamp(): Long {
    val dateFormater = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", java.util.Locale.getDefault())
    return dateFormater.parse(this)?.time ?: System.currentTimeMillis()
}