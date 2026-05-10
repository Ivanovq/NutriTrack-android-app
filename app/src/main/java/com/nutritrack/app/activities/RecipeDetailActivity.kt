package com.nutritrack.app.activities

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.nutritrack.app.databinding.ActivityRecipeDetailBinding
import com.nutritrack.app.viewmodels.NutritionViewModel
import com.nutritrack.app.viewmodels.RecipeViewModel
import kotlin.math.roundToInt

class RecipeDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRecipeDetailBinding
    private val recipeViewModel: RecipeViewModel by viewModels { RecipeViewModel.Factory(this) }
    private val nutritionViewModel: NutritionViewModel by viewModels { NutritionViewModel.Factory(this) }

    private var recipeId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRecipeDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        recipeId = intent.getIntExtra("RECIPE_ID", -1)
        val title = intent.getStringExtra("RECIPE_TITLE") ?: ""

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = title
        binding.toolbar.setNavigationOnClickListener { finish() }

        if (recipeId != -1) {
            recipeViewModel.getRecipeById(recipeId)
        }

        observeData()
        setupButtons()
    }

    private fun observeData() {
        recipeViewModel.isLoading.observe(this) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
            binding.scrollContent.visibility = if (loading) View.GONE else View.VISIBLE
        }

        recipeViewModel.selectedRecipe.observe(this) { recipe ->
            binding.tvTitle.text = recipe.title
            binding.tvTime.text = "${recipe.readyInMinutes} min"
            binding.tvServings.text = "${recipe.servings} servings"

            Glide.with(this)
                .load(recipe.image)
                .centerCrop()
                .into(binding.ivRecipe)

            recipe.nutrition?.nutrients?.let { nutrients ->
                val cal = nutrients.firstOrNull { it.name == "Calories" }?.amount ?: 0.0
                val prot = nutrients.firstOrNull { it.name == "Protein" }?.amount ?: 0.0
                val carb = nutrients.firstOrNull { it.name == "Carbohydrates" }?.amount ?: 0.0
                val fat = nutrients.firstOrNull { it.name == "Fat" }?.amount ?: 0.0

                binding.tvCalories.text = "${cal.roundToInt()} kcal"
                binding.tvProtein.text = "${prot.roundToInt()}g"
                binding.tvCarbs.text = "${carb.roundToInt()}g"
                binding.tvFat.text = "${fat.roundToInt()}g"
            }

            val ingredients = recipe.extendedIngredients.joinToString("\n") { "• ${it.original}" }
            binding.tvIngredients.text = ingredients.ifEmpty { "No ingredients" }


            val steps = recipe.analyzedInstructions.firstOrNull()?.steps
                ?.joinToString("\n\n") { "${it.number}. ${it.step}" }
                ?: recipe.instructions
                ?: "No instructions."
            binding.tvInstructions.text = steps

            binding.chipVegetarian.visibility = if (recipe.vegetarian) View.VISIBLE else View.GONE
            binding.chipVegan.visibility = if (recipe.vegan) View.VISIBLE else View.GONE
            binding.chipGlutenFree.visibility = if (recipe.glutenFree) View.VISIBLE else View.GONE
        }

        recipeViewModel.isSaved(recipeId).observe(this) { saved ->
            binding.fabSave.setImageResource(
                if (saved) android.R.drawable.btn_star_big_on
                else android.R.drawable.btn_star_big_off
            )
        }

        recipeViewModel.error.observe(this) { error ->
            error?.let {
                Toast.makeText(this, it, Toast.LENGTH_LONG).show()
                recipeViewModel.clearError()
            }
        }
    }

    private fun setupButtons() {
        binding.fabSave.setOnClickListener {
            val recipe = recipeViewModel.selectedRecipe.value ?: return@setOnClickListener
            recipeViewModel.isSaved(recipeId).value?.let { saved ->
                if (saved) recipeViewModel.unsaveRecipe(recipeId)
                else recipeViewModel.saveRecipe(recipe)
            }
        }

        binding.btnLogToTracker.setOnClickListener {
            val recipe = recipeViewModel.selectedRecipe.value ?: return@setOnClickListener
            val mealTypes = arrayOf("Breakfast", "Lunch", "Dinner", "Snack")
            MaterialAlertDialogBuilder(this)
                .setTitle("Meal type")
                .setItems(mealTypes) { _, which ->
                    val nutrients = recipe.nutrition?.nutrients ?: emptyList()
                    nutritionViewModel.addLog(
                        name = recipe.title,
                        calories = nutrients.firstOrNull { it.name == "Calories" }?.amount ?: 0.0,
                        protein = nutrients.firstOrNull { it.name == "Protein" }?.amount ?: 0.0,
                        carbs = nutrients.firstOrNull { it.name == "Carbohydrates" }?.amount ?: 0.0,
                        fat = nutrients.firstOrNull { it.name == "Fat" }?.amount ?: 0.0,
                        mealType = mealTypes[which].lowercase(),
                        recipeId = recipe.id
                    )
                    Toast.makeText(this, "Added to tracker!", Toast.LENGTH_SHORT).show()
                }
                .show()
        }
    }
}
