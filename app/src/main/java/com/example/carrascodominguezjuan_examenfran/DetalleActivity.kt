package com.example.carrascodominguezjuan_examenfran

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.carrascodominguezjuan_examenfran.databinding.ActivityDetalleBinding
import com.example.carrascodominguezjuan_examenfran.db.Producto
import com.example.carrascodominguezjuan_examenfran.db.ProductoDatabaseHelper
import kotlinx.coroutines.launch
import java.util.Calendar

class DetalleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetalleBinding
    private var barList: ArrayList<Producto> = arrayListOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val mensaje = intent.getStringExtra("idProducto")

        // 🔥 Cargar datos con coroutines
            val db = ProductoDatabaseHelper(this)
            barList = db.getAllBares()

        Log.d("BARAKDÑLKDALKLÑDÑLSALDKÑ", barList[0].id.toString())
        if (mensaje != null)
            Log.d("BARAKDÑLKDALKLÑDÑLSALDKÑ", mensaje)
        else
            Log.d("BARAKDÑLKDALKLÑDÑLSALDKÑ", "Me cago en Dios")


            for ( bar in barList) {
                if (bar.id.toString().contains(mensaje!!)){
                    binding.tvNombre.text = bar.nombre
                    binding.tvCantidad.text = bar.cantidad.toString()
                    binding.tvCaducidad.text = bar.caducidad
                }

            }

    }
}