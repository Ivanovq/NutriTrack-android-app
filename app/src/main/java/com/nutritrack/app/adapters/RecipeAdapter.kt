package com.nutritrack.app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.nutritrack.app.databinding.ItemRecipeBinding
import com.nutritrack.app.models.Recipe
import kotlin.math.roundToInt

class RecipeAdapter(
    private val onRecipeClick: (Recipe) -> Unit
) : ListAdapter<Recipe, RecipeAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(
        private val binding: ItemRecipeBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(recipe: Recipe) {
            binding.tvTitle.text = recipe.title
            binding.tvTime.text = if (recipe.readyInMinutes > 0) "${recipe.readyInMinutes} мин" else ""

            val calories = recipe.nutrition?.nutrients
                ?.firstOrNull { it.name == "Calories" }?.amount
            binding.tvCalories.text = if (calories != null) "${calories.roundToInt()} kcal" else ""

            Glide.with(binding.root.context)
                .load(recipe.image)
                .centerCrop()
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_gallery)
                .into(binding.ivRecipe)

            binding.root.setOnClickListener { onRecipeClick(recipe) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = ViewHolder(
        ItemRecipeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    )

    override fun onBindViewHolder(holder: ViewHolder, position: Int) =
        holder.bind(getItem(position))

    class DiffCallback : DiffUtil.ItemCallback<Recipe>() {
        override fun areItemsTheSame(a: Recipe, b: Recipe) = a.id == b.id
        override fun areContentsTheSame(a: Recipe, b: Recipe) = a == b
    }
}
