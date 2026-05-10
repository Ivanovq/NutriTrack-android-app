package com.nutritrack.app.models

import com.google.gson.annotations.SerializedName


data class RecipeSearchResponse(
    val results: List<Recipe>,
    val offset: Int,
    val number: Int,
    val totalResults: Int
)

data class Recipe(
    val id: Int,
    val title: String,
    val image: String?,
    val readyInMinutes: Int = 0,
    val servings: Int = 1,
    val summary: String? = null,
    val instructions: String? = null,
    val vegetarian: Boolean = false,
    val vegan: Boolean = false,
    val glutenFree: Boolean = false,
    val extendedIngredients: List<Ingredient> = emptyList(),
    val nutrition: NutritionWrapper? = null,
    val analyzedInstructions: List<AnalyzedInstruction> = emptyList()
)

data class Ingredient(
    val id: Int,
    val name: String,
    val amount: Double,
    val unit: String,
    val original: String
)

data class NutritionWrapper(
    val nutrients: List<Nutrient>
)

data class Nutrient(
    val name: String,
    val amount: Double,
    val unit: String,
    @SerializedName("percentOfDailyNeeds")
    val percentDailyNeeds: Double = 0.0
)

data class AnalyzedInstruction(
    val name: String,
    val steps: List<InstructionStep>
)

data class InstructionStep(
    val number: Int,
    val step: String
)

data class RecipeByIngredient(
    val id: Int,
    val title: String,
    val image: String?,
    val usedIngredientCount: Int,
    val missedIngredientCount: Int
)

data class MealPlanResponse(
    val meals: List<MealPlanItem>,
    val nutrients: MealPlanNutrients
)

data class MealPlanItem(
    val id: Int,
    val title: String,
    val image: String?,
    val readyInMinutes: Int,
    val servings: Int
)

data class MealPlanNutrients(
    val calories: Double,
    val protein: Double,
    val fat: Double,
    val carbohydrates: Double
)
