package com.example.newsapp.network

import com.example.newsapp.data.Article

data class NewsResponse(
    val status: String,
    val totalResults: Int,
    val articles: List<ArticleNetwork>
)

data class ArticleNetwork(
    val source: Source,
    val author: String?,
    val title: String,
    val description: String?,
    val url: String,
    val urlToImage: String?,
    val publishedAt: String,
    val content: String?
) {
    fun toArticle(): Article {
        return Article(
            url = url,
            source = source.name,
            author = author,
            title = title,
            description = description,
            urlToImage = urlToImage,
            publishedAt = publishedAt,
            content = content
        )
    }
}

data class Source(
    val id: String?,
    val name: String
)