package com.example.recipes.core

import android.app.Application
import com.example.recipes.api.di.NetworkModule
import com.example.recipes.features.categories.di.CategoriesModule
import com.example.recipes.features.details.di.DetailsModule
import com.example.recipes.features.recipes.di.RecipesModule
import com.example.recipes.utils.di.UtilsModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class RecipeApp: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@RecipeApp)
            modules(
                NetworkModule,
                CategoriesModule,
                RecipesModule,
                DetailsModule,
                UtilsModule
            )
        }
    }
}
