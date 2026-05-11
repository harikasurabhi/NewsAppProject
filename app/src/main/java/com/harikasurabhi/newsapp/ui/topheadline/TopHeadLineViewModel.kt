package com.harikasurabhi.newsapp.ui.topheadline

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.harikasurabhi.newsapp.data.model.ApiArticles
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
    private val topHeadLineRepository: TopHeadLineRepository, networkHelper: NetworkHelper
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<ApiArticles>>>(UiState.Loading)

    val uiState: StateFlow<UiState<List<ApiArticles>>> = _uiState

    private var currentPage = 1
    private var isLoading = false
    private var isLastPage = false
    private val allArticles = mutableListOf<ApiArticles>()

    init {
        loadNextPage()
        //  if (networkHelper.isNetworkConnected()) {
        // getTopHeadLines()
//        } else {
//            getTopHeadLinesFromDB()
//        }
    }

    fun loadNextPage() {

        if (isLoading || isLastPage) return

        viewModelScope.launch {
            isLoading = true
            topHeadLineRepository.getTopHeadLinesFromNetwork(currentPage).catch {
                    _uiState.value = UiState.Error(it.message.toString())
                    isLoading = false
                }.collect { newData ->
                    if (newData.isEmpty()) {
                        isLastPage = true
                    } else {
                        allArticles.addAll(newData)
                        _uiState.value = UiState.Success(allArticles)
                        currentPage++
                    }
                    isLoading = false
                }
        }
    }

//    fun getTopHeadLinesFromDB() {
//        viewModelScope.launch {
//            topHeadLineRepository.getTopHeadLinesArticleFromDB().catch {
//                _uiState.value = UiState.Error(it.toString())
//            }.collect {
//                _uiState.value = UiState.Success(it)
//            }
//        }
//    }

//    fun getTopHeadLines() {
//        viewModelScope.launch {
//            topHeadLineRepository.getTopHeadLines().catch {
//                _uiState.value = UiState.Error(it.toString())
//            }.collect {
//                _uiState.value = UiState.Success(it)
//            }
//        }
//    }

}