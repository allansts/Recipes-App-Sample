package com.example.recipes.features.categories.view

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.example.recipes.features.categories.contract.CategoriesContract.Effect
import com.example.recipes.features.categories.viewmodel.CategoriesViewModel
import com.example.recipes.ui.compose.common.unpack
import com.example.recipes.ui.theme.Theme
import kotlinx.coroutines.flow.collectLatest
import org.koin.androidx.compose.koinViewModel

@Composable
fun CategoriesMainScreen(
    viewModel: CategoriesViewModel = koinViewModel(),
    onCategoryClick: (categoryId: String) -> Unit
) {
    val (uiResult, onEvent, effect) = viewModel.unpack()

    LaunchedEffect(Unit) {
        effect.collectLatest { effect ->
            when (effect) {
                is Effect.NavigateToRecipes -> onCategoryClick(effect.categoryName)
            }
        }
    }

    Theme {
        CategoriesScreen(uiResult = uiResult, onEvent = onEvent)
    }
}