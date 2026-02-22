package com.example.recipes.features.categories.view

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.example.recipes.features.categories.contract.CategoriesContract.Event
import com.example.recipes.features.categories.contract.CategoriesContract.UIState
import com.example.recipes.features.categories.model.Category
import com.example.recipes.features.categories.view.components.CategoriesLoaded
import com.example.recipes.features.categories.view.components.CategoriesTopBar
import com.example.recipes.ui.compose.common.Compose
import com.example.recipes.ui.compose.common.ResultType
import com.example.recipes.ui.compose.common.UiResult
import com.example.recipes.ui.compose.components.screens.EmptyTypeScreen
import com.example.recipes.ui.compose.components.screens.ErrorTypeScreen
import com.example.recipes.ui.compose.components.screens.LoadingTypeScreen
import com.example.recipes.ui.theme.Theme

@Composable
fun CategoriesScreen(uiResult: UiResult<UIState>, onEvent: (Event) -> Unit) {
    val uiState = (uiResult as? UiResult.Loaded)?.uiState

    Scaffold(
        topBar = {
            CategoriesTopBar(
                searchVisible = uiState?.searchVisible ?: false,
                isSearchActive = uiState?.isSearchActive ?: false,
                searchQuery = uiState?.searchQuery ?: "",
                categories = uiState?.filteredCategories ?: emptyList(),
                onSearchClick = { onEvent(Event.OnSearchClick) },
                onQueryChange = { onEvent(Event.OnQueryChange(it)) },
                onSearch = { onEvent(Event.OnSearch) },
                onExpandedChange = { onEvent(Event.OnExpandedChange(it)) },
                onCloseSearch = { onEvent(Event.OnCloseSearch) },
                onClearQuery = { onEvent(Event.OnClearQuery) },
                onCategoryClick = { onEvent(Event.OnCategoryClick(it.name)) }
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
                onLoaded = { uiState ->
                    CategoriesLoaded(
                        modifier = Modifier.fillMaxSize().padding(paddingValues),
                        uiState = uiState,
                        onEvent = onEvent
                    )
                }
            )
        }
    )
}

@PreviewLightDark
@Composable
private fun CategoriesScreenPreview(
    @PreviewParameter(CategoriesPreviewParameterProvider::class) uiResult: UiResult<UIState>
) {
    Theme {
        CategoriesScreen(uiResult = uiResult, onEvent = {})
    }
}

class CategoriesPreviewParameterProvider : PreviewParameterProvider<UiResult<UIState>> {
    override val values = sequenceOf(
        UiResult.Loaded(
            UIState(
                categories = listOf(
                    Category(
                        id = "1",
                        name = "Beef",
                        thumbnail = "https://www.themealdb.com/images/category/beef.png",
                        description = "Beef is the culinary name for meat from cattle."
                    ),
                    Category(
                        id = "2",
                        name = "Chicken",
                        thumbnail = "https://www.themealdb.com/images/category/chicken.png",
                        description = "Chicken is the most common type of poultry in the world."
                    )
                )
            )
        ),
        UiResult.Loading(ResultType.WithTitleAndMessage()),
        UiResult.Empty(
            ResultType.WithTitleAndMessage(
                title = "No Categories",
                message = "The list is currently empty."
            )
        ),
        UiResult.Error(
            ResultType.WithTitleAndMessage(
                title = "Connection Error",
                message = "Unable to fetch categories. Please try again."
            )
        )
    )
}
