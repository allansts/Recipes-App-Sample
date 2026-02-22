package com.example.recipes.features.recipes.view.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.example.recipes.features.recipes.model.Recipe
import com.example.recipes.ui.theme.Theme

@Composable
fun RecipesGrid(
    recipes: List<Recipe>,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    onRecipeClick: (String) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier,
        contentPadding = contentPadding,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(recipes, key = { it.id }) { recipe ->
            RecipeItem(recipe = recipe, onClick = { onRecipeClick(recipe.id) })
        }
    }
}

@PreviewLightDark
@Composable
private fun RecipesGridPreview() {
    Theme {
        RecipesGrid(
            recipes = List(10) { index ->
                Recipe(
                    id = "$index",
                    name = "Recipe $index",
                    thumbnail = "https://www.themealdb.com/images/media/meals/wvpsxx1468256321.jpg"
                )
            },
            onRecipeClick = {}
        )
    }
}
