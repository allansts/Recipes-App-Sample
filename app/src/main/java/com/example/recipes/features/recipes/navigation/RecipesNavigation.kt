package com.example.recipes.features.recipes.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import com.example.recipes.features.recipes.view.RecipesMainScreen
import kotlinx.serialization.Serializable

@Serializable
data class RecipesRoute(val categoryName: String)

fun NavController.navigateToRecipes(route: RecipesRoute, navOptions: NavOptions? = null) {
    this.navigate(route, navOptions)
}

fun NavGraphBuilder.recipesScreen(onBack: () -> Unit, onDetailsClick: (recipeId: String) -> Unit) {
    composable<RecipesRoute> {
        RecipesMainScreen(onBack = onBack, onDetailsClick = onDetailsClick)
    }
}
