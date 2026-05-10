package com.nutritrack.app.db

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface MealPlanDao {

    @Query("SELECT * FROM meal_plan_items WHERE plannedDate = :date ORDER BY mealType")
    fun getMealsForDate(date: String): LiveData<List<MealPlanEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: MealPlanEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<MealPlanEntity>)

    @Query("DELETE FROM meal_plan_items WHERE id = :id")
    suspend fun deleteById(id: Int)

    @Query("DELETE FROM meal_plan_items WHERE plannedDate = :date")
    suspend fun clearForDate(date: String)

    @Query("SELECT SUM(calories) FROM meal_plan_items WHERE plannedDate = :date")
    fun getTotalCaloriesForDate(date: String): LiveData<Double?>

    @Query("DELETE FROM meal_plan_items WHERE plannedDate = :date")
    suspend fun deleteByDate(date: String)

}
