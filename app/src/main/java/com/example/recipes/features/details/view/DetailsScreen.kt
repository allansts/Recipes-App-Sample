package com.example.recipes.features.details.view

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.example.recipes.features.details.contract.DetailsContract.Event
import com.example.recipes.features.details.contract.DetailsContract.UIState
import com.example.recipes.features.details.model.Ingredient
import com.example.recipes.features.details.model.MealDetail
import com.example.recipes.features.details.view.components.DetailsLoaded
import com.example.recipes.features.details.view.components.DetailsTopBar
import com.example.recipes.ui.compose.common.Compose
import com.example.recipes.ui.compose.common.ResultType
import com.example.recipes.ui.compose.common.UiResult
import com.example.recipes.ui.compose.components.screens.EmptyTypeScreen
import com.example.recipes.ui.compose.components.screens.ErrorTypeScreen
import com.example.recipes.ui.compose.components.screens.LoadingTypeScreen
import com.example.recipes.ui.theme.Theme

@Composable
fun DetailsScreen(uiResult: UiResult<UIState>, onEvent: (Event) -> Unit) {
    val uiState = (uiResult as? UiResult.Loaded<UIState>)?.uiState
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            DetailsTopBar(
                onBack = { onEvent(Event.OnBackPressed) },
                onHomeClick = { onEvent(Event.OnHomePressed) }
            )
        },
        floatingActionButton = {
            uiState?.mealDetail?.let { meal ->
                AnimatedVisibility(
                    visible = !scrollState.isScrollInProgress && meal.youtube.isNotBlank(),
                    enter = fadeIn() + slideInVertically { it },
                    exit = fadeOut() + slideOutVertically { it }
                ) {
                    ExtendedFloatingActionButton(
                        onClick = { onEvent(Event.OnWatchVideoClick(meal.youtube)) },
                        icon = { Icon(Icons.Default.PlayArrow, contentDescription = null) },
                        text = { Text(text = "Watch Video") }
                    )
                }
            }
        },
        content = { paddingValues ->
            uiResult.Compose(
                onLoading = {
                    LoadingTypeScreen(
                        modifier = Modifier.fillMaxSize().padding(paddingValues),
                        resultType = it
                    )
                },
                onEmpty = {
                    EmptyTypeScreen(
                        modifier = Modifier.fillMaxSize().padding(paddingValues),
                        resultType = it
                    )
                },
                onError = {
                    ErrorTypeScreen(
                        modifier = Modifier.fillMaxSize().padding(paddingValues),
                        resultType = it
                    )
                },
                onLoaded = { uiState ->
                    DetailsLoaded(
                        modifier = Modifier.fillMaxSize().padding(paddingValues),
                        uiState = uiState,
                        scrollState = scrollState,
                        onEvent = onEvent
                    )
                }
            )
        }
    )
}

@PreviewLightDark
@Composable
fun DetailsScreenPreview(
    @PreviewParameter(DetailsPreviewParameterProvider::class) uiResult: UiResult<UIState>
) {
    Theme {
        DetailsScreen(uiResult = uiResult, onEvent = {})
    }
}

class DetailsPreviewParameterProvider : PreviewParameterProvider<UiResult<UIState>> {
    override val values = sequenceOf(
        UiResult.Loaded(
            UIState(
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
                        Ingredient("minced garlic", "1/2 teaspoon"),
                        Ingredient("cornstarch", "2 tablespoons"),
                        Ingredient("chicken breasts", "2 lbs"),
                        Ingredient("stir-fry vegetables", "1 package"),
                        Ingredient("brown rice", "cooked")
                    )
                )
            )
        ),
        UiResult.Loading(ResultType.WithTitleAndMessage()),
        UiResult.Empty(
            ResultType.WithTitleAndMessage(
                title = "No Details",
                message = "The details for this meal are currently empty."
            )
        ),
        UiResult.Error(
            ResultType.WithTitleAndMessage(
                title = "Connection Error",
                message = "Unable to fetch meal details. Please try again."
            )
        )
    )
}
