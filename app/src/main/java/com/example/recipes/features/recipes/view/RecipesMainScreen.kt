package com.example.recipes.features.recipes.view

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.example.recipes.features.recipes.contract.RecipesContract.Effect
import com.example.recipes.features.recipes.viewmodel.RecipesViewModel
import com.example.recipes.ui.compose.common.unpack
import com.example.recipes.ui.theme.Theme
import kotlinx.coroutines.flow.collectLatest
import org.koin.androidx.compose.koinViewModel

@Composable
fun RecipesMainScreen(
    viewModel: RecipesViewModel = koinViewModel(),
    onBack: () -> Unit,
    onDetailsClick: (recipeId: String) -> Unit
) {
    val (uiResult, onEvent, effect) = viewModel.unpack()

    LaunchedEffect(Unit) {
        effect.collectLatest { effect ->
            when (effect) {
                is Effect.NavigateBack -> onBack()
                is Effect.NavigateToDetails -> onDetailsClick(effect.recipeId)
            }
        }
    }

    Theme {
        RecipesScreen(uiResult = uiResult, onEvent = onEvent)
    }
}