package com.example.recipes.features.categories.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.recipes.features.categories.view.CategoriesMainScreen
import kotlinx.serialization.Serializable

@Serializable
data object CategoriesRoute

fun NavGraphBuilder.categoriesScreen(onCategoryClick: (categoryId: String) -> Unit) {
    composable<CategoriesRoute> {
        CategoriesMainScreen(onCategoryClick = onCategoryClick)
    }
}
