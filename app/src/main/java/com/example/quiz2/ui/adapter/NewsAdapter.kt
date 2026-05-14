package com.example.quiz2.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.quiz2.data.models.NewsArticle
import com.example.quiz2.databinding.ItemNewsArticleBinding

class NewsAdapter(
    private var articles: List<NewsArticle> = emptyList(),
    private val onItemClick: (NewsArticle) -> Unit
) : RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

    inner class NewsViewHolder(private val binding: ItemNewsArticleBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(article: NewsArticle) {
            binding.apply {
                tvTitle.text = article.title
                tvSource.text = article.source.name
                tvPublishedAt.text = "Published: ${article.publishedAt}"
                tvDescription.text = article.description ?: "No preview available"

                // Load image using Glide
                if (!article.image.isNullOrEmpty()) {
                    Glide.with(root.context)
                        .load(article.image)
                        .centerCrop()
                        .into(ivNewsImage)
                }

                root.setOnClickListener {
                    onItemClick(article)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val binding = ItemNewsArticleBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return NewsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        holder.bind(articles[position])
    }

    override fun getItemCount(): Int = articles.size

    fun updateArticles(newArticles: List<NewsArticle>) {
        articles = newArticles
        notifyDataSetChanged()
    }
}
