package com.example.recipes.features.details.view.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.recipes.ui.theme.Theme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsTopBar(onBack: () -> Unit = {}, onHomeClick: () -> Unit = {}) {
    CenterAlignedTopAppBar(
        title = { Text(text = "Details") },
        navigationIcon = {
            IconButton(onClick = onBack) {
                Icon(imageVector = Icons.AutoMirrored.Outlined.ArrowBack, contentDescription = "Back")
            }
        },
        actions = {
            IconButton(onClick = onHomeClick) {
                Icon(imageVector = Icons.Outlined.Home, contentDescription = "Home")
            }
        }
    )
}

@PreviewLightDark
@Composable
private fun DetailsTopBarPreview() {
    Theme {
        DetailsTopBar()
    }
}
