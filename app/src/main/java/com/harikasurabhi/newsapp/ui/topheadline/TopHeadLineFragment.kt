package com.harikasurabhi.newsapp.ui.topheadline

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.harikasurabhi.newsapp.NewsApplication
import com.harikasurabhi.newsapp.R
import com.harikasurabhi.newsapp.data.model.Articles
import com.harikasurabhi.newsapp.databinding.TopHeadLineFragmentBinding
import com.harikasurabhi.newsapp.di.component.DaggerFragmentComponent
import com.harikasurabhi.newsapp.di.module.FragmentModule
import com.harikasurabhi.newsapp.ui.base.UiState
import kotlinx.coroutines.launch
import javax.inject.Inject

class TopHeadLineFragment : Fragment(R.layout.top_head_line_fragment) {

    @Inject
    lateinit var topHeadLineViewModel: TopHeadLineViewModel

    @Inject
    lateinit var adapter: TopHeadLineAdapter
    private var _binding: TopHeadLineFragmentBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        injectDependencies()
        super.onCreate(savedInstanceState)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = TopHeadLineFragmentBinding.bind(view)
        setUpObserver()
        setUpView()
    }

    private fun setUpObserver() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                topHeadLineViewModel.uiState.collect { state ->
                    when (state) {
                        is UiState.Error -> {
//                        Toast.makeText(this@TopHeadLineFragment, state.message, Toast.LENGTH_SHORT).show()
                        }

                        is UiState.Success -> {
                            renderList(state.data)
                            binding.newsList.visibility = View.VISIBLE
                            binding.progressBar.visibility = View.GONE
                        }

                        UiState.Loading -> {
                            binding.newsList.visibility = View.GONE
                            binding.progressBar.visibility = View.VISIBLE
                        }
                    }
                }
            }
        }
    }

    private fun setUpView() {
        val recyclerView = binding.newsList
        recyclerView.layoutManager = LinearLayoutManager(this.context)
        recyclerView.adapter = adapter

    }

    private fun injectDependencies() {
        DaggerFragmentComponent.builder()
            .fragmentModule(FragmentModule(this))
            .applicationComponent((requireActivity().application as NewsApplication).applicationComponent)
            .build()
            .inject(this)
    }

    fun renderList(articles: List<Articles>) {
        adapter.addData(articles)
        adapter.notifyDataSetChanged()
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}