package com.example.mynotes

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mynotes.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra("title")
        val content = intent.getStringExtra("content")
        val priority = intent.getStringExtra("priority")

        binding.detailTitle.text = title
        binding.detailContent.text = content
        binding.detailPriority.text = priority
    }
}
