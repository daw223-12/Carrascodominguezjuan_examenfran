package com.example.carrascodominguezjuan_examenfran.db

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteException
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log

class ProductoDatabaseHelper(context: Context) : SQLiteOpenHelper(
    context,
    DATABASE_NAME,
    null,
    DATABASE_VERSION
) {

    companion object {
        private const val DATABASE_NAME = "ProductosDatabase"
        private const val DATABASE_VERSION = 1

        // Tabla
        private const val TABLE_BAR = "bares"

        // Columnas
        private const val KEY_ID = "id"
        private const val KEY_NOMBRE = "nombre"
        private const val KEY_CANTIDAD = "cantidad"
        private const val KEY_CADUCIDAD = "caducidad"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val createTable = """
            CREATE TABLE ${com.example.carrascodominguezjuan_examenfran.db.ProductoDatabaseHelper.Companion.TABLE_BAR} (
                ${com.example.carrascodominguezjuan_examenfran.db.ProductoDatabaseHelper.Companion.KEY_ID} INTEGER PRIMARY KEY AUTOINCREMENT,
                ${com.example.carrascodominguezjuan_examenfran.db.ProductoDatabaseHelper.Companion.KEY_NOMBRE} TEXT NOT NULL,
                ${com.example.carrascodominguezjuan_examenfran.db.ProductoDatabaseHelper.Companion.KEY_CANTIDAD} INTEGER NOT NULL,
                ${com.example.carrascodominguezjuan_examenfran.db.ProductoDatabaseHelper.Companion.KEY_CADUCIDAD} TEXT
            );
        """.trimIndent()

        db!!.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS ${com.example.carrascodominguezjuan_examenfran.db.ProductoDatabaseHelper.Companion.TABLE_BAR}")
        onCreate(db)
    }

    fun addBar(bar: Producto): Long {
        return try {
            val db = writableDatabase
            val values = ContentValues().apply {
                put(com.example.carrascodominguezjuan_examenfran.db.ProductoDatabaseHelper.Companion.KEY_NOMBRE, bar.nombre)
                put(KEY_CANTIDAD, bar.cantidad)
                    put(KEY_CADUCIDAD, bar.caducidad)
            }

            val result = db.insert(com.example.carrascodominguezjuan_examenfran.db.ProductoDatabaseHelper.Companion.TABLE_BAR, null, values)
            db.close()
            result
        } catch (e: Exception) {
            Log.e("DB_ERROR", "Error al insertar bar", e)
            -1
        }
    }

    fun getAllBares(): ArrayList<Producto> {
        val lista = ArrayList<Producto>()
        val query = "SELECT * FROM $TABLE_BAR"
        val db = readableDatabase
        var cursor: Cursor? = null

        try {
            cursor = db.rawQuery(query, null)
        } catch (e: SQLiteException) {
            db.execSQL(query)
            return ArrayList()
        }

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID))
                val nombre = cursor.getString(cursor.getColumnIndexOrThrow(KEY_NOMBRE))
                val cantidad = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_CANTIDAD))
                val caducidad = cursor.getString(cursor.getColumnIndexOrThrow(KEY_CADUCIDAD))

                lista.add(
                    Producto(
                        id = id,
                        nombre = nombre,
                        cantidad = cantidad,
                        caducidad = caducidad,
                    )
                )
            } while (cursor.moveToNext())
        }

        cursor.close()
        return lista
    }
}