package com.harikasurabhi.newsapp.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CountriesRepository @Inject constructor() {

    fun getCountries(): Flow<List<String>> {
        return flow {
            emit(listOf("INDIA", "UK", "USA", "CHINA"))
        }
    }
}