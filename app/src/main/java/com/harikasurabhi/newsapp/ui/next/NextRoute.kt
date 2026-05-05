package com.harikasurabhi.newsapp.ui.next

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.harikasurabhi.newsapp.data.local.entitiy.Article
import com.harikasurabhi.newsapp.ui.base.ShowError
import com.harikasurabhi.newsapp.ui.base.ShowLoading
import com.harikasurabhi.newsapp.ui.base.UiState

@Composable
fun NextRoute(
    nextViewModel: NextViewModel = hiltViewModel()
) {

    val uiState by nextViewModel.uiState.collectAsStateWithLifecycle()

    Box(
        modifier = Modifier
            .fillMaxHeight()
            .fillMaxWidth()
            .padding(20.dp)
    ) {
        NextScreen(uiState)
    }

}

@Composable
fun NextScreen(uiState: UiState<List<Article>>) {

    when (uiState) {
        is UiState.Error -> {
            ShowError(uiState.message)
        }

        is UiState.Loading -> {
            ShowLoading()
        }

        is UiState.Success -> {
            ArticleList(uiState.data)
        }
    }

}

@Composable
fun ArticleList(articles: List<Article>) {
    LazyColumn {
        items(articles, key = { it.imageUrl ?: "" }) {
            Article(it)
        }
    }
}

@Composable
fun Article(article: Article) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
            .background(Color.Red)
    ) {
        AsyncImage(
            model = article.imageUrl,
            contentScale = ContentScale.Fit,
            contentDescription = "Image",
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .padding(20.dp)
        )
        Text(
            article.title, modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        )
        Spacer(modifier = Modifier.fillMaxWidth())
        Text(
            article.description ?: "", modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        )
    }
}