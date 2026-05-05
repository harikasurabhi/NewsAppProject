package com.harikasurabhi.newsapp.di.module

import android.content.Context
import androidx.room.Room
import com.harikasurabhi.newsapp.data.api.HttpClient
import com.harikasurabhi.newsapp.data.api.NetworkService
import com.harikasurabhi.newsapp.data.local.AppDatabase
import com.harikasurabhi.newsapp.data.local.AppDatabaseService
import com.harikasurabhi.newsapp.data.local.DatabaseService
import com.harikasurabhi.newsapp.di.BaseUrl
import com.harikasurabhi.newsapp.utils.DefaultNetworkHelper
import com.harikasurabhi.newsapp.utils.NetworkHelper
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class ApplicationModule {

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

    @Provides
    fun providesNetworkHelper(@ApplicationContext context: Context): NetworkHelper {
        return DefaultNetworkHelper(context)
    }

    @Singleton
    @Provides
    fun providesAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "news_database"
        )
            .fallbackToDestructiveMigration(false)
            .build()
    }

    @Singleton
    @Provides
    fun providesAppDatabaseService(appDatabase: AppDatabase): DatabaseService {
        return AppDatabaseService(appDatabase)
    }
}