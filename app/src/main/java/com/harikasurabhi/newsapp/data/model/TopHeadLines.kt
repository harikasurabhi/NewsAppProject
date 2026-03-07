package com.harikasurabhi.newsapp.data.model

data class TopHeadLines(
    val status: String,
    val totalResults: Int,
    val articles: List<Articles>
)