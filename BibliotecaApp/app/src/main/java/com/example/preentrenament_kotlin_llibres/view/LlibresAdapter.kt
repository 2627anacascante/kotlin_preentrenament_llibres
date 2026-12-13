package com.example.preentrenament_kotlin_llibres.view

//import Llibre

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.preentrenament_kotlin_llibres.R
import com.example.preentrenament_kotlin_llibres.model.Llibre

class LlibresAdapter(private val listener: OnLlibreClickListener) : RecyclerView.Adapter<LlibreViewHolder>() {

    private var llibres : List<Llibre> = emptyList()

    fun setLlibres(nousLlibres: List<Llibre>) {
        llibres = nousLlibres
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): LlibreViewHolder {
        //metodos inflater con variable vista/ view- el mismo siempre
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_llibre, parent, false)
        return LlibreViewHolder(view)
    }

    override fun onBindViewHolder(holder: LlibreViewHolder, position: Int) {
        holder.renderitza(llibres[position])
        holder.itemView.setOnClickListener {
            listener.onLlibreClick(llibres[position])//cada llibre
        }
    }

    override fun getItemCount(): Int {
        return llibres.size
    }
}