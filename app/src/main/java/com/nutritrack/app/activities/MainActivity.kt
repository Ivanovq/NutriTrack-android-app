package com.nutritrack.app.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.nutritrack.app.adapters.RecipeAdapter
import com.nutritrack.app.databinding.ActivityMainBinding
import com.nutritrack.app.viewmodels.RecipeViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: RecipeViewModel by viewModels { RecipeViewModel.Factory(this) }
    private lateinit var adapter: RecipeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupSearch()
        setupNavigation()
        observeData()

        viewModel.searchRecipes("popular")
    }

    private fun setupRecyclerView() {
        adapter = RecipeAdapter { recipe ->
            val intent = Intent(this, RecipeDetailActivity::class.java)
            intent.putExtra("RECIPE_ID", recipe.id)
            intent.putExtra("RECIPE_TITLE", recipe.title)
            startActivity(intent)
        }
        binding.rvRecipes.adapter = adapter
        binding.rvRecipes.layoutManager = LinearLayoutManager(this)
    }

    private fun setupSearch() {
        binding.btnSearch.setOnClickListener {
            val query = binding.etSearch.text.toString().trim()
            if (query.isNotEmpty()) {
                viewModel.searchRecipes(query)
            }
        }
        binding.btnSearchByIngredients.setOnClickListener {
            startActivity(Intent(this, IngredientSearchActivity::class.java))
        }
    }

    private fun setupNavigation() {
        binding.btnMealPlan.setOnClickListener {
            startActivity(Intent(this, MealPlanActivity::class.java))
        }
        binding.btnTracker.setOnClickListener {
            startActivity(Intent(this, NutritionTrackerActivity::class.java))
        }
    }

    private fun observeData() {
        viewModel.recipes.observe(this) { recipes ->
            adapter.submitList(recipes)
            binding.tvEmpty.visibility =
                if (recipes.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
        }

        viewModel.isLoading.observe(this) { loading ->
            binding.progressBar.visibility =
                if (loading) android.view.View.VISIBLE else android.view.View.GONE
        }

        viewModel.error.observe(this) { error ->
            error?.let {
                android.widget.Toast.makeText(this, it, android.widget.Toast.LENGTH_LONG).show()
                viewModel.clearError()
            }
        }
    }
}
