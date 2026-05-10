package com.nutritrack.app.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.chip.Chip
import com.nutritrack.app.adapters.IngredientRecipeAdapter
import com.nutritrack.app.databinding.ActivityIngredientSearchBinding
import com.nutritrack.app.viewmodels.RecipeViewModel

class IngredientSearchActivity : AppCompatActivity() {

    private lateinit var binding: ActivityIngredientSearchBinding
    private val viewModel: RecipeViewModel by viewModels { RecipeViewModel.Factory(this) }
    private lateinit var adapter: IngredientRecipeAdapter
    private val ingredients = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityIngredientSearchBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Search by ingredients"
        binding.toolbar.setNavigationOnClickListener { finish() }

        setupRecyclerView()
        setupButtons()
        observeData()
    }

    private fun setupRecyclerView() {
        adapter = IngredientRecipeAdapter { id, title ->
            val intent = Intent(this, RecipeDetailActivity::class.java)
            intent.putExtra("RECIPE_ID", id)
            intent.putExtra("RECIPE_TITLE", title)
            startActivity(intent)
        }
        binding.rvResults.adapter = adapter
        binding.rvResults.layoutManager = LinearLayoutManager(this)
    }

    private fun setupButtons() {
        binding.btnAddIngredient.setOnClickListener { addIngredient() }

        binding.etIngredient.setOnEditorActionListener { _, _, _ ->
            addIngredient()
            true
        }

        binding.btnSearch.setOnClickListener {
            if (ingredients.isEmpty()) {
                Toast.makeText(this, "Add ingredient/s", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            viewModel.findByIngredients(ingredients.toList())
        }

        binding.btnClear.setOnClickListener {
            ingredients.clear()
            binding.chipGroupIngredients.removeAllViews()
            adapter.submitList(emptyList())
            binding.tvEmpty.visibility = View.GONE
            binding.tvResultsCount.visibility = View.GONE
            updateSearchButton()
        }
    }

    private fun addIngredient() {
        val text = binding.etIngredient.text.toString().trim()
        if (text.isEmpty()) return
        if (ingredients.contains(text.lowercase())) {
            Toast.makeText(this, "'$text' already added", Toast.LENGTH_SHORT).show()
            return
        }

        ingredients.add(text.lowercase())
        binding.etIngredient.text?.clear()

        val chip = Chip(this).apply {
            this.text = text
            isCloseIconVisible = true
            setOnCloseIconClickListener {
                ingredients.remove(text.lowercase())
                binding.chipGroupIngredients.removeView(this)
                updateSearchButton()
            }
        }
        binding.chipGroupIngredients.addView(chip)
        updateSearchButton()
    }

    private fun updateSearchButton() {
        binding.btnSearch.isEnabled = ingredients.isNotEmpty()
        binding.tvIngredientsCount.text = if (ingredients.isEmpty())
            "Add ingredients that you have"
        else
            "${ingredients.size} ingredients${if (ingredients.size == 1) "" else "s"} added"
    }

    private fun observeData() {
        viewModel.isLoading.observe(this) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }

        viewModel.ingredientRecipes.observe(this) { recipes ->
            if (recipes == null) return@observe
            adapter.submitList(recipes)
            if (recipes.isEmpty()) {
                binding.tvEmpty.visibility = View.VISIBLE
                binding.tvResultsCount.visibility = View.GONE
            } else {
                binding.tvEmpty.visibility = View.GONE
                binding.tvResultsCount.text = "Found ${recipes.size} recepies"
                binding.tvResultsCount.visibility = View.VISIBLE
            }
        }

        viewModel.error.observe(this) { error ->
            error?.let {
                Toast.makeText(this, it, Toast.LENGTH_LONG).show()
                viewModel.clearError()
            }
        }
    }
}
