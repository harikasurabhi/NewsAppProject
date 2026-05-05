package com.harikasurabhi.newsapp.ui.topheadline

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.harikasurabhi.newsapp.data.local.entitiy.Article
import com.harikasurabhi.newsapp.data.repository.TopHeadLineRepository
import com.harikasurabhi.newsapp.ui.base.UiState
import com.harikasurabhi.newsapp.utils.NetworkHelper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TopHeadLineViewModel @Inject constructor(
    private val topHeadLineRepository: TopHeadLineRepository,
    networkHelper: NetworkHelper
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<Article>>>(UiState.Loading)

    val uiState: StateFlow<UiState<List<Article>>> = _uiState

    init {
        if (networkHelper.isNetworkConnected()) {
            getTopHeadLines()
        } else {
            getTopHeadLinesFromDB()
        }
    }

    fun getTopHeadLinesFromDB() {
        viewModelScope.launch {
            topHeadLineRepository.getTopHeadLinesArticleFromDB()
                .catch {
                    _uiState.value = UiState.Error(it.toString())
                }.collect {
                    _uiState.value = UiState.Success(it)
                }
        }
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