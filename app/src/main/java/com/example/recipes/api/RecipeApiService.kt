package com.example.recipes.api

import com.example.recipes.api.model.response.CategoryResponse
import com.example.recipes.api.model.response.MealDetailResponse
import com.example.recipes.api.model.response.MealListResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface RecipeApiService {
    @GET("categories.php")
    suspend fun getCategories(): CategoryResponse

    @GET("filter.php")
    suspend fun getMealsByCategory(@Query("c") categoryName: String): MealListResponse

    @GET("lookup.php")
    suspend fun getMealDetails(@Query("i") mealId: String): MealDetailResponse
}
