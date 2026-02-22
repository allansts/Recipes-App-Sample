package com.example.recipes.features.recipes.service

import com.example.recipes.api.RecipeApiService
import com.example.recipes.features.recipes.model.Recipe
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class RecipesService(
    private val apiService: RecipeApiService,
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO
) {
    suspend fun getRecipesByCategory(categoryName: String) = runCatching {
        withContext(dispatcher) {
            apiService.getMealsByCategory(categoryName).meals.map { dto ->
                Recipe(
                    id = dto.id,
                    name = dto.name,
                    thumbnail = dto.thumbnail
                )
            }.sortedBy { it.name }
        }
    }
}
