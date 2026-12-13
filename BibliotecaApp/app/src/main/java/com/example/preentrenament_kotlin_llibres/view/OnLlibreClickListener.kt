package com.example.preentrenament_kotlin_llibres.view

import com.example.preentrenament_kotlin_llibres.model.Llibre

interface OnLlibreClickListener {
    fun onLlibreClick(llibre: Llibre)
}

//this es el propio LlibresFragment:
//adapter = LlibresAdapter(this)

//LlibresFragment implementa OnLlibreClickListener,
// así que se puede pasar como escuchador A
//class LlibresFragment : Fragment(), OnLlibreClickListener

//El adaptador recibe el listener y, al pulsar un libro, ejecuta SU METODO:
//listener.onLlibreClick(llibres[position])

//Eso acaba llamando al mEtodo onLlibreClick() definido dentro de LlibresFragment.
//llamar a la clase y a la clase, y por herencia tiene este metodo disponible

//es 1 interfaz q nos permite detectar los clicks en un libro
//a partir de ese click ya definiremos los clicks que tiene q hacer

/*

### 2.2 Modificació del LlibresFragment (1 punt)
Hauràs de fer que el fragment implementi la interfície i navegui al detall
amb `DetallLlibreFragment.newInstance()`.
Tant el botó "Tornar" com el botó enrere del sistema han de tornar a la llista.
Llibrefragment->DetallLlibrefragment
DetallLlibrefragment-> Llibrefragment

## Part 2 instruccions
Gestió dels clics a la llista- Interface Llibre On Click Listener.kt

OK-El LlibresAdapter ha de rebre un OnLlibreClickListener pel constructor-> ()
i cridar-lo quan es faci clic en un ítem.

OK- El LlibresFragment ha d'implementar la interfície OnLlibreClickListener.
Quan es faci clic en un llibre, ha de mostrar el detall:

val fragment = DetallLlibreFragment.newInstance(llibre.id)

i carregar-lo al contenidor de la MainActivity (FRAGMENT CONTAINER- EL FRAGMENT PRINCIPAL DE LA  MAIN ACTIVITY XML),
 de manera que en prémer el botó "Tornar" o el botó enrere del sistema es torni a la llista.
* */