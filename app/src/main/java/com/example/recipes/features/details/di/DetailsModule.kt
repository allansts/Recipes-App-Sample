package com.example.recipes.features.details.di

import com.example.recipes.features.details.service.DetailsService
import com.example.recipes.features.details.viewmodel.DetailsViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val DetailsModule = module {
    single { DetailsService(apiService = get()) }

    viewModel {
        DetailsViewModel(
            detailsService = get(),
            stringResHelper = get(),
            savedStateHandleHelper = get()
        )
    }
}
