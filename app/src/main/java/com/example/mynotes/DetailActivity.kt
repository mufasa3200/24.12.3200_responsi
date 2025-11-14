package com.example.mynotes

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val tvTitle: TextView = findViewById(R.id.tv_detail_title)
        val tvContent: TextView = findViewById(R.id.tv_detail_content)
        val tvPriority: TextView = findViewById(R.id.tv_detail_priority)


        val title = intent.getStringExtra("EXTRA_TITLE")
        val content = intent.getStringExtra("EXTRA_CONTENT")
        val priority = intent.getStringExtra("EXTRA_PRIORITY")


        tvTitle.text = title ?: "Data Tidak Ditemukan"
        tvContent.text = content ?: "Data Tidak Ditemukan"
        tvPriority.text = priority ?: "Data Tidak Ditemukan"
    }
}