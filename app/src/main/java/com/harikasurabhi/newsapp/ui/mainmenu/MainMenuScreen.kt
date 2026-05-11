package com.harikasurabhi.newsapp.ui.mainmenu

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MainMenuRoute(
    topHeadLineClick: () -> Unit, sourceButtonClick: () -> Unit, countriesButtonClick: () -> Unit,
    searchButtonClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .padding(30.dp)
    ) {
        MainMenuScreen(
            topHeadLineClick, sourceButtonClick, countriesButtonClick,
            searchButtonClick
        )
    }
}

@Composable
fun MainMenuScreen(
    topHeadLineClick: () -> Unit, sourceButtonClick: () -> Unit, countriesButtonClick: () -> Unit,
    searchButtonClick: () -> Unit
) {
    Column {
        TopHeadLineButton(topHeadLineClick)
        SourceButton(sourceButtonClick)
        CountriesButton(countriesButtonClick)
        SearchButton(searchButtonClick)
    }
}

@Composable
fun TopHeadLineButton(topHeadLineClick: () -> Unit) {
    Button(onClick = { topHeadLineClick() }, modifier = Modifier.fillMaxWidth()) {
        Text("TopHeadLines")
    }
}

@Composable
fun SourceButton(sourceButtonClick: () -> Unit) {
    Button(onClick = { sourceButtonClick() }, modifier = Modifier.fillMaxWidth()) {
        Text("Source")
    }
}

@Composable
fun CountriesButton(countriesButtonClick: () -> Unit) {
    Button(onClick = { countriesButtonClick() }, modifier = Modifier.fillMaxWidth()) {
        Text("Countries")
    }
}

@Composable
fun SearchButton(searchButtonClick: () -> Unit) {
    Button(
        onClick = { searchButtonClick() }, modifier = Modifier.fillMaxWidth()
    ) {
        Text("Search")
    }
}