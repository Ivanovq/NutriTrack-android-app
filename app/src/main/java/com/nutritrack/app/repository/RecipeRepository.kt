package com.nutritrack.app.repository

import android.content.Context
import androidx.lifecycle.LiveData
import com.nutritrack.app.api.RetrofitClient
import com.nutritrack.app.db.AppDatabase
import com.nutritrack.app.db.RecipeEntity
import com.nutritrack.app.models.Recipe
import com.nutritrack.app.models.RecipeByIngredient
import com.nutritrack.app.models.RecipeSearchResponse

class RecipeRepository(context: Context) {

    private val api = RetrofitClient.api
    private val dao = AppDatabase.getInstance(context).recipeDao()


    suspend fun searchRecipes(
        query: String,
        diet: String? = null,
        cuisine: String? = null,
        maxCalories: Int? = null
    ): RecipeSearchResponse {
        return api.searchRecipes(
            query = query,
            cuisine = cuisine,
            diet = diet,
            maxCalories = maxCalories,
            number = 20,
            offset = 0,
            addNutrition = true
        )
    }

    suspend fun getRecipeById(id: Int): Recipe {
        return api.getRecipeById(
            id = id,
            includeNutrition = true
        )
    }

    suspend fun findByIngredients(ingredients: List<String>): List<RecipeByIngredient> {
        return api.findByIngredients(
            ingredients = ingredients.joinToString(","),
            number = 20,
            ranking = 1
        )
    }


    fun getSavedRecipes(): LiveData<List<RecipeEntity>> = dao.getAllSavedRecipes()

    fun isSaved(id: Int): LiveData<Boolean> = dao.isSaved(id)

    suspend fun saveRecipe(recipe: Recipe) {
        val nutrients = recipe.nutrition?.nutrients ?: emptyList()
        dao.insert(
            RecipeEntity(
                id = recipe.id,
                title = recipe.title,
                image = recipe.image,
                readyInMinutes = recipe.readyInMinutes,
                servings = recipe.servings,
                calories = nutrients.firstOrNull { it.name == "Calories" }?.amount ?: 0.0,
                protein = nutrients.firstOrNull { it.name == "Protein" }?.amount ?: 0.0,
                carbs = nutrients.firstOrNull { it.name == "Carbohydrates" }?.amount ?: 0.0,
                fat = nutrients.firstOrNull { it.name == "Fat" }?.amount ?: 0.0,
                summary = recipe.summary
            )
        )
    }

    suspend fun unsaveRecipe(id: Int) = dao.deleteById(id)
}
