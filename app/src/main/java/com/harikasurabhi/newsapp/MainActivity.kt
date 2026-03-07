package com.harikasurabhi.newsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.harikasurabhi.newsapp.databinding.ActivityMainBinding
import com.harikasurabhi.newsapp.di.component.ActivityComponent
import com.harikasurabhi.newsapp.di.component.ApplicationComponent
import com.harikasurabhi.newsapp.di.component.DaggerActivityComponent
import com.harikasurabhi.newsapp.di.module.ActivityModule
import com.harikasurabhi.newsapp.ui.theme.NewsAppTheme
import javax.inject.Inject

class MainActivity : ComponentActivity() {
    @Inject
    lateinit var mainViewModel: MainViewModel
    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        injectDependencies()
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setUpObserver()
        setUpView()
    }

    fun setUpObserver(){

    }

    fun setUpView(){

    }

    fun injectDependencies(){
        DaggerActivityComponent.builder()
            .applicationComponent((application as NewsApplication).applicationComponent)
            .activityModule(ActivityModule(this))
            .build()
            .inject(this)
    }
}

