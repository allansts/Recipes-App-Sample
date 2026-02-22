package com.example.recipes.features.details.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import com.example.recipes.features.details.view.DetailsMainScreen
import kotlinx.serialization.Serializable

@Serializable
data class DetailsRoute(val recipeId: String)

fun NavController.navigateToDetails(route: DetailsRoute, navOptions: NavOptions? = null) {
    this.navigate(route, navOptions)
}

fun NavGraphBuilder.detailsScreen(onBack: () -> Unit, onHomeClick: () -> Unit) {
    composable<DetailsRoute> {
        DetailsMainScreen(onBack = onBack, onHomeClick = onHomeClick)
    }
}
