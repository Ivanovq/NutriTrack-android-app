package com.nutritrack.app.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.nutritrack.app.databinding.ItemIngredientRecipeBinding
import com.nutritrack.app.models.RecipeByIngredient

class IngredientRecipeAdapter(
    private val onRecipeClick: (id: Int, title: String) -> Unit
) : ListAdapter<RecipeByIngredient, IngredientRecipeAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(
        private val binding: ItemIngredientRecipeBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(recipe: RecipeByIngredient) {
            binding.tvTitle.text = recipe.title

            binding.tvUsed.text = "✓ ${recipe.usedIngredientCount} already have."
            binding.tvMissed.text = "✗ ${recipe.missedIngredientCount} need"

            binding.tvUsed.setTextColor(Color.parseColor("#43A047"))
            binding.tvMissed.setTextColor(
                if (recipe.missedIngredientCount == 0) Color.parseColor("#43A047")
                else Color.parseColor("#E65100")
            )

            // Progress bar за match %
            val total = recipe.usedIngredientCount + recipe.missedIngredientCount
            val progress = if (total > 0)
                (recipe.usedIngredientCount * 100) / total else 0
            binding.progressMatch.progress = progress
            binding.tvMatchPercent.text = "$progress% match"

            Glide.with(binding.root.context)
                .load(recipe.image)
                .centerCrop()
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(binding.ivRecipe)

            binding.root.setOnClickListener {
                onRecipeClick(recipe.id, recipe.title)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = ViewHolder(
        ItemIngredientRecipeBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
    )

    override fun onBindViewHolder(holder: ViewHolder, position: Int) =
        holder.bind(getItem(position))

    class DiffCallback : DiffUtil.ItemCallback<RecipeByIngredient>() {
        override fun areItemsTheSame(a: RecipeByIngredient, b: RecipeByIngredient) = a.id == b.id
        override fun areContentsTheSame(a: RecipeByIngredient, b: RecipeByIngredient) = a == b
    }
}
