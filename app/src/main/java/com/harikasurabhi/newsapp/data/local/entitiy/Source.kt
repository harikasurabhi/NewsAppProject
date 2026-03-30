package com.harikasurabhi.newsapp.data.local.entitiy

import androidx.room.ColumnInfo

data class Source(
    @ColumnInfo(name = "name")
    val name: String = ""
)