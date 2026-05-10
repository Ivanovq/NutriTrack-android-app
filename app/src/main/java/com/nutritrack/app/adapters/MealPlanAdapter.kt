package com.nutritrack.app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.nutritrack.app.databinding.ItemMealBinding
import com.nutritrack.app.db.MealPlanEntity
import kotlin.math.roundToInt

class MealPlanAdapter(
    private val onDeleteClick: (MealPlanEntity) -> Unit,
    private val onItemClick: (MealPlanEntity) -> Unit
) : ListAdapter<MealPlanEntity, MealPlanAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(
        private val binding: ItemMealBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: MealPlanEntity) {
            binding.tvTitle.text = item.title
            binding.tvMealType.text = when (item.mealType) {
                "breakfast" -> "Breakfast"
                "lunch"     -> "Lunch"
                "dinner"    -> "Dinner"
                "snack"     -> "Snack"
                else        -> item.mealType
            }
            binding.tvCalories.text = "${item.calories.roundToInt()} kcal"
            binding.tvMacros.text = "П:${item.protein.roundToInt()}g  В:${item.carbs.roundToInt()}g  М:${item.fat.roundToInt()}g"

            Glide.with(binding.root.context)
                .load(item.image)
                .centerCrop()
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(binding.ivMeal)

            binding.btnDelete.setOnClickListener { onDeleteClick(item) }

            binding.root.setOnClickListener { onItemClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = ViewHolder(
        ItemMealBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    )

    override fun onBindViewHolder(holder: ViewHolder, position: Int) =
        holder.bind(getItem(position))

    class DiffCallback : DiffUtil.ItemCallback<MealPlanEntity>() {
        override fun areItemsTheSame(a: MealPlanEntity, b: MealPlanEntity) = a.id == b.id
        override fun areContentsTheSame(a: MealPlanEntity, b: MealPlanEntity) = a == b
    }
}
