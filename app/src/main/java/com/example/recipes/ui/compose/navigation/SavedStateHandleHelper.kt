package com.example.recipes.ui.compose.navigation

import androidx.lifecycle.SavedStateHandle
import androidx.navigation.toRoute

class SavedStateHandleHelper(val savedStateHandle: SavedStateHandle) {
    inline fun <reified T : Any> toRoute() = savedStateHandle.toRoute<T>()
}
