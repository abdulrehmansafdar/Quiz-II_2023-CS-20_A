package com.example.quiz2

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.quiz2.data.remote.RetrofitInstance
import com.example.quiz2.databinding.ActivityMainBinding
import com.example.quiz2.ui.adapter.NewsAdapter
import com.example.quiz2.ui.activity.DetailActivity
import com.example.quiz2.ui.viewmodel.NewsViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: NewsViewModel
    private lateinit var newsAdapter: NewsAdapter

    private val countries = listOf(
        "us" to "United States",
        "gb" to "United Kingdom",
        "in" to "India",
        "pk" to "Pakistan",
        "cn" to "China",
        "ca" to "Canada",
        "au" to "Australia",
        "de" to "Germany",
        "fr" to "France",
        "jp" to "Japan",
        "br" to "Brazil",
        "mx" to "Mexico"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupViewModel()
        setupUI()
        observeViewModel()
    }

    private fun setupViewModel() {
        viewModel = ViewModelProvider(this, object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return NewsViewModel(RetrofitInstance.apiService) as T
            }
        }).get(NewsViewModel::class.java)
    }

    private fun setupUI() {
        // Setup RecyclerView
        newsAdapter = NewsAdapter { article ->
            val intent = Intent(this, DetailActivity::class.java).apply {
                putExtra("title", article.title)
                putExtra("description", article.description)
                putExtra("image", article.image)
                putExtra("source", article.source.name)
                putExtra("publishedAt", article.publishedAt)
                putExtra("url", article.url)
            }
            startActivity(intent)
        }

        binding.recyclerViewNews.apply {
            adapter = newsAdapter
            layoutManager = LinearLayoutManager(this@MainActivity)
        }

        // Setup Country Spinner
        val countryNames = countries.map { it.second }
        val spinnerAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            countryNames
        )
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCountry.adapter = spinnerAdapter

        // Setup Refresh Button
        binding.btnRefresh.setOnClickListener {
            val selectedPosition = binding.spinnerCountry.selectedItemPosition
            val selectedCountryCode = countries[selectedPosition].first
            viewModel.fetchNews(selectedCountryCode)
        }

        // Initial fetch (default: United States)
        viewModel.fetchNews("us")
    }

    private fun observeViewModel() {
        viewModel.newsList.observe(this) { articles ->
            newsAdapter.updateArticles(articles)
        }

        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) android.view.View.VISIBLE else android.view.View.GONE
        }

        viewModel.errorMessage.observe(this) { errorMessage ->
            if (errorMessage != null) {
                binding.tvErrorMessage.visibility = android.view.View.VISIBLE
                binding.tvErrorMessage.text =
                    "Error loading news. Check your connection and tap Refresh. Details: $errorMessage"
            } else {
                binding.tvErrorMessage.visibility = android.view.View.GONE
            }
        }
    }
}
