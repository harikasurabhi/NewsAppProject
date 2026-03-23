package com.harikasurabhi.newsapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.harikasurabhi.newsapp.databinding.ActivityMainBinding
import com.harikasurabhi.newsapp.di.component.DaggerActivityComponent
import com.harikasurabhi.newsapp.di.module.ActivityModule
import com.harikasurabhi.newsapp.ui.mainmenu.MenuFragment

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        injectDependencies()
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction().apply {
                replace(
                    R.id.fragment_container,
                    MenuFragment()
                ).commit()
            }
        }
        setUpObserver()
        setUpView()
    }

    fun setUpObserver() {

    }

    fun setUpView() {

    }

    fun injectDependencies() {
        DaggerActivityComponent.builder()
            .applicationComponent((application as NewsApplication).applicationComponent)
            .activityModule(ActivityModule(this)).build().inject(this)
    }
}

