package com.harikasurabhi.newsapp.data.repository

import com.harikasurabhi.newsapp.data.api.NetworkService
import com.harikasurabhi.newsapp.data.model.Articles
import com.harikasurabhi.newsapp.utils.AppConstant.COUNTRY
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TopHeadLineRepository @Inject constructor(private val networkService: NetworkService) {

    fun getTopHeadLines(): Flow<List<Articles>> {
        return flow {
            emit(networkService.getTopHeadLines(COUNTRY))
        }.map {
            it.articles
        }
    }
}