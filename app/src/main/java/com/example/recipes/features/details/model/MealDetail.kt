package com.example.recipes.features.details.model

import androidx.core.net.toUri

data class MealDetail(
    val id: String = "",
    val name: String = "",
    val category: String = "",
    val area: String = "",
    val instructions: String = "",
    val thumbnail: String = "",
    val youtube: String = "",
    val source: String = "",
    val ingredients: List<Ingredient> = emptyList()
) {
    val sourceName: String = runCatching {
        val host = source.toUri().host ?: ""
        host.removePrefix("www.").substringBefore(".")
    }.getOrDefault("")
}
