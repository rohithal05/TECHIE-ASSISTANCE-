package com.example.technewshub.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.technewshub.data.model.Article
import com.example.technewshub.data.repository.NewsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class NewsUiState {
    object Loading : NewsUiState()
    data class Success(val articles: List<Article>) : NewsUiState()
    data class Error(val message: String) : NewsUiState()
}

class NewsViewModel(private val repository: NewsRepository = NewsRepository()) : ViewModel() {

    private val _uiState = MutableStateFlow<NewsUiState>(NewsUiState.Loading)
    val uiState: StateFlow<NewsUiState> = _uiState

    fun fetchNews(query: String) {
        viewModelScope.launch {
            _uiState.value = NewsUiState.Loading
            val result = repository.getNews(query)
            result.onSuccess {
                _uiState.value = NewsUiState.Success(it)
            }.onFailure {
                _uiState.value = NewsUiState.Error(it.message ?: "Unknown error")
            }
        }
    }
}