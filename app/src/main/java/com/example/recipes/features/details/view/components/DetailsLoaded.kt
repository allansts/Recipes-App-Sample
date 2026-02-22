package com.example.recipes.features.details.view.components

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.recipes.features.details.contract.DetailsContract.Event
import com.example.recipes.features.details.contract.DetailsContract.UIState
import com.example.recipes.features.details.model.Ingredient
import com.example.recipes.features.details.model.MealDetail
import com.example.recipes.ui.theme.Theme

@Composable
fun DetailsLoaded(
    modifier: Modifier = Modifier,
    uiState: UIState,
    scrollState: ScrollState,
    onEvent: (Event) -> Unit
) {
    val meal = uiState.mealDetail
    Column(modifier = modifier.fillMaxSize().verticalScroll(scrollState)) {
        AsyncImage(
            model = meal.thumbnail,
            contentDescription = meal.name,
            modifier = Modifier.fillMaxWidth().height(300.dp),
            contentScale = ContentScale.Crop
        )
        DetailsMealContent(
            modifier = Modifier.padding(8.dp),
            meal = meal,
            onSourceClick = { onEvent(Event.OnSourceClick(it)) }
        )
    }
}

@PreviewLightDark
@Composable
private fun DetailsLoadedPreview() {
    Theme {
        Surface {
            DetailsLoaded(
                uiState = UIState(
                    mealDetail = MealDetail(
                        id = "52772",
                        name = "Teriyaki Chicken Casserole",
                        category = "Chicken",
                        area = "Japanese",
                        instructions = "Preheat oven to 350°F (175°C).\n\nIn a small saucepan, combine the soy sauce, water, brown sugar, ginger and garlic. Bring to a boil; cook and stir until sugar is dissolved. Combine cornstarch and remaining water until smooth; gradually add to sauce. Bring to a boil; cook and stir for 2 minutes or until thickened. Remove from the heat.",
                        thumbnail = "https://www.themealdb.com/images/media/meals/wvpsxx1468256321.jpg",
                        youtube = "https://www.youtube.com/watch?v=4aZr5hZXP_s",
                        ingredients = listOf(
                            Ingredient("soy sauce", "3/4 cup"),
                            Ingredient("water", "1/2 cup"),
                            Ingredient("brown sugar", "1/4 cup"),
                            Ingredient("ground ginger", "1/2 teaspoon"),
                            Ingredient("minced garlic", "1/2 teaspoon")
                        )
                    )
                ),
                onEvent = {},
                scrollState = rememberScrollState()
            )
        }
    }
}
