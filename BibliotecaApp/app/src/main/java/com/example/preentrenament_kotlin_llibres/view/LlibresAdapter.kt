package com.example.preentrenament_kotlin_llibres.view

//import Llibre

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.preentrenament_kotlin_llibres.model.Llibre

class LlibresAdapter : RecyclerView.Adapter<LlibreViewHolder>() {

    private var llibres = ArrayList<Llibre>()

    fun setLlibres(nousLlibres: List<Llibre>) {
        llibres = ArrayList(nousLlibres)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): LlibreViewHolder {
        TODO("Not yet implemented")
    }

    override fun onBindViewHolder(holder: LlibreViewHolder, position: Int) {
        holder.renderitza(llibres[position])
    }

    override fun getItemCount(): Int {
        return llibres.size
    }
}