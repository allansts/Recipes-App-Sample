package com.example.recipes.features.recipes.contract

import com.example.recipes.features.recipes.model.Recipe

class RecipesContract {

    data class UIState(
        val categoryName: String = "",
        val recipes: List<Recipe> = emptyList(),
        val filteredRecipes: List<Recipe> = emptyList(),
        val searchVisible: Boolean = false,
        val isSearchActive: Boolean = false,
        val searchQuery: String = ""
    )

    sealed class Event {
        data object OnBackPressed: Event()
        data class OnRecipeClick(val recipeId: String): Event()
        data object OnSearchClick : Event()
        data class OnQueryChange(val query: String) : Event()
        data object OnSearch : Event()
        data class OnExpandedChange(val isExpanded: Boolean) : Event()
        data object OnCloseSearch : Event()
        data object OnClearQuery : Event()
    }

    sealed class Effect {
        data object NavigateBack: Effect()
        data class NavigateToDetails(val recipeId: String): Effect()
    }
}
