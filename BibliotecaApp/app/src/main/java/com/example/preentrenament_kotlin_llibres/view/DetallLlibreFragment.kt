package com.example.preentrenament_kotlin_llibres.view

// DetallLlibreFragment.kt
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RatingBar
import android.widget.TextView
import androidx.fragment.app.Fragment
//import com.example.bibliotecaapp.R
import com.example.preentrenament_kotlin_llibres.R
import com.example.preentrenament_kotlin_llibres.model.Disponibilitat
import com.example.preentrenament_kotlin_llibres.model.Llibre
import com.example.preentrenament_kotlin_llibres.model.LlibresRepository
import com.google.android.material.button.MaterialButton
import com.google.android.material.snackbar.Snackbar

class DetallLlibreFragment : Fragment() {

    private lateinit var tvTitol: TextView
    private lateinit var tvAutor: TextView
    private lateinit var tvGenere: TextView
    private lateinit var tvAny: TextView
    private lateinit var rbValoracio: RatingBar
    private lateinit var tvDisponibilitat: TextView
    private lateinit var btnReservar: MaterialButton
    private lateinit var btnTornar: MaterialButton

    private var llibreActual: Llibre? = null

    companion object {
        private const val ARG_LLIBRE_ID = "llibre_id"

        fun newInstance(llibreId: Int): DetallLlibreFragment {
            val fragment = DetallLlibreFragment()
            fragment.arguments = Bundle().apply {
                putInt(ARG_LLIBRE_ID, llibreId)
            }
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val llibreId = arguments?.getInt(ARG_LLIBRE_ID, -1) ?: -1
        llibreActual = LlibresRepository.llibres.find { it.id == llibreId }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_detall_llibre, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initViews(view)
        setupButtons()

        llibreActual?.let { mostrarLlibre(it) }
    }

    private fun initViews(view: View) {
        tvTitol = view.findViewById(R.id.tvDetallTitol)
        tvAutor = view.findViewById(R.id.tvDetallAutor)
        tvGenere = view.findViewById(R.id.tvDetallGenere)
        tvAny = view.findViewById(R.id.tvDetallAny)
        rbValoracio = view.findViewById(R.id.rbDetallValoracio)
        tvDisponibilitat = view.findViewById(R.id.tvDetallDisponibilitat)
        btnReservar = view.findViewById(R.id.btnReservar)
        btnTornar = view.findViewById(R.id.btnTornar)
    }

    private fun setupButtons() {
        btnReservar.setOnClickListener {
            Snackbar.make(it, "Llibre reservat", Snackbar.LENGTH_SHORT).show()
            btnReservar.isEnabled = false
            tvDisponibilitat.text = Disponibilitat.Reservat.nom
        }

        btnTornar.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    private fun mostrarLlibre(llibre: Llibre) {
        tvTitol.text = llibre.titol
        tvAutor.text = llibre.autor
        tvGenere.text = llibre.genere.nom
        tvAny.text = llibre.any.toString()
        rbValoracio.rating = llibre.valoracio
        rbValoracio.contentDescription = getString(
            R.string.desc_valoracio_format,
            llibre.valoracio
        )
        tvDisponibilitat.text = llibre.disponibilitat.nom

        // Només es pot reservar un llibre que estigui disponible
        btnReservar.isEnabled = llibre.disponibilitat is Disponibilitat.Disponible
    }
}