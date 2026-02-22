package com.example.recipes.api.model.response

import com.example.recipes.api.model.dto.CategoryDTO
import com.google.gson.annotations.SerializedName

data class CategoryResponse(
    @SerializedName("categories")
    val categories: List<CategoryDTO>
)
