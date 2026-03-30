package com.harikasurabhi.newsapp.data.model

data class TopHeadLinesResponse(
    val status: String,
    val totalResults: Int,
    val articles: List<ApiArticles>
)