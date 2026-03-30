package com.harikasurabhi.newsapp.data.local

import com.harikasurabhi.newsapp.data.local.entitiy.Article
import kotlinx.coroutines.flow.Flow

class AppDatabaseService(private val appDatabase: AppDatabase) : DatabaseService {

    override fun getArticles(): Flow<List<Article>> {
        return appDatabase.articleDao().getAll()
    }

    override fun deleteAllAndInsertArticles(articles: List<Article>) {
        appDatabase.articleDao().deleteAndInsertAll(articles)
    }

}