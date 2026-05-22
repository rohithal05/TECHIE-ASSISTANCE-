package com.example.technewshub.data.repository

import com.example.technewshub.data.model.Article
import com.example.technewshub.data.remote.NewsApiService
import com.example.technewshub.data.remote.RetrofitInstance

class NewsRepository {
    private val api = RetrofitInstance.api

    suspend fun getNews(query: String): Result<List<Article>> {
        return try {
            val response = api.getNews(query, NewsApiService.API_KEY)
            if (response.isSuccessful) {
                Result.success(response.body()?.articles ?: emptyList())
            } else {
                Result.failure(Exception("Error: ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}