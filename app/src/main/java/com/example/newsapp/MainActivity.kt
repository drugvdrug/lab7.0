package com.example.newsapp

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.example.newsapp.data.Article
import com.example.newsapp.ui.NewsAdapter
import com.example.newsapp.viewmodel.NewsViewModel
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var swipeRefreshLayout: SwipeRefreshLayout
    private lateinit var progressBar: ProgressBar
    private lateinit var adapter: NewsAdapter

    private val viewModel: NewsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupRecyclerView()
        observeData()
        setupSwipeRefresh()
    }

    private fun initViews() {
        recyclerView = findViewById(R.id.recyclerView)
        swipeRefreshLayout = findViewById(R.id.swipeRefreshLayout)
        progressBar = findViewById(R.id.progressBar)
    }

    private fun setupRecyclerView() {
        adapter = NewsAdapter(emptyList()) { article ->
            onArticleClick(article)
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun observeData() {
        lifecycleScope.launch {
            viewModel.articles.collect { articles ->
                adapter.updateArticles(articles)
                swipeRefreshLayout.isRefreshing = false
                progressBar.visibility = View.GONE

                if (articles.isEmpty()) {
                    Toast.makeText(
                        this@MainActivity,
                        "Нет новостей. Проверьте интернет и API ключ",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }

    private fun setupSwipeRefresh() {
        swipeRefreshLayout.setOnRefreshListener {
            viewModel.refreshNews()
        }

        progressBar.visibility = View.VISIBLE
    }

    private fun onArticleClick(article: Article) {
        Toast.makeText(this, "Выбрана статья: ${article.title}", Toast.LENGTH_SHORT).show()
    }
}