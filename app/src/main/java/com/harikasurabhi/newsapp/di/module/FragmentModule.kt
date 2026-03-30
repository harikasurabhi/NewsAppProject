package com.harikasurabhi.newsapp.di.module

import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.harikasurabhi.newsapp.data.repository.CountriesRepository
import com.harikasurabhi.newsapp.data.repository.NewsSourceRepository
import com.harikasurabhi.newsapp.data.repository.TopHeadLineRepository
import com.harikasurabhi.newsapp.di.FragmentScope
import com.harikasurabhi.newsapp.ui.base.ViewModelProviderFactory
import com.harikasurabhi.newsapp.ui.countries.CountriesAdapter
import com.harikasurabhi.newsapp.ui.countries.CountriesViewModel
import com.harikasurabhi.newsapp.ui.newssource.NewsSourceAdapter
import com.harikasurabhi.newsapp.ui.newssource.NewsSourceViewModel
import com.harikasurabhi.newsapp.ui.topheadline.TopHeadLineAdapter
import com.harikasurabhi.newsapp.ui.topheadline.TopHeadLineViewModel
import com.harikasurabhi.newsapp.utils.DefaultNetworkHelper
import com.harikasurabhi.newsapp.utils.NetworkHelper
import dagger.Module
import dagger.Provides

@Module
class FragmentModule(private val fragment: Fragment) {

    @FragmentScope
    @Provides
    fun providesTopHeadLineViewModel(
        topHeadLineRepository: TopHeadLineRepository,
        networkHelper: NetworkHelper
    ): TopHeadLineViewModel {
        return ViewModelProvider(
            fragment,
            ViewModelProviderFactory(
                kClass = TopHeadLineViewModel::class,
                {
                    TopHeadLineViewModel(
                        topHeadLineRepository,
                        networkHelper
                    )
                }
            )
        )[TopHeadLineViewModel::class.java]
    }

    @Provides
    fun providesTopHeadLineAdapter() = TopHeadLineAdapter(ArrayList())

    @FragmentScope
    @Provides
    fun providesNewsViewModel(newsSourceRepository: NewsSourceRepository): NewsSourceViewModel {
        return ViewModelProvider(
            fragment,
            ViewModelProviderFactory(
                NewsSourceViewModel::class,
                { NewsSourceViewModel(newsSourceRepository) }
            )
        )[NewsSourceViewModel::class.java]
    }

    @FragmentScope
    @Provides
    fun providesCountriesViewModel(countriesRepository: CountriesRepository): CountriesViewModel {
        return ViewModelProvider(
            fragment,
            ViewModelProviderFactory(
                CountriesViewModel::class,
                { CountriesViewModel(countriesRepository) }
            )
        )[CountriesViewModel::class.java]
    }

    @Provides
    fun providesNewsSourceAdapter() = NewsSourceAdapter(ArrayList())

    @Provides
    fun providesCountriesAdapter() = CountriesAdapter(ArrayList())

    @Provides
    fun providesNetworkHelper(): NetworkHelper = DefaultNetworkHelper(fragment.context)
}