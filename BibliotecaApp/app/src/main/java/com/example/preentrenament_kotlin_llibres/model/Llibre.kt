package com.example.preentrenament_kotlin_llibres.model

data class Llibre(
    val id: Int,
    val titol: String,
    val autor: String,
    val genere: Genere,
    val any: Int,
    val valoracio: Float,
    val disponibilitat: Disponibilitat
)