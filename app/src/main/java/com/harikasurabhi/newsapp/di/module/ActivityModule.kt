package com.harikasurabhi.newsapp.di.module

import android.content.Context
import androidx.activity.ComponentActivity
import com.harikasurabhi.newsapp.di.ActivityContext
import dagger.Module
import dagger.Provides

@Module
class ActivityModule(private val mainActivity: ComponentActivity) {

    @ActivityContext
    @Provides
    fun providesContext(): Context{
        return mainActivity
    }
}