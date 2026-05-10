package com.nutritrack.app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nutritrack.app.databinding.ItemCalorieLogBinding
import com.nutritrack.app.db.CalorieLogEntity
import kotlin.math.roundToInt

class CalorieLogAdapter : ListAdapter<CalorieLogEntity, CalorieLogAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(
        private val binding: ItemCalorieLogBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(log: CalorieLogEntity) {
            binding.tvFoodName.text = log.foodName
            binding.tvMealType.text = when (log.mealType) {
                "breakfast" -> "Breakfast"
                "lunch"     -> "Lunch"
                "dinner"    -> "Dinner"
                "snack"     -> "Snack"
                else        -> log.mealType
            }
            val totalCal = (log.calories * log.servings).roundToInt()
            binding.tvCalories.text = "$totalCal kcal"
            val prot = (log.protein * log.servings).roundToInt()
            val carb = (log.carbs * log.servings).roundToInt()
            val fat = (log.fat * log.servings).roundToInt()
            binding.tvMacros.text = "П:${prot}g  В:${carb}g  М:${fat}g"
            if (log.servings != 1.0) {
                binding.tvServings.text = "x${log.servings}"
                binding.tvServings.visibility = android.view.View.VISIBLE
            } else {
                binding.tvServings.visibility = android.view.View.GONE
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = ViewHolder(
        ItemCalorieLogBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    )

    override fun onBindViewHolder(holder: ViewHolder, position: Int) =
        holder.bind(getItem(position))

    class DiffCallback : DiffUtil.ItemCallback<CalorieLogEntity>() {
        override fun areItemsTheSame(a: CalorieLogEntity, b: CalorieLogEntity) = a.id == b.id
        override fun areContentsTheSame(a: CalorieLogEntity, b: CalorieLogEntity) = a == b
    }
}
