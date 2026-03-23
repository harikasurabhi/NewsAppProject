package com.harikasurabhi.newsapp.ui.countries

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.harikasurabhi.newsapp.NewsApplication
import com.harikasurabhi.newsapp.data.model.Countries
import com.harikasurabhi.newsapp.databinding.CountriesFragmentBinding
import com.harikasurabhi.newsapp.di.component.DaggerFragmentComponent
import com.harikasurabhi.newsapp.di.module.FragmentModule
import javax.inject.Inject

class CountriesFragment : Fragment(com.harikasurabhi.newsapp.R.layout.countries_fragment) {

    @Inject
    lateinit var countriesViewModel: CountriesViewModel

    private var _binding: CountriesFragmentBinding? = null
    private val binding get() = _binding!!

    @Inject
    lateinit var countriesAdapter: CountriesAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        injectDependencies()
        super.onCreate(savedInstanceState)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = CountriesFragmentBinding.bind(view)
        setUpObserver()
        setUpView()
    }

    fun setUpObserver() {

    }

    fun setUpView() {
        val countriesList = mutableListOf(
            Countries("India"),
            Countries("America"),
            Countries("Japan"),
            Countries("Australia")
        )
        val countriesAdapter = CountriesAdapter(countriesList)
        val recyclerView = binding.recyclerView
        recyclerView.layoutManager = LinearLayoutManager(this.context)
        recyclerView.adapter = countriesAdapter
        recyclerView.adapter?.notifyDataSetChanged()

    }

    fun injectDependencies() {
        DaggerFragmentComponent.builder()
            .fragmentModule(FragmentModule(this))
            .applicationComponent((requireActivity().application as NewsApplication).applicationComponent)
            .build()
            .inject(this)
    }
}
