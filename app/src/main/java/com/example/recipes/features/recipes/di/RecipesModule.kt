package com.example.recipes.features.recipes.di

import com.example.recipes.features.recipes.service.RecipesService
import com.example.recipes.features.recipes.viewmodel.RecipesViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val RecipesModule = module {
    single { RecipesService(apiService = get()) }

    viewModel {
        RecipesViewModel(
            recipesService = get(),
            stringResHelper = get(),
            savedStateHandleHelper = get()
        )
    }
}
