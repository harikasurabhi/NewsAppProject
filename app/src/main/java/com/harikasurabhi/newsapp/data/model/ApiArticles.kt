package com.harikasurabhi.newsapp.data.model

import com.google.gson.annotations.SerializedName
import com.harikasurabhi.newsapp.data.local.entitiy.Article

data class ApiArticles(
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String,
    @SerializedName("url") val url: String,
    @SerializedName("urlToImage") val urlToImage: String,
//    @SerializedName("source")
//    val source: Source
)

fun ApiArticles.toEntityArticle(): Article {
    return Article(
        title = title,
        description = description,
        url = url,
        imageUrl = urlToImage
    )
}
