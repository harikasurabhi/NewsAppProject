package com.harikasurabhi.newsapp.ui.newssource

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.harikasurabhi.newsapp.data.model.Source
import com.harikasurabhi.newsapp.databinding.NewsSourceLineItemViewBinding

class NewsSourceAdapter(private val sourceList: ArrayList<Source>) :
    RecyclerView.Adapter<NewsSourceAdapter.NewsSourceViewHolder>() {

    class NewsSourceViewHolder(private val binding: NewsSourceLineItemViewBinding) :
        ViewHolder(binding.root) {
        fun bind(position: Int, sourceList: List<Source>) {
            binding.sourceId.text = sourceList[position].name
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NewsSourceViewHolder {
        return NewsSourceViewHolder(
            NewsSourceLineItemViewBinding.inflate(
                LayoutInflater.from(parent.context),
                parent, false
            )
        )
    }

    override fun onBindViewHolder(holder: NewsSourceViewHolder, position: Int) {
        holder.bind(position, sourceList)
    }

    override fun getItemCount(): Int {
        return sourceList.size
    }

    fun addData(source: List<Source>){
        sourceList.addAll(source)
    }
}

