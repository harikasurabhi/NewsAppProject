package com.harikasurabhi.newsapp.data.local

import com.harikasurabhi.newsapp.data.local.entitiy.Article
import kotlinx.coroutines.flow.Flow

interface DatabaseService {

    fun getArticles(): Flow<List<Article>>

    fun deleteAllAndInsertArticles(articles: List<Article>)
}