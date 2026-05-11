package com.harikasurabhi.newsapp.ui.topheadline

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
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
fun TopHeadLineRoute(
    topHeadLineViewModel: TopHeadLineViewModel = hiltViewModel(),
    onNewsClick: (url: String?) -> Unit
) {
    val uiState by topHeadLineViewModel.uiState.collectAsStateWithLifecycle()

    TopHeadLineScreen(uiState, onNewsClick, { topHeadLineViewModel.loadNextPage() })
}

@Composable
fun TopHeadLineScreen(
    uiState: UiState<List<ApiArticles>>, onNewsClick: (url: String?) -> Unit, loadMore: () -> Unit
) {

    when (uiState) {
        is UiState.Loading -> {
            ShowLoading()
        }

        is UiState.Error -> {
            ShowError(uiState.message)
        }

        is UiState.Success -> {
            ArticleList(uiState.data, onNewsClick, loadMore)
        }
    }
}

@Composable
fun ArticleList(
    articles: List<ApiArticles>,
    onNewsClick: (url: String?) -> Unit,
    loadMore: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.padding(20.dp)
    ) {
        itemsIndexed(articles, key = { index, article -> article.urlToImage }) { index, article ->

            ArticleScreen(article, onNewsClick)

            if (index == articles.lastIndex) {
                LaunchedEffect(index) {
                    loadMore()
                }
            }
        }
    }
}

@Composable
fun ArticleScreen(article: ApiArticles, onNewsClick: (url: String?) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .clickable {
                onNewsClick(article.urlToImage)
            }) {
        BannerImage(article.urlToImage)
        Title(article.title)
        Description(article.description)
    }
}

@Composable
fun BannerImage(imageUrl: String?) {
    AsyncImage(
        model = imageUrl,
        contentDescription = "Image",
        contentScale = ContentScale.FillWidth,
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
    )
}

@Composable
fun Title(title: String) {
    Text(title, modifier = Modifier.padding(20.dp))
}

@Composable
fun Description(description: String?) {
    Text(description ?: "", modifier = Modifier.padding(20.dp))
}

