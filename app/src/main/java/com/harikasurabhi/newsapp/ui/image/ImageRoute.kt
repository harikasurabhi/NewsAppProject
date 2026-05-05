package com.harikasurabhi.newsapp.ui.image

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@Composable
fun ImageRoute(url: String) {
    Box(
        modifier = Modifier
            .fillMaxHeight()
            .fillMaxWidth()
            .padding(20.dp)
    ) {
        ImageScreen(url)
    }
}

@Composable
fun ImageScreen(url: String) {
    AsyncImage(
        model = url,
        contentDescription = "News Image",
        contentScale = ContentScale.Fit,
        alignment = Alignment.Center
    )
}