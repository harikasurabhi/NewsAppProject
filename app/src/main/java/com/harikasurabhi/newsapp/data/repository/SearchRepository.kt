package com.harikasurabhi.newsapp.data.repository

import com.harikasurabhi.newsapp.data.api.NetworkService
import com.harikasurabhi.newsapp.data.model.ApiArticles
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SearchRepository @Inject constructor(
    private val networkService: NetworkService
) {

    fun getNews(query: String): Flow<List<ApiArticles>> {
        return flow {
            emit(networkService.getNews(query).articles)
        }.flowOn(Dispatchers.IO)
    }
}