package com.harikasurabhi.newsapp.ui.newssource

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.harikasurabhi.newsapp.data.model.Source
import com.harikasurabhi.newsapp.data.repository.NewsSourceRepository
import com.harikasurabhi.newsapp.ui.base.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NewsSourceViewModel @Inject constructor(private val newsSourceRepository: NewsSourceRepository) :
    ViewModel() {

    private var _uiState = MutableStateFlow<UiState<List<Source>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<Source>>> = _uiState

    init {
        fetchNewsSource()
    }

    private fun fetchNewsSource() {
        viewModelScope.launch {
            newsSourceRepository.getNewsSource().catch {
                    _uiState.value = UiState.Error(it.toString())
                }.collect {
                    _uiState.value = UiState.Success(it)
                }
        }
    }
}
