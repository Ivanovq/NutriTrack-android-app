package com.nutritrack.app.activities

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.nutritrack.app.adapters.MealPlanAdapter
import com.nutritrack.app.databinding.ActivityMealPlanBinding
import com.nutritrack.app.viewmodels.MealPlanViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Calendar
import kotlin.math.roundToInt

class MealPlanActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMealPlanBinding
    private val viewModel: MealPlanViewModel by viewModels { MealPlanViewModel.Factory(this) }
    private lateinit var adapter: MealPlanAdapter
    private val dateFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    private val displayFormat = DateTimeFormatter.ofPattern("dd.MM.yyyy")
    private var currentDate = LocalDate.now()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMealPlanBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Meal planner"
        binding.toolbar.setNavigationOnClickListener { finish() }

        setupRecyclerView()
        setupButtons()
        loadDataForDate(currentDate)
    }

    private fun setupRecyclerView() {
        adapter = MealPlanAdapter(
            onDeleteClick = { item ->
                MaterialAlertDialogBuilder(this)
                    .setTitle("Delete meal")
                    .setMessage("Do you want to delete '${item.title}'?")
                    .setPositiveButton("Delete") { _, _ ->
                        viewModel.deleteMealItem(item.id)
                    }
                    .setNegativeButton("Cancel", null)
                    .show()
            },
            onItemClick = { item ->
                val intent = Intent(this, RecipeDetailActivity::class.java)
                intent.putExtra("RECIPE_ID", item.recipeId)
                intent.putExtra("RECIPE_TITLE", item.title)
                startActivity(intent)
            }
        )
        binding.rvMeals.adapter = adapter
        binding.rvMeals.layoutManager = LinearLayoutManager(this)
    }

    private fun setupButtons() {
        binding.btnPickDate.setOnClickListener {
            val cal = Calendar.getInstance()
            DatePickerDialog(this, { _, year, month, day ->
                currentDate = LocalDate.of(year, month + 1, day)
                loadDataForDate(currentDate)
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
        }

        binding.btnGenerate.setOnClickListener {
            val diets = arrayOf("NO constraints", "Vegetarian", " Vegan", "Gluten free", "Ketogenic")
            var selectedDiet: String? = null
            MaterialAlertDialogBuilder(this)
                .setTitle("Generate meal plan")
                .setItems(diets) { _, which ->
                    selectedDiet = if (which == 0) null else diets[which]
                    viewModel.generateAndSave(
                        targetCalories = 2000,
                        diet = selectedDiet
                    )
                }
                .show()
        }
    }

    private fun loadDataForDate(date: LocalDate) {
        val dateStr = date.format(dateFormat)
        binding.tvCurrentDate.text = date.format(displayFormat)
        viewModel.selectDate(dateStr)

        viewModel.getMealsForDate(dateStr).observe(this) { meals ->
            adapter.submitList(meals)
            binding.tvEmpty.visibility = if (meals.isEmpty()) View.VISIBLE else View.GONE
        }

        viewModel.getCaloriesForDate(dateStr).observe(this) { cal ->
            binding.tvTotalCalories.text = "Total: ${(cal ?: 0.0).roundToInt()} kcal"
        }

        viewModel.isLoading.observe(this) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }

        viewModel.error.observe(this) { error ->
            error?.let {
                Toast.makeText(this, it, Toast.LENGTH_LONG).show()
                viewModel.clearError()
            }
        }
    }
}
