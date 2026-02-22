package com.example.recipes.features.details.service

import androidx.annotation.VisibleForTesting
import com.example.recipes.api.RecipeApiService
import com.example.recipes.api.model.dto.MealDetailDTO
import com.example.recipes.features.details.model.Ingredient
import com.example.recipes.features.details.model.MealDetail
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class DetailsService(
    private val apiService: RecipeApiService,
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO
) {
    suspend fun getMealDetails(mealId: String) = runCatching {
        withContext(dispatcher) {
            val response = apiService.getMealDetails(mealId)
            require(response.meals.isNullOrEmpty().not()) { "Meal not found" }
            val dto = response.meals.first()
            MealDetail(
                id = dto.id,
                name = dto.name,
                category = dto.category,
                area = dto.area,
                instructions = dto.instructions,
                thumbnail = dto.thumbnail,
                youtube = dto.youtube ?: "",
                source = dto.source ?: "",
                ingredients = extractIngredients(dto)
            )
        }
    }

    @VisibleForTesting
    fun extractIngredients(dto: MealDetailDTO) = buildList {
        val ingredientNames = listOf(
            dto.ingredient1, dto.ingredient2, dto.ingredient3, dto.ingredient4, dto.ingredient5,
            dto.ingredient6, dto.ingredient7, dto.ingredient8, dto.ingredient9, dto.ingredient10,
            dto.ingredient11, dto.ingredient12, dto.ingredient13, dto.ingredient14, dto.ingredient15,
            dto.ingredient16, dto.ingredient17, dto.ingredient18, dto.ingredient19, dto.ingredient20
        )
        val measures = listOf(
            dto.measure1, dto.measure2, dto.measure3, dto.measure4, dto.measure5,
            dto.measure6, dto.measure7, dto.measure8, dto.measure9, dto.measure10,
            dto.measure11, dto.measure12, dto.measure13, dto.measure14, dto.measure15,
            dto.measure16, dto.measure17, dto.measure18, dto.measure19, dto.measure20
        )
        for (i in ingredientNames.indices) {
            val name = ingredientNames[i]
            val measure = measures[i]
            if (!name.isNullOrBlank()) {
                add(Ingredient(name, measure ?: ""))
            }
        }
    }
}
