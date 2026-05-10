package com.nutritrack.app.viewmodels

import android.content.Context
import androidx.lifecycle.*
import com.nutritrack.app.db.RecipeEntity
import com.nutritrack.app.models.Recipe
import com.nutritrack.app.models.RecipeByIngredient
import com.nutritrack.app.repository.RecipeRepository
import kotlinx.coroutines.launch

class RecipeViewModel(private val repository: RecipeRepository) : ViewModel() {


    private val _recipes = MutableLiveData<List<Recipe>>()
    val recipes: LiveData<List<Recipe>> = _recipes

    private val _ingredientRecipes = MutableLiveData<List<RecipeByIngredient>>()
    val ingredientRecipes: LiveData<List<RecipeByIngredient>> = _ingredientRecipes

    private val _selectedRecipe = MutableLiveData<Recipe>()
    val selectedRecipe: LiveData<Recipe> = _selectedRecipe

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    val savedRecipes: LiveData<List<RecipeEntity>> = repository.getSavedRecipes()


    fun searchRecipes(
        query: String,
        diet: String? = null,
        cuisine: String? = null,
        maxCalories: Int? = null
    ) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val response = repository.searchRecipes(query, diet, cuisine, maxCalories)
                _recipes.value = response.results
            } catch (e: Exception) {
                    _error.value = e.localizedMessage ?: "Error while searching"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun getRecipeById(id: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                _selectedRecipe.value = repository.getRecipeById(id)
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Error while loading"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun findByIngredients(ingredients: List<String>) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                _ingredientRecipes.value = repository.findByIngredients(ingredients)
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Error"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun saveRecipe(recipe: Recipe) {
        viewModelScope.launch { repository.saveRecipe(recipe) }
    }

    fun unsaveRecipe(id: Int) {
        viewModelScope.launch { repository.unsaveRecipe(id) }
    }

    fun isSaved(id: Int): LiveData<Boolean> = repository.isSaved(id)

    fun clearError() { _error.value = null }


    class Factory(private val context: Context) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            @Suppress("UNCHECKED_CAST")
            return RecipeViewModel(RecipeRepository(context)) as T
        }
    }
}
