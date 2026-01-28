package com.example.perpustakaan
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.perpustakaan.databinding.ActivityBookListBinding
import com.example.perpustakaan.db.DatabaseHelper

class BookListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBookListBinding
    private lateinit var dbHelper: DatabaseHelper
    private val items = ArrayList<String>()
    private val ids = ArrayList<Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dbHelper = DatabaseHelper(this)

        // Search real‑time
        binding.searchView.setOnQueryTextListener(object : androidx.appcompat.widget.SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?) = false

            override fun onQueryTextChange(newText: String?): Boolean {
                loadList(newText)
                return true
            }
        })

        binding.btnAdd.setOnClickListener {
            startActivity(Intent(this, AddEditBookActivity::class.java))
        }

        binding.listBooks.setOnItemClickListener { _, _, position, _ ->
            val id = ids[position]
            startActivity(Intent(this, AddEditBookActivity::class.java).apply {
                putExtra("id", id)
            })
        }
    }

    override fun onResume() {
        super.onResume()
        loadList(null)
    }

    private fun loadList(filter: String?) {
        val cursor = if (!filter.isNullOrEmpty())
            dbHelper.searchBuku(filter)
        else
            dbHelper.readableDatabase.rawQuery("SELECT * FROM ${DatabaseHelper.TABLE_BUKU}", null)

        items.clear()
        ids.clear()
        while (cursor.moveToNext()) {
            val id = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_ID))
            val judul = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_JUDUL))
            val penulis = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_PENULIS))
            ids.add(id)
            items.add("$judul | $penulis")
        }
        binding.listBooks.adapter = ArrayAdapter(this,
            android.R.layout.simple_list_item_1, items)
        cursor.close()
    }
}
