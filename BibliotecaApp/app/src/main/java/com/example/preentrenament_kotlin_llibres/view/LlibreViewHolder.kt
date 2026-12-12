package com.example.preentrenament_kotlin_llibres.view

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.preentrenament_kotlin_llibres.R
import android.widget.RatingBar
import androidx.core.content.ContextCompat
import androidx.core.graphics.ColorUtils
import com.google.android.material.card.MaterialCardView
import com.google.android.material.color.MaterialColors
import com.example.preentrenament_kotlin_llibres.model.Disponibilitat
import com.example.preentrenament_kotlin_llibres.model.Llibre

class LlibreViewHolder(itemView: View)
    : RecyclerView.ViewHolder(itemView) {

        private val tvTitol: TextView = itemView.findViewById(R.id.tvTitol)

        private val tvAutor: TextView= itemView.findViewById(R.id.tvAutor)

        private val tvGenereAny : TextView = itemView.findViewById(R.id.tvGenereAny)

        private val rbValoracio: RatingBar = itemView.findViewById(R.id.rbValoracio)

        private val tvDisponibilitat : TextView = itemView.findViewById(R.id.tvDisponibilitat)

    fun renderitza(llibre : Llibre){
        tvTitol.text = llibre.titol
        tvAutor.text = llibre.autor
        tvGenereAny.text = "${llibre.genere.nom} · ${llibre.any}"
        // se concatena valores con ${} se concatena Strings con · ${}
        rbValoracio.rating = llibre.valoracio
        rbValoracio.contentDescription = itemView.context.getString(
            R.string.desc_valoracio_format,
            llibre.valoracio
        )
        tvDisponibilitat.text = llibre.disponibilitat.nom
        //tiene q mostrar disponibilitat en un color segun su estado
        val colorDisponibilitat = when (llibre.disponibilitat) {
            Disponibilitat.Disponible -> R.color.disponible
            Disponibilitat.Prestat -> R.color.prestat
            Disponibilitat.Reservat -> R.color.reservat
        }
        tvDisponibilitat.setTextColor(ContextCompat.getColor(itemView.context, colorDisponibilitat))
        //itemview- lo llamas pq necesita contexto- en q zona esta located para ejecutar cambio
        //ContextCompat clase heredada - para conseguir contexto
        itemView.alpha = if(llibre.disponibilitat == Disponibilitat.Prestat) 0.5f else 1f
        //alpha- transparencia
    }
}