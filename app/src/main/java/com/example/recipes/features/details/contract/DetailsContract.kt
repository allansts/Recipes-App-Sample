package com.example.recipes.features.details.contract

import com.example.recipes.features.details.model.MealDetail

class DetailsContract {

    data class UIState(
        val mealDetail: MealDetail = MealDetail()
    )

    sealed class Event {
        data object OnBackPressed : Event()
        data object OnHomePressed : Event()
        data class OnSourceClick(val url: String) : Event()
        data class OnWatchVideoClick(val url: String) : Event()
    }

    sealed class Effect {
        data object NavigateBack : Effect()
        data object NavigateHome : Effect()
        data class NavigateToBrowser(val url: String) : Effect()
    }
}
