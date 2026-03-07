package com.harikasurabhi.newsapp

import android.app.Application
import com.harikasurabhi.newsapp.data.api.HttpClient
import com.harikasurabhi.newsapp.data.api.NetworkService
import com.harikasurabhi.newsapp.di.component.ApplicationComponent
import com.harikasurabhi.newsapp.di.component.DaggerApplicationComponent
import com.harikasurabhi.newsapp.di.module.ApplicationModule
import javax.inject.Inject

class NewsApplication : Application() {

    lateinit var applicationComponent: ApplicationComponent

    @Inject
    lateinit var httpClient: HttpClient

    @Inject
    lateinit var networkService: NetworkService

    override fun onCreate() {
        super.onCreate()
        injectDependencies()
    }

    fun injectDependencies() {
        applicationComponent = DaggerApplicationComponent.builder()
            .applicationModule(ApplicationModule(this))
            .build()

        applicationComponent.inject(this)
    }

}