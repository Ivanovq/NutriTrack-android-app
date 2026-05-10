package com.nutritrack.app.viewmodels

import android.content.Context
import androidx.lifecycle.*
import com.nutritrack.app.api.OpenAIClient
import com.nutritrack.app.db.CalorieLogEntity
import com.nutritrack.app.db.MealPlanEntity
import com.nutritrack.app.repository.NutritionRepository
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter



class MealPlanViewModel(private val repository: NutritionRepository) : ViewModel() {

    private val today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))

    private val _selectedDate = MutableLiveData(today)
    val selectedDate: LiveData<String> = _selectedDate

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun getMealsForDate(date: String) = repository.getMealsForDate(date)

    fun getCaloriesForDate(date: String) = repository.getMealCaloriesForDate(date)

    fun selectDate(date: String) { _selectedDate.value = date }

    fun generateAndSave(targetCalories: Int? = null, diet: String? = null) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val response = repository.generateMealPlan(targetCalories, diet)
                val date = _selectedDate.value ?: today
                val mealTypes = listOf("breakfast", "lunch", "dinner")
                repository.deleteMealsForDate(date)
                val entities = response.meals.mapIndexed { i, meal ->
                    MealPlanEntity(
                        recipeId = meal.id,
                        title = meal.title,
                        image = "https://spoonacular.com/recipeImages/${meal.image}",
                        calories = response.nutrients.calories / response.meals.size,
                        protein = response.nutrients.protein / response.meals.size,
                        carbs = response.nutrients.carbohydrates / response.meals.size,
                        fat = response.nutrients.fat / response.meals.size,
                        mealType = mealTypes.getOrElse(i) { "snack" },
                        plannedDate = date
                    )
                }
                repository.saveMeals(entities)
            } catch (e: Exception) {
                _error.value = e.localizedMessage ?: "Error while generating"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun deleteMealItem(id: Int) { viewModelScope.launch { repository.deleteMealItem(id) } }

    fun clearError() { _error.value = null }

    class Factory(private val context: Context) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            @Suppress("UNCHECKED_CAST")
            return MealPlanViewModel(NutritionRepository(context)) as T
        }
    }
}


class NutritionViewModel(private val repository: NutritionRepository) : ViewModel() {

    private val today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))

    private val _selectedDate = MutableLiveData(today)
    val selectedDate: LiveData<String> = _selectedDate

    fun getLogsForDate(date: String) = repository.getLogsForDate(date)

    fun getTotalCalories(date: String) = repository.getTotalCalories(date)
    fun getTotalProtein(date: String) = repository.getTotalProtein(date)
    fun getTotalCarbs(date: String) = repository.getTotalCarbs(date)
    fun getTotalFat(date: String) = repository.getTotalFat(date)

    fun selectDate(date: String) { _selectedDate.value = date }
    fun addLogWithAI(description: String, mealType: String) {
        viewModelScope.launch {
            try {
                val values = OpenAIClient.estimateNutrition(description)
                println("AI response values: $values")
                println("Selected date: ${_selectedDate.value}")

                repository.addLog(
                    CalorieLogEntity(
                        recipeId = null,
                        foodName = description,
                        calories = values["calories"] ?: 0.0,
                        protein = values["protein"] ?: 0.0,
                        carbs = values["carbs"] ?: 0.0,
                        fat = values["fat"] ?: 0.0,
                        servings = 1.0,
                        mealType = mealType,
                        logDate = _selectedDate.value ?: today
                    )
                )
                println("Log додаден: $description")
            } catch (e: Exception) {
               // _error.value = e.localizedMessage ?: "Грешка при проценка"
                println("Error adding log: ${e.localizedMessage}")
            }
        }
    }




    fun addLog(
        name: String, calories: Double, protein: Double,
        carbs: Double, fat: Double, mealType: String,
        recipeId: Int? = null, servings: Double = 1.0
    ) {
        viewModelScope.launch {
            repository.addLog(
                CalorieLogEntity(
                    recipeId = recipeId,
                    foodName = name,
                    calories = calories,
                    protein = protein,
                    carbs = carbs,
                    fat = fat,
                    servings = servings,
                    mealType = mealType,
                    logDate = _selectedDate.value ?: today
                )
            )
        }
    }

    fun deleteLog(id: Int) { viewModelScope.launch { repository.deleteLog(id) } }

    class Factory(private val context: Context) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            @Suppress("UNCHECKED_CAST")
            return NutritionViewModel(NutritionRepository(context)) as T
        }
    }
}
