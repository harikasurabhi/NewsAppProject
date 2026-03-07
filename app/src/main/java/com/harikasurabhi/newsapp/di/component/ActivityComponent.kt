package com.harikasurabhi.newsapp.di.component

import com.harikasurabhi.newsapp.MainActivity
import com.harikasurabhi.newsapp.di.ActivityScope
import com.harikasurabhi.newsapp.di.module.ActivityModule
import dagger.Component

@ActivityScope
@Component(modules = [ActivityModule::class], dependencies = [ApplicationComponent::class])
interface ActivityComponent {

    fun inject(mainActivity: MainActivity)


}