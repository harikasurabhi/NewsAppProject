package com.harikasurabhi.newsapp.di.component

import com.harikasurabhi.newsapp.NewsApplication
import com.harikasurabhi.newsapp.data.api.NetworkService
import com.harikasurabhi.newsapp.di.module.ApplicationModule
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [ApplicationModule::class])
interface ApplicationComponent {

    fun inject(application: NewsApplication)

    fun getNetWorkService(): NetworkService

}