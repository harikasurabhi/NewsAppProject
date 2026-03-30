package com.harikasurabhi.newsapp.di.component

import com.harikasurabhi.newsapp.NewsApplication
import com.harikasurabhi.newsapp.data.api.NetworkService
import com.harikasurabhi.newsapp.data.local.DatabaseService
import com.harikasurabhi.newsapp.data.repository.CountriesRepository
import com.harikasurabhi.newsapp.data.repository.NewsSourceRepository
import com.harikasurabhi.newsapp.data.repository.TopHeadLineRepository
import com.harikasurabhi.newsapp.di.module.ApplicationModule
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [ApplicationModule::class])
interface ApplicationComponent {

    fun inject(application: NewsApplication)

    //expose funs
    fun getNetWorkService(): NetworkService
    fun getDatabaseService(): DatabaseService
    fun getTopHeadLineRepository(): TopHeadLineRepository
    fun getNewsSourceRepository(): NewsSourceRepository
    fun getCountriesRepository(): CountriesRepository

}