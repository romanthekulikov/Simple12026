package com.example.main.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.main.databinding.ItemCocktailBinding
import com.example.main.domain.entities.Drink

class CocktailAdapter(private val cocktailList: List<Drink>) : RecyclerView.Adapter<CocktailAdapter.CocktailViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CocktailViewHolder {
        val binding = ItemCocktailBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CocktailViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CocktailViewHolder, position: Int) {
        holder.bind(cocktailList[position])
    }


    override fun getItemCount(): Int {
        return cocktailList.size
    }

    inner class CocktailViewHolder(private val binding: ItemCocktailBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Drink) {
            binding.nameCocktail.text = item.name
            Glide.with(binding.root).load(item.imageUrl).into(binding.imageCocktail)
        }
    }
}