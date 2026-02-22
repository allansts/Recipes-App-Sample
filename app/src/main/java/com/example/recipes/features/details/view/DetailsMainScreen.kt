package com.example.recipes.features.details.view

import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.core.net.toUri
import com.example.recipes.features.details.contract.DetailsContract.Effect
import com.example.recipes.features.details.viewmodel.DetailsViewModel
import com.example.recipes.ui.compose.common.unpack
import com.example.recipes.ui.theme.Theme
import kotlinx.coroutines.flow.collectLatest
import org.koin.androidx.compose.koinViewModel

@Composable
fun DetailsMainScreen(
    viewModel: DetailsViewModel = koinViewModel(),
    onBack: () -> Unit,
    onHomeClick: () -> Unit
) {
    val (uiResult, onEvent, effect) = viewModel.unpack()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        effect.collectLatest { effect ->
            when (effect) {
                is Effect.NavigateBack -> onBack()
                is Effect.NavigateHome -> onHomeClick()
                is Effect.NavigateToBrowser -> {
                    val intent = Intent(Intent.ACTION_VIEW, effect.url.toUri())
                    context.startActivity(intent)
                }
            }
        }
    }

    Theme {
        DetailsScreen(uiResult = uiResult, onEvent = onEvent)
    }
}
