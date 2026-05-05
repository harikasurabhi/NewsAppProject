package com.harikasurabhi.newsapp.ui.newssource

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.google.android.material.button.MaterialButton
import com.google.android.material.textview.MaterialTextView
import com.harikasurabhi.newsapp.data.model.Source
import com.harikasurabhi.newsapp.ui.base.ShowError
import com.harikasurabhi.newsapp.ui.base.ShowLoading
import com.harikasurabhi.newsapp.ui.base.UiState

@Composable
fun NewsSourceRoute(
    newsSourceViewModel: NewsSourceViewModel = hiltViewModel()
) {
    val uiState by newsSourceViewModel.uiState.collectAsStateWithLifecycle()

    NewsSourceScreen(uiState)
}

@Composable
fun NewsSourceScreen(uiState: UiState<List<Source>>) {
    when (uiState) {
        is UiState.Loading -> ShowLoading()
        is UiState.Error -> ShowError(uiState.message)
        is UiState.Success -> SourceList(uiState.data)
    }
}

@Composable
fun SourceList(sourceList: List<Source>) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .padding(40.dp)
            .background(Color.Gray)
    ) {
        LazyColumn {
            items(
                sourceList, key = { it.name }) {
                Text(
                    it.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                        .size(20.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}