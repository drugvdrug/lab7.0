package com.example.newsapp.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.newsapp.data.Article
import com.example.newsapp.databinding.ItemNewsBinding

class NewsAdapter(
    private var articles: List<Article>,
    private val onItemClick: (Article) -> Unit
) : RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val binding = ItemNewsBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return NewsViewHolder(binding, onItemClick)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        holder.bind(articles[position])
    }

    override fun getItemCount(): Int = articles.size

    fun updateArticles(newArticles: List<Article>) {
        articles = newArticles
        notifyDataSetChanged()
    }

    class NewsViewHolder(
        private val binding: ItemNewsBinding,
        private val onItemClick: (Article) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(article: Article) {
            binding.apply {
                tvTitle.text = article.title
                tvSource.text = article.source
                tvPublishedAt.text = formatDate(article.publishedAt)
                tvDescription.text = article.description ?: "Нет описания"

                if (!article.urlToImage.isNullOrEmpty()) {
                    Glide.with(ivImage.context)
                        .load(article.urlToImage)
                        .placeholder(android.R.drawable.ic_menu_gallery)
                        .error(android.R.drawable.ic_menu_report_image)
                        .into(ivImage)
                }

                root.setOnClickListener {
                    onItemClick(article)
                }
            }
        }

        private fun formatDate(dateString: String): String {
            return try {
                val parts = dateString.split("T")
                parts[0]
            } catch (e: Exception) {
                dateString
            }
        }
    }
}