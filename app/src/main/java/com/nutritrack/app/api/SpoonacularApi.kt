package com.nutritrack.app.api

import com.nutritrack.app.models.*
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface SpoonacularApi {


    @GET("recipes/complexSearch")
    suspend fun searchRecipes(
        @Query("query") query: String,
        @Query("cuisine") cuisine: String?,
        @Query("diet") diet: String?,
        @Query("maxCalories") maxCalories: Int?,
        @Query("number") number: Int,
        @Query("offset") offset: Int,
        @Query("addRecipeNutrition") addNutrition: Boolean
    ): RecipeSearchResponse

    @GET("recipes/{id}/information")
    suspend fun getRecipeById(
        @Path("id") id: Int,
        @Query("includeNutrition") includeNutrition: Boolean
    ): Recipe

    @GET("recipes/findByIngredients")
    suspend fun findByIngredients(
        @Query("ingredients") ingredients: String,
        @Query("number") number: Int,
        @Query("ranking") ranking: Int
    ): List<RecipeByIngredient>

    @GET("mealplanner/generate")
    suspend fun generateMealPlan(
        @Query("timeFrame") timeFrame: String,
        @Query("targetCalories") targetCalories: Int?,
        @Query("diet") diet: String?
    ): MealPlanResponse
}
