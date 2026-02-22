package com.example.recipes.features.recipes.view.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.recipes.features.recipes.contract.RecipesContract.Event
import com.example.recipes.features.recipes.contract.RecipesContract.UIState
import com.example.recipes.features.recipes.model.Recipe
import com.example.recipes.ui.theme.Theme

@Composable
fun RecipesLoaded(
    modifier: Modifier = Modifier,
    uiState: UIState,
    onEvent: (Event) -> Unit
) {
    Column(modifier = modifier) {
        RecipesGrid(
            recipes = uiState.filteredRecipes,
            modifier = Modifier.fillMaxSize(),
            onRecipeClick = { onEvent(Event.OnRecipeClick(it)) }
        )
    }
}

@PreviewLightDark
@Composable
private fun RecipesLoadedPreview() {
    Theme {
        RecipesLoaded(
            uiState = UIState(
                filteredRecipes = List(10) { index ->
                    Recipe(
                        id = "$index",
                        name = "Recipe $index",
                        thumbnail = "https://www.themealdb.com/images/media/meals/wvpsxx1468256321.jpg"
                    )
                }
            ),
            onEvent = {}
        )
    }
}
