package com.example.newsapp.network

import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {

    @GET("v2/top-headlines")
    suspend fun getTopHeadlines(
        @Query("country") country: String = "us",
        @Query("apiKey") apiKey: String = "a2daa3241f6a488a90a240ccb44f24f2"
    ): NewsResponse
}