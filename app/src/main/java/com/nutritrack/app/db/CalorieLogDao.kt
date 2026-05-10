package com.nutritrack.app.db

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface CalorieLogDao {

    @Query("SELECT * FROM calorie_logs WHERE logDate = :date ORDER BY loggedAt")
    fun getLogsForDate(date: String): LiveData<List<CalorieLogEntity>>

    @Insert
    suspend fun insert(log: CalorieLogEntity)

    @Query("DELETE FROM calorie_logs WHERE id = :id")
    suspend fun deleteById(id: Int)

    @Query("SELECT SUM(calories * servings) FROM calorie_logs WHERE logDate = :date")
    fun getTotalCalories(date: String): LiveData<Double?>

    @Query("SELECT SUM(protein * servings) FROM calorie_logs WHERE logDate = :date")
    fun getTotalProtein(date: String): LiveData<Double?>

    @Query("SELECT SUM(carbs * servings) FROM calorie_logs WHERE logDate = :date")
    fun getTotalCarbs(date: String): LiveData<Double?>

    @Query("SELECT SUM(fat * servings) FROM calorie_logs WHERE logDate = :date")
    fun getTotalFat(date: String): LiveData<Double?>
}
