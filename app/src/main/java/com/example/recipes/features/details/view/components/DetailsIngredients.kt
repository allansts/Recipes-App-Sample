package com.example.recipes.features.details.view.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.example.recipes.features.details.model.Ingredient
import com.example.recipes.ui.theme.Theme

@Composable
fun DetailsIngredients(
    modifier: Modifier = Modifier,
    options: List<String> = listOf("Ingredients", "Instructions"),
    instructions: String,
    ingredients: List<Ingredient>
) {
    var selectedIndex by remember { mutableIntStateOf(0) }
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
            options.forEachIndexed { index, label ->
                SegmentedButton(
                    shape = SegmentedButtonDefaults.itemShape(index = index, count = options.size),
                    onClick = { selectedIndex = index },
                    selected = index == selectedIndex,
                ) {
                    Text(label)
                }
            }
        }
        AnimatedVisibility(visible = selectedIndex == 0) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxWidth()
                    .heightIn(min = 50.dp, max = 500.dp)
                    .padding(horizontal = 18.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.spacedBy(8.dp),
                userScrollEnabled = false
            ) {
                items(items = ingredients) { ingredient ->
                    DetailsIngredient(modifier = Modifier.weight(1f), ingredient = ingredient)
                }
            }
        }
        AnimatedVisibility(visible = selectedIndex == 1) {
            Text(
                text = instructions,
                modifier = Modifier.padding(horizontal = 18.dp),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun DetailsIngredientsPreview() {
    Theme {
        Surface {
            DetailsIngredients(
                modifier = Modifier.padding(vertical = 8.dp),
                instructions = "Preheat oven to 350°F (175°C).\n\nIn a small saucepan, combine the soy sauce, water, brown sugar, ginger and garlic. Bring to a boil; cook and stir until sugar is dissolved. Combine cornstarch and remaining water until smooth; gradually add to sauce. Bring to a boil; cook and stir for 2 minutes or until thickened. Remove from the heat.",
                ingredients = listOf(
                    Ingredient("Soy Sauce", "1/2 cup"),
                    Ingredient("Honey", "2 tbsp"),
                    Ingredient("Garlic", "2 cloves")
                )
            )
        }
    }
}
