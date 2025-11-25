package com.example.carrascodominguezjuan_examenfran.fragments

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.lifecycleScope
import com.example.carrascodominguezjuan_examenfran.DetalleActivity
import com.example.carrascodominguezjuan_examenfran.R
import com.example.carrascodominguezjuan_examenfran.db.Producto
import com.example.carrascodominguezjuan_examenfran.db.ProductoDatabaseHelper
import com.example.carrascodominguezjuan_examenfran.fragments.placeholder.PlaceholderContent
import kotlinx.coroutines.launch

/**
 * A fragment representing a list of Items.
 */
class ProductoItemFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: MyProductoRecyclerViewAdapter
    private var barList: ArrayList<Producto> = arrayListOf()



    private var columnCount = 1

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_producto_item_list, container, false)

        recyclerView = view.findViewById(R.id.productsList)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        adapter = MyProductoRecyclerViewAdapter(
            listaBares = barList,
            onItemClick = { onItemClick(it) },
            onItemDelete =  { onItemDelete(it) },
        )
        recyclerView.adapter = adapter

        // 🔥 Cargar datos con coroutines
        viewLifecycleOwner.lifecycleScope.launch {
            val db = ProductoDatabaseHelper(requireContext())
            barList.clear()
            barList.addAll(db.getAllBares())
            adapter.notifyDataSetChanged()
        }
        return view
    }

    fun onItemClick(barSeleccionado: Producto) {
        Toast.makeText(requireContext(), "TOcado", Toast.LENGTH_SHORT).show()
        val intent = Intent(requireContext(), DetalleActivity::class.java)
        intent.putExtra("idProducto", barSeleccionado.id.toString())
        startActivity(intent)
    }

    fun onItemDelete(barSeleccionado: Producto) {
        barList.removeAt(barSeleccionado.id)
        adapter.notifyItemRemoved(barSeleccionado.id)
    }
}