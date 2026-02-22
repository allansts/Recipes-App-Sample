package com.example.recipes.features.categories.contract

import com.example.recipes.features.categories.model.Category

class CategoriesContract {

    data class UIState(
        val categories: List<Category> = emptyList(),
        val featuredCategory: Category? = null,
        val quickCategories: List<Category> = emptyList(),
        val filteredCategories: List<Category> = emptyList(),
        val searchVisible: Boolean = false,
        val isSearchActive: Boolean = false,
        val searchQuery: String = ""
    )

    sealed class Event {
        data class OnCategoryClick(val categoryName: String): Event()
        data object OnSearchClick : Event()
        data class OnQueryChange(val query: String) : Event()
        data object OnSearch : Event()
        data class OnExpandedChange(val isExpanded: Boolean) : Event()
        data object OnCloseSearch : Event()
        data object OnClearQuery : Event()
    }

    sealed class Effect {
        data class NavigateToRecipes(val categoryName: String): Effect()
    }
}
