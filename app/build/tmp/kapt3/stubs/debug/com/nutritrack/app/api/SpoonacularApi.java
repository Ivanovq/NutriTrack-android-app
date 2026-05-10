package com.nutritrack.app.api;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\nJ0\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\r\u001a\u00020\u00062\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u0010J\"\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\u0013\u001a\u00020\b2\b\b\u0001\u0010\u0014\u001a\u00020\u0015H\u00a7@\u00a2\u0006\u0002\u0010\u0016JZ\u0010\u0017\u001a\u00020\u00182\b\b\u0001\u0010\u0019\u001a\u00020\u00062\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\u001c\u001a\u00020\b2\b\b\u0001\u0010\u001d\u001a\u00020\u0015H\u00a7@\u00a2\u0006\u0002\u0010\u001e\u00a8\u0006\u001f"}, d2 = {"Lcom/nutritrack/app/api/SpoonacularApi;", "", "findByIngredients", "", "Lcom/nutritrack/app/models/RecipeByIngredient;", "ingredients", "", "number", "", "ranking", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateMealPlan", "Lcom/nutritrack/app/models/MealPlanResponse;", "timeFrame", "targetCalories", "diet", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecipeById", "Lcom/nutritrack/app/models/Recipe;", "id", "includeNutrition", "", "(IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchRecipes", "Lcom/nutritrack/app/models/RecipeSearchResponse;", "query", "cuisine", "maxCalories", "offset", "addNutrition", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface SpoonacularApi {
    
    @retrofit2.http.GET(value = "recipes/complexSearch")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object searchRecipes(@retrofit2.http.Query(value = "query")
    @org.jetbrains.annotations.NotNull()
    java.lang.String query, @retrofit2.http.Query(value = "cuisine")
    @org.jetbrains.annotations.Nullable()
    java.lang.String cuisine, @retrofit2.http.Query(value = "diet")
    @org.jetbrains.annotations.Nullable()
    java.lang.String diet, @retrofit2.http.Query(value = "maxCalories")
    @org.jetbrains.annotations.Nullable()
    java.lang.Integer maxCalories, @retrofit2.http.Query(value = "number")
    int number, @retrofit2.http.Query(value = "offset")
    int offset, @retrofit2.http.Query(value = "addRecipeNutrition")
    boolean addNutrition, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.nutritrack.app.models.RecipeSearchResponse> $completion);
    
    @retrofit2.http.GET(value = "recipes/{id}/information")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getRecipeById(@retrofit2.http.Path(value = "id")
    int id, @retrofit2.http.Query(value = "includeNutrition")
    boolean includeNutrition, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.nutritrack.app.models.Recipe> $completion);
    
    @retrofit2.http.GET(value = "recipes/findByIngredients")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object findByIngredients(@retrofit2.http.Query(value = "ingredients")
    @org.jetbrains.annotations.NotNull()
    java.lang.String ingredients, @retrofit2.http.Query(value = "number")
    int number, @retrofit2.http.Query(value = "ranking")
    int ranking, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.nutritrack.app.models.RecipeByIngredient>> $completion);
    
    @retrofit2.http.GET(value = "mealplanner/generate")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object generateMealPlan(@retrofit2.http.Query(value = "timeFrame")
    @org.jetbrains.annotations.NotNull()
    java.lang.String timeFrame, @retrofit2.http.Query(value = "targetCalories")
    @org.jetbrains.annotations.Nullable()
    java.lang.Integer targetCalories, @retrofit2.http.Query(value = "diet")
    @org.jetbrains.annotations.Nullable()
    java.lang.String diet, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.nutritrack.app.models.MealPlanResponse> $completion);
}