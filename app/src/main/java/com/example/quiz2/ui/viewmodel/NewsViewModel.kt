package com.example.quiz2.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quiz2.data.models.NewsArticle
import com.example.quiz2.data.remote.ApiService
import kotlinx.coroutines.launch

class NewsViewModel(private val apiService: ApiService) : ViewModel() {

    private val _newsList = MutableLiveData<List<NewsArticle>>()
    val newsList: LiveData<List<NewsArticle>> = _newsList

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    private val _selectedArticle = MutableLiveData<NewsArticle?>()
    val selectedArticle: LiveData<NewsArticle?> = _selectedArticle

    private val apiKey = "580751125a2c419a77dc271b0543ffaf"

    fun fetchNews(country: String) {
        _isLoading.value = true
        _errorMessage.value = null

        viewModelScope.launch {
            try {
                val response = apiService.getHeadlines(country, apiKey)
                _newsList.value = response.articles
                _isLoading.value = false
            } catch (e: Exception) {
                _isLoading.value = false
                _errorMessage.value = e.message ?: "An error occurred"
            }
        }
    }

    fun setSelectedArticle(article: NewsArticle) {
        _selectedArticle.value = article
    }

    fun clearError() {
        _errorMessage.value = null
    }
}
