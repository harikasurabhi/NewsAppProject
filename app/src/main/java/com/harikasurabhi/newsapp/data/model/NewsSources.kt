package com.harikasurabhi.newsapp.data.model

import com.google.gson.annotations.SerializedName

data class NewsSources(
    @SerializedName("status")
    val status: String,
    @SerializedName("sources")
    val sources: List<Source>
)