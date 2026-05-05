package com.harikasurabhi.newsapp.ui.countries

import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.harikasurabhi.newsapp.ui.base.ShowError
import com.harikasurabhi.newsapp.ui.base.ShowLoading
import com.harikasurabhi.newsapp.ui.base.UiState

@Composable
fun CountriesRoute(
    countriesViewModel: CountriesViewModel = hiltViewModel()
) {
    val uiState by countriesViewModel.uiState.collectAsStateWithLifecycle()
    CountriesScreen(uiState)
}

@Composable
fun CountriesScreen(uiState: UiState<List<String>>) {
    when (uiState) {
        is UiState.Error -> ShowError(uiState.message)
        UiState.Loading -> ShowLoading()
        is UiState.Success -> CountriesList(uiState.data)
    }
}

@Composable
fun CountriesList(countries: List<String>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .padding(40.dp)

    ) {
        items(
            countries, key = { it }
        ) {
            Text(
                it, modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            )
        }
    }
}
