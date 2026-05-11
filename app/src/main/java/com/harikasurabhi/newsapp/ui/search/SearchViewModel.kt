package com.harikasurabhi.newsapp.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.harikasurabhi.newsapp.data.model.ApiArticles
import com.harikasurabhi.newsapp.data.repository.SearchRepository
import com.harikasurabhi.newsapp.ui.base.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(private val searchRepository: SearchRepository) :
    ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<ApiArticles>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<ApiArticles>>> = _uiState

    private val query = MutableStateFlow("")

    init {
        observeSearch()
    }

    fun querySearch(text: String) {
        query.value = text
    }

    fun observeSearch() {
        viewModelScope.launch {
            query.debounce(300).filter {
                    if (it.length >= 3) {
                        true
                    } else {
                        _uiState.value = UiState.Success(emptyList())
                        false
                    }
                }.distinctUntilChanged().flatMapLatest {
                    _uiState.value = UiState.Loading
                    searchRepository.getNews(it).catch {
                            _uiState.value = UiState.Error(it.message.toString())
                        }
                }.collect {
                    _uiState.value = UiState.Success(it)
                }
        }
    }
}