package com.example.recipes.api.model.response

import com.example.recipes.api.model.dto.MealDTO
import com.google.gson.annotations.SerializedName

data class MealListResponse(
    @SerializedName("meals")
    val meals: List<MealDTO>
)
