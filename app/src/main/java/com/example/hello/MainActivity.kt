package com.example.hello

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var spinnerCategory: Spinner
    private lateinit var listViewItems: ListView

    private val categories = arrayOf("Đồ dùng", "Linh kiện")
    
    private val doDungItems = arrayOf("Sách", "Thước kẻ", "Bút chì", "Tẩy")
    private val doDungDescs = arrayOf("Dùng để đọc và học tập", "Dùng để kẻ đường thẳng", "Dùng để viết và vẽ", "Dùng để xóa vết chì")
    
    private val linhKienItems = arrayOf("Tai nghe", "Ốp lưng", "Chuột", "USB", "Bàn phím không dây")
    private val linhKienDescs = arrayOf("Dùng để nghe âm thanh", "Dùng để bảo vệ điện thoại", "Dùng để điều khiển máy tính", "Dùng để lưu trữ dữ liệu", "Thiết bị nhập liệu không dây")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinnerCategory = findViewById(R.id.spinnerCategory)
        listViewItems = findViewById(R.id.listViewItems)

        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCategory.adapter = spinnerAdapter

        spinnerCategory.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                updateListView(position)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun updateListView(categoryPosition: Int) {
        val items = if (categoryPosition == 0) doDungItems else linhKienItems
        val descs = if (categoryPosition == 0) doDungDescs else linhKienDescs

        val listAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, items)
        listViewItems.adapter = listAdapter

        listViewItems.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("ITEM_NAME", items[position])
            intent.putExtra("ITEM_DESC", descs[position])
            startActivity(intent)
        }
    }
}