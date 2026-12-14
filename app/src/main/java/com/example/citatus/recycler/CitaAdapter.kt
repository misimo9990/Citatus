package com.example.citatus.recycler

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.citatus.R
import com.example.citatus.databinding.ItemCitaBinding

class CitaAdapter(var items: List<Cita>) : RecyclerView.Adapter<CitaAdapter.CitaViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CitaViewHolder {
        val binding = ItemCitaBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CitaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CitaViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int {
        return items.size
    }

    class CitaViewHolder(
        private val binding: ItemCitaBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(cita: Cita) {
            binding.itemTitulo.text = cita.titulo
            binding.itemDescripcion.text = cita.descripcion

            Glide
                .with(binding.root.context)
                .load(cita.imagen)
                .into(binding.ImageViewItem)

            if (cita.fav) {
                binding.fav.setImageResource(R.drawable.ic_fav_true)
            } else {
                binding.fav.setImageResource(R.drawable.ic_fav_false)
            }

            binding.fav.setOnClickListener {
                if (cita.fav) {
                    binding.fav.setImageResource(R.drawable.ic_fav_false)
                } else {
                    binding.fav.setImageResource(R.drawable.ic_fav_true)
                }
                cita.fav = !cita.fav
            }
        }
    }
}
