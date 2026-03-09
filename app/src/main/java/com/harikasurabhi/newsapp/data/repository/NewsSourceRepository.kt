package com.harikasurabhi.newsapp.data.repository

import com.harikasurabhi.newsapp.data.api.NetworkService
import com.harikasurabhi.newsapp.data.model.Source
import com.harikasurabhi.newsapp.ui.base.UiState
import com.harikasurabhi.newsapp.utils.AppConstant
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import okhttp3.Dispatcher
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NewsSourceRepository @Inject constructor(private val networkService: NetworkService){

     fun getNewsSource(): Flow<List<Source>>{
        return flow {
           emit( networkService.getNewsSources(AppConstant.API_KEY))
        }.map {
            it.sources
        }.flowOn(Dispatchers.IO)

    }
}