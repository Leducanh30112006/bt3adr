package com.example.hello

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val name = intent.getStringExtra("ITEM_NAME") ?: "N/A"
        val description = intent.getStringExtra("ITEM_DESC") ?: "Không có mô tả"

        findViewById<TextView>(R.id.textViewProductName).text = name
        findViewById<TextView>(R.id.textViewDescription).text = description
    }
}