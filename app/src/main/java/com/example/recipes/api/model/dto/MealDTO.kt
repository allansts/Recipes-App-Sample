package com.example.recipes.api.model.dto

import com.google.gson.annotations.SerializedName

data class MealDTO(
    @SerializedName("idMeal")
    val id: String,
    @SerializedName("strMeal")
    val name: String,
    @SerializedName("strMealThumb")
    val thumbnail: String
)
