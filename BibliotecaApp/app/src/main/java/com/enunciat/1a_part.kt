package com.enunciat// Models
/*
data class Llibre(
val id: Int,
val titol: String,
val autor: String,
val genere: Genere,
val any: Int,
val valoracio: Float,
val disponibilitat: Disponibilitat
)

enum class Genere(val nom: String) {
NOVELLA("Novel·la"),
ASSAIG("Assaig"),
POESIA("Poesia"),
COMIC("Còmic")
}

sealed class Disponibilitat(val nom: String) {
object Disponible : Disponibilitat("Disponible")
object Prestat : Disponibilitat("Prestat")
object Reservat : Disponibilitat("Reservat")
}

// Object amb el llistat de llibres
object LlibresRepository {
val llibres = listOf(
Llibre(1, "La plaça del Diamant", "Mercè Rodoreda", Genere.NOVELLA, 1962, 4.5f, Disponibilitat.Disponible),
Llibre(2, "Mecanoscrit del segon origen", "Manuel de Pedrolo", Genere.NOVELLA, 1974, 4.0f, Disponibilitat.Prestat),
Llibre(3, "Solitud", "Víctor Català", Genere.NOVELLA, 1905, 4.0f, Disponibilitat.Disponible),
Llibre(4, "Nosaltres els valencians", "Joan Fuster", Genere.ASSAIG, 1962, 3.5f, Disponibilitat.Reservat),
Llibre(5, "Jo confesso", "Jaume Cabré", Genere.NOVELLA, 2011, 5.0f, Disponibilitat.Prestat),
Llibre(6, "Pedra de tartera", "Maria Barbal", Genere.NOVELLA, 1985, 4.0f, Disponibilitat.Disponible),
Llibre(7, "El quadern gris", "Josep Pla", Genere.ASSAIG, 1966, 4.5f, Disponibilitat.Disponible),
Llibre(8, "El poema de la rosa als llavis", "Joan Salvat-Papasseit", Genere.POESIA, 1923, 4.0f, Disponibilitat.Reservat),
Llibre(9, "Les aventures del Capità Calamar", "Anna Puig", Genere.COMIC, 2019, 3.0f, Disponibilitat.Prestat),
Llibre(10, "Diari d'una robot", "Pau Ferrer", Genere.COMIC, 2021, 3.5f, Disponibilitat.Disponible)
)
}

// Adapter per al RecyclerView
class LlibresAdapter : RecyclerView.Adapter<LlibreViewHolder>() {

    private var llibres = ArrayList<Llibre>()

    fun setLlibres(nousLlibres: List<Llibre>) {
        llibres = ArrayList(nousLlibres)
        notifyDataSetChanged()
    }

    override fun onBindViewHolder(holder: LlibreViewHolder, position: Int) {
        holder.renderitza(llibres[position])
    }

    override fun getItemCount(): Int {
        return llibres.size
    }
}

// Holder per a Llibre
class LlibreViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

}


// Fragment Llibres
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
import com.google.android.material.materialswitch.MaterialSwitch
import com.google.android.material.textfield.TextInputEditText

class LlibresFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var etCerca: TextInputEditText
    private lateinit var switchDisponibles: MaterialSwitch
    private lateinit var fabAfegir: ExtendedFloatingActionButton
    private lateinit var adapter: LlibresAdapter

    private var textCerca = ""
    private var nomesDisponibles = false

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_llibres, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recyclerView)
        etCerca = view.findViewById(R.id.etCerca)
        switchDisponibles = view.findViewById(R.id.switchDisponibles)
        fabAfegir = view.findViewById(R.id.fabAfegir)

        setupCerca()
        setupFiltreDisponibles()
        setupFab()

        // Carregar tots els llibres inicialment
        actualitzarLlibres()

        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        adapter = LlibresAdapter()
        recyclerView.adapter = adapter
    }

    private fun setupCerca() {
        etCerca.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            }

            override fun afterTextChanged(s: Editable?) {
                textCerca = s.toString()
                actualitzarLlibres()
            }
        })
    }

    private fun setupFiltreDisponibles() {
        switchDisponibles.setOnCheckedChangeListener { _, isChecked ->
            nomesDisponibles = isChecked
            actualitzarLlibres()
        }
    }

    private fun setupFab() {
        fabAfegir.setOnClickListener {
            Toast.makeText(requireContext(), "Funcionalitat no disponible", Toast.LENGTH_SHORT).show()
        }

        // El botó s'encongeix en fer scroll avall i s'estén en fer scroll amunt
        recyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)

                if (dy > 0 && fabAfegir.isExtended) {
                    fabAfegir.shrink()
                } else if (dy < 0 && !fabAfegir.isExtended) {
                    fabAfegir.extend()
                }
            }
        })
    }

    private fun actualitzarLlibres() {
        val resultat = ArrayList<Llibre>()
        for (i in 0 until LlibresRepository.llibres.size) {
            val llibre = LlibresRepository.llibres[i]
            if (llibre.titol.contains(textCerca)) {
                if (nomesDisponibles == false || llibre.disponibilitat is Disponibilitat.Disponible) {
                    resultat.add(llibre)
                }
            }
        }
        adapter.setLlibres(resultat)
    }
}


// Layout XML: fragment_llibres.xml
/*
<?xml version="1.0" encoding="utf-8"?>

<com.google.android.material.textfield.TextInputLayout
style="@style/Widget.Material3.TextInputLayout.OutlinedBox"
android:hint="Cerca per títol o autor"
app:startIconDrawable="@android:drawable/ic_menu_search">

    <com.google.android.material.textfield.TextInputEditText
    android:inputType="text"
    android:maxLines="1" />

</com.google.android.material.textfield.TextInputLayout>

<com.google.android.material.materialswitch.MaterialSwitch
android:text="Només disponibles" />

<androidx.recyclerview.widget.RecyclerView
android:clipToPadding="false"
android:paddingBottom="88dp" />

<com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
android:text="Afegir"
app:icon="@android:drawable/ic_input_add" />
*/

// Layout XML: item_llibre.xml
/*
<?xml version="1.0" encoding="utf-8"?>
<com.google.android.material.card.MaterialCardView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_margin="8dp"
    app:cardElevation="2dp"
    app:cardCornerRadius="8dp">

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:padding="16dp">

        <TextView
            android:id="@+id/tvTitol"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:textSize="18sp"
            android:textStyle="bold" />

        <TextView
            android:id="@+id/tvAutor"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:textSize="14sp" />

        <LinearLayout
            android:layout_marginTop="8dp">

            <TextView
                android:id="@+id/tvGenereAny"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:textSize="14sp" />

            <RatingBar
                android:id="@+id/rbValoracio"
                style="?android:attr/ratingBarStyleSmall"
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:isIndicator="true"
                android:numStars="5"
                android:stepSize="0.5" />

        </LinearLayout>

        <TextView
            android:id="@+id/tvDisponibilitat"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="4dp"
            android:textSize="14sp"
            android:textStyle="bold" />

    </LinearLayout>

</com.google.android.material.card.MaterialCardView>
*/

// build.gradle.kts (app)
/*
dependencies {
    ...
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.constraintlayout)
    ...
}
*/
*/