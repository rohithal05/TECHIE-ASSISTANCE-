package com.example.technewshub.data.remote

import com.example.technewshub.data.model.NewsResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {
    @GET("api/v4/search")
    suspend fun getNews(
        @Query("q") query: String,
        @Query("apikey") apiKey: String,
        @Query("lang") language: String = "en",
        @Query("sortby") sortBy: String = "publishedAt"
    ): Response<NewsResponse>

    companion object {
        const val BASE_URL = "https://gnews.io/"
        const val API_KEY = "449767d852c5be4b0fa16bfece7b7f3b"
    }
}