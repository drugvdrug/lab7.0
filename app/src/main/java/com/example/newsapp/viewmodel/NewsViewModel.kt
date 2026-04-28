package com.example.newsapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsapp.data.Article
import com.example.newsapp.data.AppDatabase
import com.example.newsapp.network.RetrofitClient
import com.example.newsapp.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class NewsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: NewsRepository

    val articles: Flow<List<Article>>

    init {
        repository = NewsRepository(
            articleDao = AppDatabase.getDatabase(application).articleDao(),
            newsApiService = RetrofitClient.newsApiService,
            context = application
        )
        articles = repository.articles
        refreshNews()
    }

    fun refreshNews() {
        viewModelScope.launch {
            repository.refreshArticles()
        }
    }
}