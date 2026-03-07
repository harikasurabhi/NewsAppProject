package com.harikasurabhi.newsapp

import androidx.lifecycle.ViewModel
import com.harikasurabhi.newsapp.data.api.NetworkService
import javax.inject.Inject

class MainViewModel @Inject constructor(private val networkService: NetworkService): ViewModel() {

}