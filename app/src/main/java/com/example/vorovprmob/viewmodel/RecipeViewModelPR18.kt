package com.example.vorovprmob.viewmodel

import android.app.Application
import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.vorovprmob.data.TokenDataStore
import com.example.vorovprmob.data.afterpr18.Recipe
import com.example.vorovprmob.data.afterpr18.RecipesResponse
import com.example.vorovprmob.service.RetrofitClient
import kotlinx.coroutines.launch

class RecipeViewModelPR18(application: Application) : AndroidViewModel(application) {

    private val tokenStore = TokenDataStore(application)

    val recipesList = mutableStateListOf<Recipe>()
    val selectedRecipe = mutableStateOf<Recipe?>(null)
    val isLoading = mutableStateOf(false)

    fun fetchRecipes() {
        viewModelScope.launch {
            try {
                val token = tokenStore.getToken() ?: return@launch
                val response: RecipesResponse = RetrofitClient.recipesAPI.getRecipes("Bearer $token")

                recipesList.clear()
                recipesList.addAll(response.items)
                Log.d("RecipesViewModel", "Загружено рецептов: ${response.totalItems}")
            } catch (e: Exception) {
                Log.e("RecipesDebug", "ОШИБКА загрузки списка: ${e.message}", e)
            }
        }
    }

    fun fetchRecipeById(id: String) {
        viewModelScope.launch {
            isLoading.value = true
            try {
                val token = tokenStore.getToken() ?: return@launch
                val recipe = RetrofitClient.recipesAPI.getRecipeById("Bearer $token", id)
                selectedRecipe.value = recipe
            } catch (e: Exception) {
                Log.e("RecipesDebug", "ОШИБКА загрузки рецепта: ${e.message}", e)
            } finally {
                isLoading.value = false
            }
        }
    }

    fun saveRecipe(updatedRecipe: Recipe, onSuccess: () -> Unit) {
        viewModelScope.launch {
            isLoading.value = true
            try {
                val token = tokenStore.getToken() ?: return@launch
                val saved = RetrofitClient.recipesAPI.updateRecipe(
                    "Bearer $token",
                    updatedRecipe.id,
                    updatedRecipe
                )

                val index = recipesList.indexOfFirst { it.id == saved.id }
                if (index != -1) {
                    recipesList[index] = saved
                }
                onSuccess()
            } catch (e: Exception) {
                Log.e("RecipesDebug", "ОШИБКА сохранения: ${e.message}", e)
            } finally {
                isLoading.value = false
            }
        }
    }

    fun clearSelection() {
        selectedRecipe.value = null
    }
}