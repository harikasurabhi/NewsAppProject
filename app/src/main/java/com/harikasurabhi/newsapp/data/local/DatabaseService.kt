package com.harikasurabhi.newsapp.data.local

import com.harikasurabhi.newsapp.data.local.entitiy.Article
import kotlinx.coroutines.flow.Flow
import javax.inject.Singleton

interface DatabaseService {

    fun getArticles(): Flow<List<Article>>

    fun deleteAllAndInsertArticles(articles: List<Article>)
}