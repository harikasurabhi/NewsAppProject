package com.harikasurabhi.newsapp.ui.newssource

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.harikasurabhi.newsapp.NewsApplication
import com.harikasurabhi.newsapp.R
import com.harikasurabhi.newsapp.data.model.Source
import com.harikasurabhi.newsapp.databinding.NewsSourceFragmentBinding
import com.harikasurabhi.newsapp.di.component.DaggerFragmentComponent
import com.harikasurabhi.newsapp.di.module.FragmentModule
import com.harikasurabhi.newsapp.ui.base.UiState
import kotlinx.coroutines.launch
import javax.inject.Inject

class NewsSourceFragment : Fragment(R.layout.news_source_fragment) {

    @Inject
    lateinit var newsSourceViewModel: NewsSourceViewModel

    @Inject
    lateinit var newsSourceAdapter: NewsSourceAdapter

    private var _binding: NewsSourceFragmentBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        injectDependencies()
        super.onCreate(savedInstanceState)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = NewsSourceFragmentBinding.bind(view)
        setUpObserver()
        setUpView()
    }

    fun setUpObserver() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                newsSourceViewModel.uiState.collect {
                    when (it) {

                        is UiState.Error -> {
                            Toast.makeText(context, it.message, Toast.LENGTH_SHORT).show()
                        }

                        UiState.Loading -> {
                            binding.progressBar.visibility = View.VISIBLE
                            binding.newsSourceList.visibility = View.GONE

                        }

                        is UiState.Success -> {
                            renderList(it.data)
                            binding.progressBar.visibility = View.GONE
                            binding.newsSourceList.visibility = View.VISIBLE

                        }
                    }
                }
            }
        }
    }

    fun setUpView() {
        val recyclerView = binding.newsSourceList
        recyclerView.layoutManager = LinearLayoutManager(this.context)
        recyclerView.adapter = newsSourceAdapter
    }

    fun injectDependencies() {
        DaggerFragmentComponent.builder()
            .fragmentModule(FragmentModule(this))
            .applicationComponent((requireActivity().application as NewsApplication).applicationComponent)
            .build()
            .inject(this)
    }

    private fun renderList(source: List<Source>) {
        newsSourceAdapter.addData(source)
        newsSourceAdapter.notifyDataSetChanged()
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
