package com.example.perpustakaan.db

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "PerpusDB", null, 1) {

    companion object {
        const val TABLE_BUKU = "buku"
        const val COL_ID = "idBuku"
        const val COL_JUDUL = "judul"
        const val COL_PENULIS = "penulis"
        const val COL_TAHUN = "tahun"
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE $TABLE_BUKU($COL_ID INTEGER PRIMARY KEY AUTOINCREMENT, $COL_JUDUL TEXT, $COL_PENULIS TEXT, $COL_TAHUN TEXT)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_BUKU")
        onCreate(db)
    }

    fun insertBuku(judul: String, penulis: String, tahun: String) =
        writableDatabase.insert(TABLE_BUKU, null, ContentValues().apply {
            put(COL_JUDUL, judul)
            put(COL_PENULIS, penulis)
            put(COL_TAHUN, tahun)
        })

    fun updateBuku(id: Int, judul: String, penulis: String, tahun: String) =
        writableDatabase.update(TABLE_BUKU,
            ContentValues().apply {
                put(COL_JUDUL, judul)
                put(COL_PENULIS, penulis)
                put(COL_TAHUN, tahun)
            },
            "$COL_ID=?", arrayOf(id.toString()))

    fun deleteBuku(id: Int) =
        writableDatabase.delete(TABLE_BUKU, "$COL_ID=?", arrayOf(id.toString()))

    fun searchBuku(query: String) =
        readableDatabase.rawQuery(
            "SELECT * FROM $TABLE_BUKU WHERE $COL_JUDUL LIKE ? OR $COL_PENULIS LIKE ?",
            arrayOf("%$query%", "%$query%")
        )
}
