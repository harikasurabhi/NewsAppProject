package com.harikasurabhi.newsapp.ui.topheadline

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.bumptech.glide.Glide
import com.harikasurabhi.newsapp.data.local.entitiy.Article
import com.harikasurabhi.newsapp.data.model.ApiArticles
import com.harikasurabhi.newsapp.databinding.TopHeadLineItemViewBinding

class TopHeadLineAdapter(val articleList: ArrayList<Article>) :
    Adapter<TopHeadLineAdapter.TopHeadLineViewHolder>() {

    class TopHeadLineViewHolder(private val binding: TopHeadLineItemViewBinding) :
        ViewHolder(binding.root) {

        fun bind(articles: Article) {
            binding.title.text = articles.title
            binding.description.text = articles.description
            Glide.with(binding.imageView.context)
                .load(articles.imageUrl)
                .into(binding.imageView)
//            itemView.setOnClickListener {
//                va
//            }

        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TopHeadLineViewHolder {
        return TopHeadLineViewHolder(
            TopHeadLineItemViewBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(
        holder: TopHeadLineViewHolder,
        position: Int
    ) =
        holder.bind(articleList[position])


    override fun getItemCount(): Int {
        return articleList.size
    }

    fun addData(articles: List<Article>) {
        articleList.addAll(articles)
    }
}