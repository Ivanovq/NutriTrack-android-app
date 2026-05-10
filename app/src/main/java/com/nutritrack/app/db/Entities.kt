package com.nutritrack.app.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_recipes")
data class RecipeEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val image: String?,
    val readyInMinutes: Int,
    val servings: Int,
    val calories: Double,
    val protein: Double,
    val carbs: Double,
    val fat: Double,
    val summary: String?,
    val savedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "meal_plan_items")
data class MealPlanEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val recipeId: Int,
    val title: String,
    val image: String?,
    val calories: Double,
    val protein: Double,
    val carbs: Double,
    val fat: Double,
    val mealType: String,
    val plannedDate: String
)

@Entity(tableName = "calorie_logs")
data class CalorieLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val recipeId: Int?,
    val foodName: String,
    val calories: Double,
    val protein: Double,
    val carbs: Double,
    val fat: Double,
    val servings: Double = 1.0,
    val mealType: String,
    val logDate: String,
    val loggedAt: Long = System.currentTimeMillis()
)
