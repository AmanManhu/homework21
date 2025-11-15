package com.example.myapplication.ui.onboard.apadter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.data.OnBoardModel
import com.example.myapplication.databinding.ItemOnBoardBinding

class OnBoardAdapter(private val onBoardList: List<OnBoardModel>, val onStart: () -> Unit, val skip : (Int) -> Unit) : RecyclerView.Adapter<OnBoardAdapter.OnBoaardViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): OnBoaardViewHolder {
        val binding = ItemOnBoardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return OnBoaardViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: OnBoaardViewHolder,
        position: Int
    ) {
        val onBoardModel = onBoardList[position]

        holder.binding.apply {
            tvTitle.text = onBoardModel.title
            tvPodrobnee.text = onBoardModel.podrobnee
        }

        if (position == onBoardList.size - 1) {
            // Last page: Show Start, hide Skip
            holder.binding.btnStart.visibility = View.VISIBLE
            holder.binding.tvSkip.visibility = View.INVISIBLE
        } else {
            // Any other page: Hide Start, show Skip
            holder.binding.btnStart.visibility = View.INVISIBLE
            holder.binding.tvSkip.visibility = View.VISIBLE
        }

        // Set listeners
        holder.binding.tvSkip.setOnClickListener {
            skip(position)
        }
        holder.binding.btnStart.setOnClickListener {
            onStart()
        }
    }

    override fun getItemCount(): Int {
        return onBoardList.size
    }

    class OnBoaardViewHolder(val binding: ItemOnBoardBinding) : RecyclerView.ViewHolder(binding.root)
}