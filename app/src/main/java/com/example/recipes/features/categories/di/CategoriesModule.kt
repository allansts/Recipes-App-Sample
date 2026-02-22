package com.example.recipes.features.categories.di

import com.example.recipes.features.categories.service.CategoriesService
import com.example.recipes.features.categories.viewmodel.CategoriesViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val CategoriesModule = module {
    single { CategoriesService(apiService = get()) }

    viewModel {
        CategoriesViewModel(categoriesService = get(), stringResHelper = get())
    }
}
