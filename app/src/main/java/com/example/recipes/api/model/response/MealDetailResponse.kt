package com.example.recipes.api.model.response

import com.example.recipes.api.model.dto.MealDetailDTO
import com.google.gson.annotations.SerializedName

data class MealDetailResponse(
    @SerializedName("meals")
    val meals: List<MealDetailDTO>?
)
