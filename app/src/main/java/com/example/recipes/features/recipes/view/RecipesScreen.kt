package com.example.recipes.features.recipes.view

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.example.recipes.features.recipes.contract.RecipesContract.Event
import com.example.recipes.features.recipes.contract.RecipesContract.UIState
import com.example.recipes.features.recipes.model.Recipe
import com.example.recipes.features.recipes.view.components.RecipesLoaded
import com.example.recipes.features.recipes.view.components.RecipesTopBar
import com.example.recipes.ui.compose.common.Compose
import com.example.recipes.ui.compose.common.ResultType
import com.example.recipes.ui.compose.common.UiResult
import com.example.recipes.ui.compose.components.screens.EmptyTypeScreen
import com.example.recipes.ui.compose.components.screens.ErrorTypeScreen
import com.example.recipes.ui.compose.components.screens.LoadingTypeScreen
import com.example.recipes.ui.theme.Theme

@Composable
fun RecipesScreen(uiResult: UiResult<UIState>, onEvent: (Event) -> Unit) {
    val uiState = (uiResult as? UiResult.Loaded<UIState>)?.uiState

    Scaffold(
        topBar = {
            RecipesTopBar(
                categoryName = uiState?.categoryName,
                resultCount = uiState?.recipes?.count() ?: 0,
                searchVisible = uiState?.searchVisible ?: false,
                isSearchActive = uiState?.isSearchActive ?: false,
                searchQuery = uiState?.searchQuery ?: "",
                recipes = uiState?.filteredRecipes ?: emptyList(),
                onBack = { onEvent(Event.OnBackPressed) },
                onSearchClick = { onEvent(Event.OnSearchClick) },
                onQueryChange = { onEvent(Event.OnQueryChange(it)) },
                onSearch = { onEvent(Event.OnSearch) },
                onExpandedChange = { onEvent(Event.OnExpandedChange(it)) },
                onCloseSearch = { onEvent(Event.OnCloseSearch) },
                onClearQuery = { onEvent(Event.OnClearQuery) },
                onRecipeClick = { onEvent(Event.OnRecipeClick(it)) }
            )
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
                onLoaded = {
                    RecipesLoaded(
                        modifier = Modifier.fillMaxSize().padding(paddingValues),
                        uiState = it,
                        onEvent = onEvent
                    )
                }
            )
        }
    )
}

@PreviewLightDark
@Composable
private fun RecipesScreenPreview(
    @PreviewParameter(RecipesPreviewParameterProvider::class) uiResult: UiResult<UIState>
) {
    Theme {
        RecipesScreen(uiResult = uiResult, onEvent = {})
    }
}

class RecipesPreviewParameterProvider : PreviewParameterProvider<UiResult<UIState>> {
    override val values = sequenceOf(
        UiResult.Loaded(
            UIState(
                recipes = listOf(
                    Recipe(
                        id = "52772",
                        name = "Teriyaki Chicken Casserole",
                        thumbnail = "https://www.themealdb.com/images/media/meals/wvpsxx1468256321.jpg"
                    ),
                    Recipe(
                        id = "52850",
                        name = "Chicken Enchilada Casserole",
                        thumbnail = "https://www.themealdb.com/images/media/meals/qtuuys1511387068.jpg"
                    )
                )
            )
        ),
        UiResult.Loading(ResultType.WithTitleAndMessage()),
        UiResult.Empty(
            ResultType.WithTitleAndMessage(
                title = "No Recipes",
                message = "The list is currently empty."
            )
        ),
        UiResult.Error(
            ResultType.WithTitleAndMessage(
                title = "Connection Error",
                message = "Unable to fetch recipes. Please try again."
            )
        )
    )
}
