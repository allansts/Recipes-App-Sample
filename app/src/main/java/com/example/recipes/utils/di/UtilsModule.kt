package com.example.recipes.utils.di

import com.example.recipes.ui.compose.navigation.SavedStateHandleHelper
import com.example.recipes.utils.StringResHelper
import org.koin.dsl.module

val UtilsModule = module {
    factory { SavedStateHandleHelper(savedStateHandle = get()) }
    factory { StringResHelper(context = get()) }
}
