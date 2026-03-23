package com.harikasurabhi.newsapp.ui.mainmenu

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.harikasurabhi.newsapp.R
import com.harikasurabhi.newsapp.databinding.MainMenuBinding
import com.harikasurabhi.newsapp.ui.countries.CountriesFragment
import com.harikasurabhi.newsapp.ui.newssource.NewsSourceFragment
import com.harikasurabhi.newsapp.ui.topheadline.TopHeadLineFragment

class MenuFragment : Fragment(R.layout.main_menu) {

    private var _binding: MainMenuBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = MainMenuBinding.bind(view)
        setUpObserver()
        setUpView()
    }

    private fun setUpObserver() {

    }

    private fun setUpView() {
        binding.topHeadlines.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, TopHeadLineFragment())
                .addToBackStack(null)
                .commit()
        }

        binding.newsSource.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, NewsSourceFragment())
                .addToBackStack(null)
                .commit()
        }

        binding.countries.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, CountriesFragment())
                .addToBackStack(null)
                .commit()
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}