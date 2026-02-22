package com.example.recipes.features.categories.service

import com.example.recipes.api.RecipeApiService
import com.example.recipes.features.categories.model.Category
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class CategoriesService(
    private val apiService: RecipeApiService,
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO
) {
    suspend fun getCategories() = runCatching {
        withContext(dispatcher) {
            apiService.getCategories().categories.map { dto ->
                Category(
                    id = dto.id,
                    name = dto.name.trim(),
                    thumbnail = dto.thumbnail,
                    description = dto.description.trim()
                )
            }.sortedBy { it.name }
        }
    }
}
