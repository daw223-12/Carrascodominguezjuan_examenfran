package com.example.carrascodominguezjuan_examenfran.fragments

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteException
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.carrascodominguezjuan_examenfran.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

import com.example.carrascodominguezjuan_examenfran.fragments.placeholder.PlaceholderContent.PlaceholderItem
import com.example.carrascodominguezjuan_examenfran.databinding.FragmentProductoItemBinding
import com.example.carrascodominguezjuan_examenfran.db.Producto

/**
 * [RecyclerView.Adapter] that can display a [PlaceholderItem].
 * TODO: Replace the implementation with code for your data type.
 */
class MyProductoRecyclerViewAdapter(
    private val listaBares: List<Producto>,
    private val onItemClick: (Producto) -> Unit,
    private val onItemDelete: (Producto) -> Unit
) : RecyclerView.Adapter<MyProductoRecyclerViewAdapter.BarViewHolder>() {

    inner class BarViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nombre: TextView = itemView.findViewById(R.id.txtNombre)
        val btnEliminar: Button = itemView.findViewById(R.id.btnEliminar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BarViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.fragment_producto_item, parent, false)
        return BarViewHolder(view)
    }

    override fun onBindViewHolder(holder: BarViewHolder, position: Int) {
        val bar = listaBares[position]
        holder.nombre.text = bar.nombre

        holder.nombre.setOnClickListener {
            onItemClick(bar)
        }
        holder.btnEliminar.setOnClickListener {
            onItemDelete(bar)
        }

    }

    override fun getItemCount(): Int = listaBares.size


}