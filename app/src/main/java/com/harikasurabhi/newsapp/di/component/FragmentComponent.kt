package com.harikasurabhi.newsapp.di.component

import com.harikasurabhi.newsapp.di.FragmentScope
import com.harikasurabhi.newsapp.di.module.FragmentModule
import dagger.Component

@FragmentScope
@Component(modules = [FragmentModule::class])
interface FragmentComponent {


}