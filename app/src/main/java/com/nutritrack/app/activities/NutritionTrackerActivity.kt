package com.nutritrack.app.activities

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.textfield.TextInputEditText
import com.nutritrack.app.R
import com.nutritrack.app.adapters.CalorieLogAdapter
import com.nutritrack.app.databinding.ActivityNutritionTrackerBinding
import com.nutritrack.app.viewmodels.NutritionViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import kotlin.math.roundToInt

class NutritionTrackerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNutritionTrackerBinding
    private val viewModel: NutritionViewModel by viewModels { NutritionViewModel.Factory(this) }
    private lateinit var adapter: CalorieLogAdapter
    private val today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))
    private val calorieGoal = 2000

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNutritionTrackerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Nutrition tracker!"
        binding.toolbar.setNavigationOnClickListener { finish() }

        setupRecyclerView()
        setupFab()
        observeData()
    }

    private fun setupRecyclerView() {
        adapter = CalorieLogAdapter()
        binding.rvLogs.adapter = adapter
        binding.rvLogs.layoutManager = LinearLayoutManager(this)

        ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {
            override fun onMove(rv: RecyclerView, vh: RecyclerView.ViewHolder, t: RecyclerView.ViewHolder) = false
            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val log = adapter.currentList[viewHolder.adapterPosition]
                viewModel.deleteLog(log.id)
                Toast.makeText(this@NutritionTrackerActivity, "Deleted", Toast.LENGTH_SHORT).show()
            }
        }).attachToRecyclerView(binding.rvLogs)
    }

    private fun setupFab() {
        binding.fabAdd.setOnClickListener { showAddLogDialog() }
    }

    private fun showAddLogDialog() {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_quick_log, null)
        val etDescription = dialogView.findViewById<TextInputEditText>(R.id.etMealDescription)

        val mealTypes = arrayOf("Breakfast", "Lunch", "Dinner", "Snack")
        var selectedMealType = "breakfast"
        val mealTypeKeys = arrayOf("breakfast", "lunch", "dinner", "snack")

        MaterialAlertDialogBuilder(this)
            .setTitle("Add meal")
            .setView(dialogView)
            .setNeutralButton("Type: Breakfast", null)
            .setPositiveButton("Save") { _, _ ->
                val description = etDescription?.text.toString().ifBlank { "Meal" }
                viewModel.addLogWithAI(description, selectedMealType)
                Toast.makeText(this, "Added!", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
            .also { dialog ->
                dialog.getButton(androidx.appcompat.app.AlertDialog.BUTTON_NEUTRAL)
                    ?.setOnClickListener {
                        MaterialAlertDialogBuilder(this)
                            .setTitle("Meal type")
                            .setItems(mealTypes) { _, which ->
                                selectedMealType = mealTypeKeys[which]
                                dialog.getButton(androidx.appcompat.app.AlertDialog.BUTTON_NEUTRAL)
                                    ?.text = "Meal type: ${mealTypes[which]}"
                            }
                            .show()
                    }
            }
    }


    private fun observeData() {
        viewModel.getLogsForDate(today).observe(this) { logs ->
            adapter.submitList(logs)
            binding.tvNoLogs.visibility = if (logs.isEmpty()) View.VISIBLE else View.GONE
        }

        viewModel.getTotalCalories(today).observe(this) { cal ->
            val consumed = (cal ?: 0.0).roundToInt()
            val remaining = (calorieGoal - consumed).coerceAtLeast(0)
            val progress = ((consumed.toFloat() / calorieGoal) * 100).coerceIn(0f, 100f).toInt()
            binding.tvCaloriesConsumed.text = consumed.toString()
            binding.tvCaloriesGoal.text = "/ $calorieGoal kcal"
            binding.tvRemaining.text = "$remaining remaining"
            binding.progressCalories.progress = progress
        }

        viewModel.getTotalProtein(today).observe(this) { p ->
            binding.tvProtein.text = "${(p ?: 0.0).roundToInt()}g"
        }
        viewModel.getTotalCarbs(today).observe(this) { c ->
            binding.tvCarbs.text = "${(c ?: 0.0).roundToInt()}g"
        }
        viewModel.getTotalFat(today).observe(this) { f ->
            binding.tvFat.text = "${(f ?: 0.0).roundToInt()}g"
        }
    }
}
