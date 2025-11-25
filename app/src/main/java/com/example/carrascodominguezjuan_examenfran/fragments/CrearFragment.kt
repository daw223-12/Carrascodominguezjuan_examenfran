package com.example.carrascodominguezjuan_examenfran.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.DatePicker
import android.widget.EditText
import android.widget.Toast
import com.example.carrascodominguezjuan_examenfran.R
import com.example.carrascodominguezjuan_examenfran.databinding.FragmentCrearBinding
import com.example.carrascodominguezjuan_examenfran.db.Producto
import com.example.carrascodominguezjuan_examenfran.db.ProductoDatabaseHelper
import java.util.Calendar

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [CrearFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class CrearFragment : Fragment() {

    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_crear, container, false)

        val editNombre = view.findViewById<EditText>(R.id.editNombre)
        val editCantidad = view.findViewById<EditText>(R.id.editCantidad)
        val editCaducidad = view.findViewById<DatePicker>(R.id.editCaducidad)
        val btnGuardar = view.findViewById<Button>(R.id.btnGuardarBar)

        val today = Calendar.getInstance()
        var dayPicked: Int = today.get(Calendar.DAY_OF_MONTH)
        var monthPicked: Int = today.get(Calendar.MONTH)
        var yearPiked: Int = today.get(Calendar.YEAR)
        editCaducidad.init(
            today.get(Calendar.YEAR),
            today.get(Calendar.MONTH),
            today.get(Calendar.DAY_OF_MONTH)
        ) { view, year, month, day ->
            // Display selected date in Toast message
            val msg = "You Selected: $day/${month+1}/$year"
            Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
            dayPicked = day;
            monthPicked = month
            yearPiked = year
        }

        btnGuardar.setOnClickListener {
            val producto = Producto(
                nombre = editNombre.text.toString(),
                cantidad = editCantidad.text.toString().toInt(),
                caducidad = "$dayPicked.tos/${monthPicked+1}/$yearPiked"
            )

            val db = ProductoDatabaseHelper(requireContext())
            val result = db.addBar(producto)

            if (result != -1L) {
                Toast.makeText(requireContext(), "Bar guardado ✅", Toast.LENGTH_SHORT).show()
                parentFragmentManager.popBackStack()
            } else {
                Toast.makeText(requireContext(), "Error al guardar", Toast.LENGTH_SHORT).show()
            }
        }



        return view
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment CrearFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            CrearFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}