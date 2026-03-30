package com.harikasurabhi.newsapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.harikasurabhi.newsapp.data.local.dao.ArticleDao
import com.harikasurabhi.newsapp.data.local.entitiy.Article
import com.harikasurabhi.newsapp.data.model.ApiArticles

@Database(entities = [Article::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun articleDao(): ArticleDao
}