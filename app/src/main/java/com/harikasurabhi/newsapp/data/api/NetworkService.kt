package com.harikasurabhi.newsapp.data.api

import com.harikasurabhi.newsapp.data.model.NewsSources
import com.harikasurabhi.newsapp.data.model.SearchResponse
import com.harikasurabhi.newsapp.data.model.TopHeadLinesResponse
import com.harikasurabhi.newsapp.utils.AppConstant.API_KEY
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query

interface NetworkService {

    @Headers("X-Api-Key: $API_KEY")
    @GET("top-headlines")
    suspend fun getTopHeadLines(@Query("country") country: String): TopHeadLinesResponse

    @GET("top-headlines/sources")
    suspend fun getNewsSources(
        @Query("apiKey") apiKey: String
    ): NewsSources

    @Headers("X-Api-Key: $API_KEY")
    @GET("top-headlines")
    suspend fun getTopHeadLinesFromNetwork(
        @Query("country") country: String,
        @Query("page") page: Int,
        @Query("pageSize") pageSize: Int
    ): TopHeadLinesResponse

    @Headers("X-Api-Key: $API_KEY", "User-Agent: ABC")
    @GET("everything")
    suspend fun getNews(
        @Query("q") query: String
    ): SearchResponse

}