package com.harikasurabhi.newsapp.di.module

import android.content.Context
import androidx.room.Room
import com.harikasurabhi.newsapp.NewsApplication
import com.harikasurabhi.newsapp.data.api.HttpClient
import com.harikasurabhi.newsapp.data.api.NetworkService
import com.harikasurabhi.newsapp.data.local.AppDatabase
import com.harikasurabhi.newsapp.data.local.AppDatabaseService
import com.harikasurabhi.newsapp.data.local.DatabaseService
import com.harikasurabhi.newsapp.di.ApplicationContext
import com.harikasurabhi.newsapp.di.BaseUrl
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
class ApplicationModule(private val newsApplication: NewsApplication) {

    @ApplicationContext
    @Provides
    fun providesContext(): Context {
        return newsApplication
    }

    @BaseUrl
    @Provides
    fun providesBaseUrl(): String = "https://newsapi.org/v2/"

    @Singleton
    @Provides
    fun providesHttpClient(): HttpClient {
        return HttpClient()
    }

    @Singleton
    @Provides
    fun providesGsonConverter(): GsonConverterFactory {
        return GsonConverterFactory.create()
    }

    @Singleton
    @Provides
    fun providesNetworkService(
        @BaseUrl baseUrl: String,
        gsonConverterFactory: GsonConverterFactory
    ): NetworkService {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(gsonConverterFactory)
            .build()
            .create(NetworkService::class.java)
    }

    @Singleton
    @Provides
    fun providesDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context, AppDatabase::class.java,
            "news-database"
        ).build()
    }

    @Provides
    @Singleton
    fun providesAppDataBaseService(appDatabase: AppDatabase): DatabaseService {
        return AppDatabaseService(appDatabase)
    }
}