package com.harikasurabhi.newsapp.di.module

import android.content.Context
import androidx.activity.ComponentActivity
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.harikasurabhi.newsapp.data.repository.TopHeadLineRepository
import com.harikasurabhi.newsapp.di.ActivityContext
import com.harikasurabhi.newsapp.ui.base.ViewModelProviderFactory
import com.harikasurabhi.newsapp.ui.topheadline.TopHeadLineAdapter
import com.harikasurabhi.newsapp.ui.topheadline.TopHeadLineViewModel
import dagger.Module
import dagger.Provides

@Module
class ActivityModule(private val activity: AppCompatActivity) {

    @ActivityContext
    @Provides
    fun providesContext(): Context {
        return activity
    }



}