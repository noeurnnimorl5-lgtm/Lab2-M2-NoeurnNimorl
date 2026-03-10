package com.example.recipefinder.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipefinder.data.model.Category
import com.example.recipefinder.data.model.FavouriteMeal
import com.example.recipefinder.data.model.Meal
import com.example.recipefinder.data.repository.MealRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
//like Waiter (ViewModel)  think of ordering food
@HiltViewModel
class MealViewModel @Inject constructor(
    private val repository: MealRepository
) : ViewModel() {

    private val _meals = MutableStateFlow<List<Meal>>(emptyList())
    val meals: StateFlow<List<Meal>> = _meals.asStateFlow()

    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories: StateFlow<List<Category>> = _categories.asStateFlow()

    private val _selectedMeal = MutableStateFlow<Meal?>(null)
    val selectedMeal: StateFlow<Meal?> = _selectedMeal.asStateFlow()

    private val _favourites = MutableStateFlow<List<FavouriteMeal>>(emptyList())
    val favourites: StateFlow<List<FavouriteMeal>> = _favourites.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        loadMeals()
        loadCategories()
        loadFavourites()
    }

    fun loadMeals() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = repository.getMeals()
                Log.d("MealViewModel", "Meals loaded: ${result.size}")
                _meals.value = result
            } catch (e: Exception) {
                Log.e("MealViewModel", "Error loading meals: ${e.message}", e)
                _error.value = "Failed to load meals: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadCategories() {
        viewModelScope.launch {
            try {
                val result = repository.getCategories()
                Log.d("MealViewModel", "Categories loaded: ${result.size}")
                _categories.value = result
            } catch (e: Exception) {
                Log.e("MealViewModel", "Error loading categories: ${e.message}", e)
                _error.value = "Failed to load categories: ${e.message}"
            }
        }
    }

    fun loadMealById(id: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _selectedMeal.value = repository.getMealById(id)
            } catch (e: Exception) {
                Log.e("MealViewModel", "Error loading meal $id: ${e.message}", e)
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadFavourites() {
        viewModelScope.launch {
            repository.getFavourites().collect {
                _favourites.value = it
            }
        }
    }

    fun toggleFavourite(meal: Meal) {
        viewModelScope.launch {
            val isFav = _favourites.value.any { it.id == meal.id }
            if (isFav) {
                repository.removeFavourite(meal)
            } else {
                repository.addFavourite(meal)
            }
        }
    }

    fun isFavourite(mealId: String): Boolean {
        return _favourites.value.any { it.id == mealId }
    }

    fun getRandomMeal(): Meal? = _meals.value.randomOrNull()

    fun getMealsByCategory(category: String): List<Meal> =
        _meals.value.filter { it.category == category }
}