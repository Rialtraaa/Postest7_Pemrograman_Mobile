package com.fakhri.prak7

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import com.fakhri.prak7.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.topAppBar)
        supportActionBar?.title = "Book Detail"

        val title = intent.getStringExtra("title")
        val releaseDate = intent.getStringExtra("releaseDate")
        val cover = intent.getStringExtra("cover")
        val originalTitle = intent.getStringExtra("originalTitle")
        val description = intent.getStringExtra("description")
        val pages = intent.getStringExtra("pages")

        binding.tvTitle.text = title
        binding.tvReleaseDate.text = releaseDate
        binding.tvOriginalTitle.text = originalTitle
        binding.tvDescription.text = description
        binding.tvPages.text = "Pages: $pages"

        Glide.with(this)
            .load(cover)
            .into(binding.imgBook)
    }
}