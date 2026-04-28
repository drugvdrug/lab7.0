package com.example.newsapp.repository

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import com.example.newsapp.R
import com.example.newsapp.data.Article
import com.example.newsapp.data.ArticleDao
import com.example.newsapp.network.NewsApiService
import kotlinx.coroutines.flow.Flow

class NewsRepository(
    private val articleDao: ArticleDao,
    private val newsApiService: NewsApiService,
    private val context: Context
) {

    val articles: Flow<List<Article>> = articleDao.getAllArticles()

    suspend fun refreshArticles() {
        try {
            val oldCount = articleDao.getArticleCount()

            val response = newsApiService.getTopHeadlines(
                country = "us",
                apiKey = "a2daa3241f6a488a90a240ccb44f24f2"
            )

            if (response.status == "ok") {
                val newArticles = response.articles.map { it.toArticle() }

                articleDao.deleteAllArticles()
                articleDao.insertArticles(newArticles)

                val newCount = articleDao.getArticleCount()

                if (newCount > oldCount) {
                    sendNotification(newCount - oldCount)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun sendNotification(newArticlesCount: Int) {
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                "news_channel",
                "News Updates",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Уведомления о новых новостях"
            }
            notificationManager.createNotificationChannel(channel)
        }

        val notification = NotificationCompat.Builder(context, "news_channel")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Новые новости!")
            .setContentText("Загружено $newArticlesCount новых статей")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        notificationManager.notify(System.currentTimeMillis().toInt(), notification)
    }
}