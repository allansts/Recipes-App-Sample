package com.example.recipes.features.details.view.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.example.recipes.R
import com.example.recipes.features.details.model.Ingredient
import com.example.recipes.features.details.model.MealDetail
import com.example.recipes.ui.theme.Theme

@Composable
fun DetailsMealContent(
    modifier: Modifier = Modifier,
    meal: MealDetail,
    onSourceClick: (String) -> Unit = {}
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = meal.name,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = stringResource(R.string.category_area_format, meal.category, meal.area),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.secondary
        )
        AnimatedVisibility(visible = meal.source.isNotBlank()) {
            Row(
                modifier = Modifier.clickable { onSourceClick(meal.source) },
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.source_label),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = meal.sourceName,
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.bodyMedium,
                    textDecoration = TextDecoration.Underline
                )
            }
        }
        DetailsIngredients(
            modifier = Modifier.fillMaxWidth(),
            instructions = meal.instructions,
            ingredients = meal.ingredients
        )
    }
}

@PreviewLightDark
@Composable
private fun DetailsMealContentPreview() {
    Theme {
        Surface {
            DetailsMealContent(
                modifier = Modifier.padding(8.dp),
                meal = MealDetail(
                    id = "52772",
                    name = "Teriyaki Chicken Casserole",
                    category = "Chicken",
                    area = "Japanese",
                    instructions = "Preheat oven to 350°F (175°C).\n\nIn a small saucepan, combine the soy sauce, water, brown sugar, ginger and garlic. Bring to a boil; cook and stir until sugar is dissolved. Combine cornstarch and remaining water until smooth; gradually add to sauce. Bring to a boil; cook and stir for 2 minutes or until thickened. Remove from the heat.",
                    thumbnail = "https://www.themealdb.com/images/media/meals/wvpsxx1468256321.jpg",
                    youtube = "https://www.youtube.com/watch?v=4aZr5hZXP_s",
                    source = "https://www.tasteofhome.com/recipes/teriyaki-chicken-casserole/",
                    ingredients = listOf(
                        Ingredient("soy sauce", "3/4 cup"),
                        Ingredient("water", "1/2 cup"),
                        Ingredient("brown sugar", "1/4 cup"),
                        Ingredient("ground ginger", "1/2 teaspoon"),
                        Ingredient("minced garlic", "1/2 teaspoon"),
                        Ingredient("cornstarch", "2 tablespoons"),
                        Ingredient("chicken breasts", "2 lbs"),
                        Ingredient("stir-fry vegetables", "1 package"),
                        Ingredient("brown rice", "cooked")
                    )
                )
            )
        }
    }
}
