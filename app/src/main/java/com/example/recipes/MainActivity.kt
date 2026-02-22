package com.example.recipes

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.recipes.features.categories.navigation.CategoriesRoute
import com.example.recipes.features.categories.navigation.categoriesScreen
import com.example.recipes.features.details.navigation.DetailsRoute
import com.example.recipes.features.details.navigation.detailsScreen
import com.example.recipes.features.details.navigation.navigateToDetails
import com.example.recipes.features.recipes.navigation.RecipesRoute
import com.example.recipes.features.recipes.navigation.navigateToRecipes
import com.example.recipes.features.recipes.navigation.recipesScreen
import com.example.recipes.ui.compose.common.CommonComponentActivity

class MainActivity : CommonComponentActivity() {

    private lateinit var navController: NavHostController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            navController = rememberNavController()
            NavHost(navController = navController, startDestination = CategoriesRoute) {
                categoriesScreen(
                    onCategoryClick = {
                        navController.navigateToRecipes(RecipesRoute(it))
                    }
                )
                recipesScreen(
                    onBack = { navController.popBackStack() },
                    onDetailsClick = {
                        navController.navigateToDetails(DetailsRoute(it))
                    }
                )
                detailsScreen(
                    onBack = { navController.popBackStack() },
                    onHomeClick = {
                        navController.popBackStack(route = CategoriesRoute, inclusive = false)
                    }
                )
            }
        }
    }
}
