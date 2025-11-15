package com.example.myapplication.ui.main.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.myapplication.data.Serial
import com.example.myapplication.databinding.ItemFilmBinding

class SerialAdapter(
    private val serialList: ArrayList<Serial>, val onlclick:(Serial) -> Unit
) : RecyclerView.Adapter<SerialAdapter.SerialViewHolder>() {

   inner class SerialViewHolder(private val binding: ItemFilmBinding) : RecyclerView.ViewHolder(binding.root) {
        fun onBind(serial: Serial) {
            binding.tvName.text = serial.name
            binding.data.text = "${serial.episode} - ${serial.date}"
            Glide.with(binding.ivFilm.context)
                .load(serial.image)
                .into(binding.ivFilm)

            binding.root.setOnClickListener {
                onlclick(serial)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SerialViewHolder {
        return SerialViewHolder(
            ItemFilmBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun getItemCount(): Int {
        return serialList.size
    }

    override fun onBindViewHolder(holder: SerialViewHolder, position: Int) {
        holder.onBind(serialList[position])
    }
}