package com.example.recipes.api.model.dto

import com.google.gson.annotations.SerializedName

data class CategoryDTO(
    @SerializedName("idCategory")
    val id: String,
    @SerializedName("strCategory")
    val name: String,
    @SerializedName("strCategoryThumb")
    val thumbnail: String,
    @SerializedName("strCategoryDescription")
    val description: String
)
