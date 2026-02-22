package com.example.recipes.features.recipes.viewmodel

import android.util.Log
import androidx.annotation.VisibleForTesting
import androidx.lifecycle.viewModelScope
import com.example.recipes.R
import com.example.recipes.api.exception.NoConnectivityException
import com.example.recipes.features.recipes.contract.RecipesContract.Effect
import com.example.recipes.features.recipes.contract.RecipesContract.Event
import com.example.recipes.features.recipes.contract.RecipesContract.UIState
import com.example.recipes.features.recipes.navigation.RecipesRoute
import com.example.recipes.features.recipes.service.RecipesService
import com.example.recipes.ui.compose.common.CommonViewModel
import com.example.recipes.ui.compose.common.ResultType
import com.example.recipes.ui.compose.common.UiResult
import com.example.recipes.ui.compose.navigation.SavedStateHandleHelper
import com.example.recipes.utils.StringResHelper
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RecipesViewModel(
    private val recipesService: RecipesService,
    private val stringResHelper: StringResHelper,
    savedStateHandleHelper: SavedStateHandleHelper
) : CommonViewModel<UIState, Event, Effect>(initialState = UIState()) {

    @VisibleForTesting
    val route: RecipesRoute = savedStateHandleHelper.toRoute()

    override val uiResult = _uiResult.onStart {
        loadInitialData()
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Lazily,
        initialValue = UiResult.Loading(ResultType.WithTitleAndMessage())
    )

    override fun onEvent(event: Event) {
        Log.i("Recipes", "$event")
        when (event) {
            is Event.OnBackPressed -> viewModelScope.emitEffect(Effect.NavigateBack)
            is Event.OnRecipeClick -> viewModelScope.emitEffect(Effect.NavigateToDetails(event.recipeId))

            is Event.OnSearchClick -> setLoadedResult { copy(isSearchActive = true) }
            is Event.OnQueryChange -> onQueryChange(event.query)
            is Event.OnSearch -> onQueryChange(_uiState.value.searchQuery)
            is Event.OnExpandedChange -> setLoadedResult { copy(isSearchActive = event.isExpanded) }
            is Event.OnCloseSearch -> setLoadedResult {
                copy(isSearchActive = false, searchQuery = "", filteredRecipes = recipes)
            }

            is Event.OnClearQuery -> onQueryChange("")
        }
    }

    @VisibleForTesting
    fun loadInitialData() {
        viewModelScope.launch {
            setLoadingResult(ResultType.WithTitleAndMessage())
            val recipes = recipesService.getRecipesByCategory(route.categoryName)
                .getOrElse {
                    Log.e("Recipes", "Error fetching recipes", it)

                    when (it) {
                        is NoConnectivityException -> setErrorResult(
                            ResultType.WithTitleAndMessageAndAction(
                                title = stringResHelper.getString(R.string.no_connection),
                                message = stringResHelper.getString(R.string.no_internet_connection),
                                actionBtnText = stringResHelper.getString(R.string.retry),
                                actionBtnOnClick = ::loadInitialData
                            )
                        )

                        else -> setErrorResult(
                            ResultType.WithTitleAndMessageAndAction(
                                title = stringResHelper.getString(R.string.something_went_wrong),
                                message = stringResHelper.getString(R.string.error_fetching_recipes),
                                actionBtnText = stringResHelper.getString(R.string.retry),
                                actionBtnOnClick = ::loadInitialData
                            )
                        )
                    }
                    return@launch
                }

            if (recipes.isEmpty()) {
                setEmptyResult(
                    ResultType.WithTitleAndMessageAndAction(
                        title = stringResHelper.getString(R.string.nothing_here_title),
                        message = stringResHelper.getString(R.string.nothing_here_message),
                        actionBtnText = stringResHelper.getString(R.string.back),
                        actionBtnOnClick = { onEvent(Event.OnBackPressed) }
                    )
                )
                return@launch
            }
            setLoadedResult {
                copy(
                    categoryName = route.categoryName,
                    recipes = recipes,
                    filteredRecipes = recipes,
                    searchVisible = recipes.isNotEmpty()
                )
            }
        }
    }

    @VisibleForTesting
    fun onQueryChange(query: String) {
        setLoadedResult {
            val filtered = if (query.isEmpty()) {
                recipes
            } else {
                recipes.filter {
                    it.name.startsWith(query, ignoreCase = true) ||
                            it.name.contains(query, ignoreCase = true)
                }
            }
            copy(searchQuery = query, filteredRecipes = filtered)
        }
    }
}
