
// DetallLlibreFragment.kt
/*
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RatingBar
import android.widget.TextView
import androidx.fragment.app.Fragment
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
        tvDisponibilitat.text = llibre.disponibilitat.nom

        // Només es pot reservar un llibre que estigui disponible
        btnReservar.isEnabled = llibre.disponibilitat is Disponibilitat.Disponible
    }
}
*/


// Layout XML: fragment_detall_llibre.xml
/*
<?xml version="1.0" encoding="utf-8"?>
<ScrollView xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:fillViewport="true">

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:padding="16dp">

        <TextView
            android:id="@+id/tvDetallTitol"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:textSize="24sp"
            android:textStyle="bold" />

        <TextView
            android:id="@+id/tvDetallAutor"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="4dp"
            android:textSize="18sp" />

        <RatingBar
            android:id="@+id/rbDetallValoracio"
            style="?android:attr/ratingBarStyleIndicator"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="16dp"
            android:numStars="5"
            android:stepSize="0.5"
            android:isIndicator="true" />

        <TextView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="24dp"
            android:text="Gènere"
            android:textSize="14sp"
            android:textStyle="bold" />

        <TextView
            android:id="@+id/tvDetallGenere"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:textSize="16sp" />

        <TextView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="16dp"
            android:text="Any de publicació"
            android:textSize="14sp"
            android:textStyle="bold" />

        <TextView
            android:id="@+id/tvDetallAny"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:textSize="16sp" />

        <TextView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="16dp"
            android:text="Disponibilitat"
            android:textSize="14sp"
            android:textStyle="bold" />

        <TextView
            android:id="@+id/tvDetallDisponibilitat"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:textSize="16sp" />

        <com.google.android.material.button.MaterialButton
            android:id="@+id/btnReservar"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="32dp"
            android:text="Reservar" />

        <com.google.android.material.button.MaterialButton
            android:id="@+id/btnTornar"
            style="@style/Widget.Material3.Button.OutlinedButton"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="8dp"
            android:text="Tornar" />

    </LinearLayout>

</ScrollView>
*/

// Gestió dels clics a la llista
/*

// Interfície per notificar el clic en un llibre
interface OnLlibreClickListener {
    fun onLlibreClick(llibre: Llibre)
}

// - El LlibresAdapter ha de rebre un OnLlibreClickListener pel constructor
//   i cridar-lo quan es faci clic en un ítem.
//
// - El LlibresFragment ha d'implementar la interfície OnLlibreClickListener.
//   Quan es faci clic en un llibre, ha de mostrar el detall:
//
//       val fragment = DetallLlibreFragment.newInstance(llibre.id)
//
//   i carregar-lo al contenidor de la MainActivity, de manera que en prémer
//   el botó "Tornar" o el botó enrere del sistema es torni a la llista.

*/
