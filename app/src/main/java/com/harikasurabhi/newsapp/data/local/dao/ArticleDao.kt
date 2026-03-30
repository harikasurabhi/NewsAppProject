package com.harikasurabhi.newsapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import com.harikasurabhi.newsapp.data.local.entitiy.Article
import kotlinx.coroutines.flow.Flow

@Dao
interface ArticleDao{

    @Query("SELECT * FROM article")
    fun getAll(): Flow<List<Article>>

    @Insert
    fun insertAll(article: List<Article>)

    @Query("DELETE FROM article")
    fun deleteAll()

    @Transaction
    fun deleteAndInsertAll(listArticle: List<Article>){
        deleteAll()
       return insertAll(listArticle)
    }
}