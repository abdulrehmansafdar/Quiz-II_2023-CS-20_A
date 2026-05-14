package com.example.quiz2.data.remote

import com.example.quiz2.data.models.NewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("top-headlines")
    suspend fun getHeadlines(
        @Query("country") country: String,
        @Query("token") apiKey: String
    ): NewsResponse
}
