package com.nutritrack.app.repository

import android.content.Context
import androidx.lifecycle.LiveData
import com.nutritrack.app.api.RetrofitClient
import com.nutritrack.app.db.AppDatabase
import com.nutritrack.app.db.CalorieLogEntity
import com.nutritrack.app.db.MealPlanEntity
import com.nutritrack.app.models.MealPlanResponse

class NutritionRepository(context: Context) {

    private val api = RetrofitClient.api
    private val db = AppDatabase.getInstance(context)
    private val mealPlanDao = db.mealPlanDao()
    private val calorieLogDao = db.calorieLogDao()


    suspend fun generateMealPlan(
        targetCalories: Int? = null,
        diet: String? = null
    ): MealPlanResponse {
        return api.generateMealPlan(
            timeFrame = "day",
            targetCalories = targetCalories,
            diet = diet
        )
    }

    fun getMealsForDate(date: String): LiveData<List<MealPlanEntity>> =
        mealPlanDao.getMealsForDate(date)

    suspend fun saveMeals(items: List<MealPlanEntity>) =
        mealPlanDao.insertAll(items)

    suspend fun deleteMealItem(id: Int) = mealPlanDao.deleteById(id)

    fun getMealCaloriesForDate(date: String): LiveData<Double?> =
        mealPlanDao.getTotalCaloriesForDate(date)


    fun getLogsForDate(date: String): LiveData<List<CalorieLogEntity>> =
        calorieLogDao.getLogsForDate(date)

    suspend fun deleteMealsForDate(date: String) {
        mealPlanDao.deleteByDate(date)
    }

    suspend fun addLog(log: CalorieLogEntity) = calorieLogDao.insert(log)

    suspend fun deleteLog(id: Int) = calorieLogDao.deleteById(id)

    fun getTotalCalories(date: String): LiveData<Double?> =
        calorieLogDao.getTotalCalories(date)

    fun getTotalProtein(date: String): LiveData<Double?> =
        calorieLogDao.getTotalProtein(date)

    fun getTotalCarbs(date: String): LiveData<Double?> =
        calorieLogDao.getTotalCarbs(date)

    fun getTotalFat(date: String): LiveData<Double?> =
        calorieLogDao.getTotalFat(date)
}
