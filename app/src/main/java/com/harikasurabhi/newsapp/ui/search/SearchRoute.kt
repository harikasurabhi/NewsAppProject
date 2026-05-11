package com.harikasurabhi.newsapp.ui.search

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.harikasurabhi.newsapp.data.model.ApiArticles
import com.harikasurabhi.newsapp.ui.base.ShowError
import com.harikasurabhi.newsapp.ui.base.ShowLoading
import com.harikasurabhi.newsapp.ui.base.UiState

@Composable
fun SearchRoute(
    viewModel: SearchViewModel = hiltViewModel()
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var searchText by remember {
        mutableStateOf("")
    }

    Column {
        TextField(value = searchText, onValueChange = {
            searchText = it
            viewModel.querySearch(searchText)
        }, modifier = Modifier.fillMaxWidth(), placeholder = { Text("Search") })

        SearchScreen(uiState)
    }
}

@Composable
fun SearchScreen(uiState: UiState<List<ApiArticles>>) {
    when (uiState) {
        is UiState.Error -> ShowError(uiState.message)
        UiState.Loading -> ShowLoading()
        is UiState.Success -> ArticlesContent(uiState.data)
    }
}

@Composable
fun ArticlesContent(articles: List<ApiArticles>) {
    LazyColumn {
        items(
            articles, key = { article -> article.url }) {

            Column(modifier = Modifier.padding(16.dp)) {
                AsyncImage(
                    model = it.urlToImage,
                    contentScale = ContentScale.Fit,
                    contentDescription = "Article Images"
                )

                Text(it.title)
                Text(it.description)
            }
        }

    }
}