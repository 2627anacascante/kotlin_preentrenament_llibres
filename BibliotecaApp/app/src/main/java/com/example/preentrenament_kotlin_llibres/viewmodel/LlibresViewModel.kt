package com.example.preentrenament_kotlin_llibres.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.preentrenament_kotlin_llibres.model.Disponibilitat
import com.example.preentrenament_kotlin_llibres.model.Llibre
import com.example.preentrenament_kotlin_llibres.model.LlibresRepository
import com.example.preentrenament_kotlin_llibres.view.LlibresAdapter

class LlibresViewModel : ViewModel(){

    private val _llibres = MutableLiveData<List<Llibre>>()

    val llibres: LiveData<List<Llibre>> = _llibres

    private var textCerca = ""
    private var nomesDisponibles = false

    private lateinit var adapter: LlibresAdapter

    init {
        actualitzarLlibres()
    }

    fun actualitzarLlibres() {
//        val resultat = ArrayList<Llibre>()
//        for (i in 0 until LlibresRepository.llibres.size) {
//            val llibre = LlibresRepository.llibres[i]
//            if (llibre.titol.contains(textCerca)) {
//                if (nomesDisponibles == false || llibre.disponibilitat is Disponibilitat.Disponible) {
//                    resultat.add(llibre)
//                }
//            }
//        }
//        adapter.setLlibres(resultat)
        _llibres.value = LlibresRepository.llibres.filter { llibre ->
            //recuperar todos los libros, y filtrar por llibre, titulo y autor
            val coincideixCerca = llibre.titol.contains(textCerca, ignoreCase = true)
                    ||llibre.autor.contains(textCerca, ignoreCase = true)
                    val coincideixDisponibilitat = !nomesDisponibles
                            || llibre.disponibilitat is Disponibilitat.Disponible
            coincideixCerca && coincideixDisponibilitat

        }
    }

    fun setTextCerca(s: String){
        textCerca = s
        actualitzarLlibres()
    }

    fun setNomesDisponibles(esActivat: Boolean) {
        nomesDisponibles = esActivat
        actualitzarLlibres()
    }
}