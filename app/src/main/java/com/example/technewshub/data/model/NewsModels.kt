package com.example.technewshub.data.model

import com.google.gson.annotations.SerializedName

data class NewsResponse(
    @SerializedName("totalArticles") val totalArticles: Int,
    @SerializedName("articles") val articles: List<Article>
)

data class Article(
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String?,
    @SerializedName("content") val content: String?,
    @SerializedName("url") val url: String,
    @SerializedName("image") val urlToImage: String?,
    @SerializedName("publishedAt") val publishedAt: String,
    @SerializedName("source") val source: Source
)

data class Source(
    @SerializedName("name") val name: String,
    @SerializedName("url") val url: String?
)