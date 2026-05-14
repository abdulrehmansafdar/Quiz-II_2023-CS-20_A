package com.example.quiz2.data.models

import com.google.gson.annotations.SerializedName

data class NewsArticle(
    @SerializedName("title")
    val title: String,

    @SerializedName("description")
    val description: String?,

    @SerializedName("image")
    val image: String?,

    @SerializedName("source")
    val source: Source,

    @SerializedName("publishedAt")
    val publishedAt: String,

    @SerializedName("url")
    val url: String
)

data class Source(
    @SerializedName("name")
    val name: String
)
