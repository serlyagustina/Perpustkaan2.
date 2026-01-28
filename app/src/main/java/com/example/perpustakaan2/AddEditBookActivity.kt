package com.example.perpustakaan

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.perpustakaan.databinding.ActivityAddEditBookBinding
import com.example.perpustakaan.db.DatabaseHelper

class AddEditBookActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditBookBinding
    private lateinit var dbHelper: DatabaseHelper
    private var bookId = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = "ActivityAddEditBookBinding.inflate(layoutInflater)"
        setContentView(binding.root)

        dbHelper = DatabaseHelper(this)

        bookId = intent.getIntExtra("id", 0)
        if (bookId != 0) loadBookData()

        binding.btnSave.setOnClickListener {
            val judul = binding.etJudul.text.toString()
            val penulis = binding.etPenulis.text.toString()
            val tahun = binding.etTahun.text.toString()

            if (judul.isEmpty() || penulis.isEmpty() || tahun.isEmpty()) {
                Toast.makeText(this, "Isi semua data!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (bookId == 0) {
                dbHelper.insertBuku(judul, penulis, tahun)
                Toast.makeText(this, "Buku ditambahkan!", Toast.LENGTH_SHORT).show()
            } else {
                dbHelper.updateBuku(bookId, judul, penulis, tahun)
                Toast.makeText(this, "Buku diperbarui!", Toast.LENGTH_SHORT).show()
            }
            finish()
        }

        // Tombol delete
        if (bookId != 0) {
            binding.btnDelete.visibility = android.view.View.VISIBLE
            binding.btnDelete.setOnClickListener {
                dbHelper.deleteBuku(bookId)
                Toast.makeText(this, "Buku dihapus!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }

    private fun loadBookData() {
        val cursor = dbHelper.readableDatabase.rawQuery(
            "SELECT * FROM ${DatabaseHelper.TABLE_BUKU} WHERE ${DatabaseHelper.COL_ID}=$bookId", null)
        if (cursor.moveToFirst()) {
            binding.etJudul.setText(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_JUDUL)))
            binding.etPenulis.setText(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_PENULIS)))
            binding.etTahun.setText(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_TAHUN)))
        }
        cursor.close()
    }
}
