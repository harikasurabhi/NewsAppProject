package com.harikasurabhi.newsapp.data.repository

import com.harikasurabhi.newsapp.data.api.NetworkService
import com.harikasurabhi.newsapp.data.local.DatabaseService
import com.harikasurabhi.newsapp.data.local.entitiy.Article
import com.harikasurabhi.newsapp.data.model.ApiArticles
import com.harikasurabhi.newsapp.data.model.toEntityArticle
import com.harikasurabhi.newsapp.utils.AppConstant.COUNTRY
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TopHeadLineRepository @Inject constructor(
    private val networkService: NetworkService, private val databaseService: DatabaseService
) {

    fun getTopHeadLinesFromNetwork(page: Int): Flow<List<ApiArticles>> {
        return flow {
            emit(networkService.getTopHeadLinesFromNetwork(COUNTRY, page, 10).articles)
        }.flowOn(Dispatchers.IO)
    }

//    fun getTopHeadLines(): Flow<List<Article>> {
//        return flow {
//            emit(networkService.getTopHeadLines(COUNTRY))
//        }.map { topHeadLinesResponse ->
//            topHeadLinesResponse.articles.map { apiArticles ->
//                apiArticles.toEntityArticle()
//            }
//        }.flatMapConcat {
//            flow { emit(databaseService.deleteAllAndInsertArticles(it)) }
//        }.flatMapConcat {
//            databaseService.getArticles()
//        }.flowOn(Dispatchers.IO)
//    }

    fun getTopHeadLines(): Flow<List<Article>> {
        return flow {
            emit(networkService.getTopHeadLines("us").articles)
        }.map { it ->
            it.map {
                it.toEntityArticle()
            }
        }.flatMapConcat {
            flow { emit(databaseService.deleteAllAndInsertArticles(it)) }
        }.flatMapConcat {
            databaseService.getArticles()
        }.flowOn(
            Dispatchers.IO
        )
    }

    fun getTopHeadLinesArticleFromDB(): Flow<List<Article>> {
        return databaseService.getArticles()
    }
}