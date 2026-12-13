package com.example.preentrenament_kotlin_llibres.view

//import android.app.Fragment
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.recyclerview.widget.RecyclerView
//import com.example.bibliotecaapp.R
import com.example.preentrenament_kotlin_llibres.R
import com.example.preentrenament_kotlin_llibres.model.Disponibilitat
//import com.example.preentrenament_kotlin_llibres.R
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
import com.google.android.material.materialswitch.MaterialSwitch
import com.google.android.material.textfield.TextInputEditText
import com.example.preentrenament_kotlin_llibres.model.LlibresRepository
import com.example.preentrenament_kotlin_llibres.model.Llibre
import com.example.preentrenament_kotlin_llibres.viewmodel.LlibresViewModel
import com.example.preentrenament_kotlin_llibres.view.OnLlibreClickListener

class LlibresFragment : Fragment(), OnLlibreClickListener {

    private lateinit var recyclerView: RecyclerView
    private lateinit var etCerca: TextInputEditText
    private lateinit var switchDisponibles: MaterialSwitch
    private lateinit var fabAfegir: ExtendedFloatingActionButton
    private lateinit var adapter: LlibresAdapter
    private var textCerca = ""
    private var nomesDisponibles = false
    private val viewModel : LlibresViewModel by viewModels()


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
        viewModel.actualitzarLlibres()

        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        val listener: OnLlibreClickListener = this
        //obj de la misma clase OCL
        adapter = LlibresAdapter(listener)
        //this es el propio LlibresFragment
        recyclerView.adapter = adapter
    }//falta pasar la interfaz

    private fun setupCerca() {//iniciar setup
        etCerca.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int)
            {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int)
            {}

            override fun afterTextChanged(s: Editable?) {
                viewModel.setTextCerca(s.toString())
            }
        })
    }

    private fun setupFiltreDisponibles() {
        //switchDisponibles.setOnCheckedChangeListener{ _, isChecked ->
        switchDisponibles.setOnCheckedChangeListener{ _, esActivat ->
            //nomesDisponibles = isChecked
            viewModel.setNomesDisponibles(esActivat)
            //viewModel.actualitzarLlibres()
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

    private fun observeViewModel(){
        viewModel.llibres.observe(viewLifecycleOwner){ it->
            adapter.setLlibres(it)
        }
    }

    override fun onLlibreClick(llibre: Llibre) {
        //navegacion de 1 fragmento a otro
        parentFragmentManager.commit {
            replace(R.id.FragmentContainer, DetallLlibreFragment.newInstance(llibre.id))
            addToBackStack(null)//borrar la pila+ guarda historial cocherente
            setReorderingAllowed(true)// optimiza cambios y animaciones

        }
    }

}