package com.example.preentrenament_kotlin_llibres.view

import Llibre

import androidx.recyclerview.widget.RecyclerView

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