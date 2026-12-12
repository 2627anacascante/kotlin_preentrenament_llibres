package com.example.preentrenament_kotlin_llibres.model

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