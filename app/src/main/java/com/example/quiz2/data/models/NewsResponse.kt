package com.example.quiz2.data.models

import com.google.gson.annotations.SerializedName

data class NewsResponse(
    @SerializedName("totalArticles")
    val totalArticles: Int,

    @SerializedName("articles")
    val articles: List<NewsArticle>
)
