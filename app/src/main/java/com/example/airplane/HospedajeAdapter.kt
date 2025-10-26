package com.example.airplane

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.airplane.databinding.ItemHospedajeBinding

class HospedajeAdapter(
    private var hospedajes: MutableList<HospedajeEntity>,
    private val listener: OnHospedajeClickListener
) : RecyclerView.Adapter<HospedajeAdapter.ViewHolder>() {

    interface OnHospedajeClickListener {
        fun onHospedajeClick(hospedaje: HospedajeEntity)
    }

    inner class ViewHolder(val binding: ItemHospedajeBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(hospedaje: HospedajeEntity) {
            binding.tvNombre.text = hospedaje.nombre
            binding.tvDireccion.text = hospedaje.direccion
            binding.tvPrecio.text = "S/ ${hospedaje.precio}"
            Glide.with(binding.ivImagen.context)
                .load(hospedaje.imagenUrl)
                .into(binding.ivImagen)

            binding.btnVerDetalles.setOnClickListener {
                listener.onHospedajeClick(hospedaje)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHospedajeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int = hospedajes.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(hospedajes[position])
    }

    fun updateList(newList: List<HospedajeEntity>) {
        hospedajes.clear()
        hospedajes.addAll(newList)
        notifyDataSetChanged()
    }
}