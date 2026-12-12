package com.example.preentrenament_kotlin_llibres.model

sealed class Disponibilitat(val nom: String) {
    object Disponible : Disponibilitat("Disponible")
    object Prestat : Disponibilitat("Prestat")
    object Reservat : Disponibilitat("Reservat")
}
//sealed class- objetos - solo habra ese tipo de clases
//enum class- solo ese tipo de variables