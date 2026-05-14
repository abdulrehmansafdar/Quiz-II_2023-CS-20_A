package com.example.quiz2.ui.activity

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.quiz2.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
    }

    private fun setupUI() {
        val title = intent.getStringExtra("title") ?: "No Title"
        val description = intent.getStringExtra("description") ?: "No Description"
        val image = intent.getStringExtra("image")
        val source = intent.getStringExtra("source") ?: "Unknown"
        val publishedAt = intent.getStringExtra("publishedAt") ?: "Unknown"
        val url = intent.getStringExtra("url") ?: ""

        binding.apply {
            tvDetailTitle.text = title
            tvDetailDescription.text = description
            tvDetailSource.text = "Source: $source"
            tvDetailPublishedAt.text = "Published: $publishedAt"

            // Load image
            if (!image.isNullOrEmpty()) {
                Glide.with(this@DetailActivity)
                    .load(image)
                    .centerCrop()
                    .into(ivDetailImage)
            }

            // Read More Button
            btnReadMore.setOnClickListener {
                if (url.isNotEmpty()) {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                    startActivity(intent)
                }
            }

            // Back Button
            btnBack.setOnClickListener {
                finish()
            }
        }
    }
}
