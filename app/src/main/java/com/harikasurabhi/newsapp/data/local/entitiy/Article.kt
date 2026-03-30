package com.harikasurabhi.newsapp.data.local.entitiy

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "article")
data class Article(
    @PrimaryKey
    @ColumnInfo(name = "title")
    val title: String = "",
    @ColumnInfo(name = "description")
    val description: String? = "",
    @ColumnInfo(name = "url")
    val url: String? = "",
    @ColumnInfo(name = "urlToImage")
    val imageUrl: String ?= "",
//    @Embedded val source: Source
)
