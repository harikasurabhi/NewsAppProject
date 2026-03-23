package com.harikasurabhi.newsapp.di.component

import com.harikasurabhi.newsapp.di.FragmentScope
import com.harikasurabhi.newsapp.di.module.FragmentModule
import com.harikasurabhi.newsapp.ui.countries.CountriesFragment
import com.harikasurabhi.newsapp.ui.newssource.NewsSourceFragment
import com.harikasurabhi.newsapp.ui.topheadline.TopHeadLineFragment
import dagger.Component

@FragmentScope
@Component(modules = [FragmentModule::class], dependencies = [ApplicationComponent::class])
interface FragmentComponent {

    fun inject(fragment: TopHeadLineFragment)

    fun inject(fragment: NewsSourceFragment)

    fun inject(fragment: CountriesFragment)

}