package com.nutritrack.app.models

data class CalorieLog(
    val id: Int = 0,
    val recipeId: Int? = null,
    val foodName: String,
    val calories: Double,
    val protein: Double,
    val carbs: Double,
    val fat: Double,
    val servings: Double = 1.0,
    val mealType: String,
    val logDate: String
)

data class MealPlan(
    val id: Int = 0,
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
