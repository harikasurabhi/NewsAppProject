package com.harikasurabhi.newsapp.ui.topheadline

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.harikasurabhi.newsapp.data.model.Articles
import com.harikasurabhi.newsapp.data.repository.TopHeadLineRepository
import com.harikasurabhi.newsapp.ui.base.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class TopHeadLineViewModel (private val topHeadLineRepository: TopHeadLineRepository) : ViewModel() {

    private val _uiState= MutableStateFlow<UiState<List<Articles>>>(UiState.Loading)

    val uiState: StateFlow<UiState<List<Articles>>> = _uiState

    init {
        getTopHeadLines()
    }

    fun getTopHeadLines() {
        viewModelScope.launch {
            topHeadLineRepository.getTopHeadLines()
                .catch {
                    _uiState.value = UiState.Error(it.toString())
                }
                .collect {
                    _uiState.value = UiState.Success(it)
                }
        }
    }

}