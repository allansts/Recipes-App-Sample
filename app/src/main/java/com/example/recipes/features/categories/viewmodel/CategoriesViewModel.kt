package com.example.recipes.features.categories.viewmodel

import android.util.Log
import androidx.annotation.VisibleForTesting
import androidx.lifecycle.viewModelScope
import com.example.recipes.R
import com.example.recipes.api.exception.NoConnectivityException
import com.example.recipes.features.categories.contract.CategoriesContract.Effect
import com.example.recipes.features.categories.contract.CategoriesContract.Effect.NavigateToRecipes
import com.example.recipes.features.categories.contract.CategoriesContract.Event
import com.example.recipes.features.categories.contract.CategoriesContract.UIState
import com.example.recipes.features.categories.service.CategoriesService
import com.example.recipes.ui.compose.common.CommonViewModel
import com.example.recipes.ui.compose.common.ResultType
import com.example.recipes.ui.compose.common.UiResult
import com.example.recipes.utils.StringResHelper
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CategoriesViewModel(
    private val categoriesService: CategoriesService,
    private val stringResHelper: StringResHelper
) : CommonViewModel<UIState, Event, Effect>(initialState = UIState()) {

    override val uiResult = _uiResult.onStart {
        loadInitialData()
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Lazily,
        initialValue = UiResult.Loading(ResultType.WithTitleAndMessage())
    )

    override fun onEvent(event: Event) {
        Log.i("Categories", "$event")
        when (event) {
            is Event.OnCategoryClick ->
                viewModelScope.emitEffect(NavigateToRecipes(event.categoryName))

            is Event.OnSearchClick -> setLoadedResult { copy(isSearchActive = true) }
            is Event.OnQueryChange -> onQueryChange(event.query)
            is Event.OnSearch -> onQueryChange(_uiState.value.searchQuery)
            is Event.OnExpandedChange -> setLoadedResult { copy(isSearchActive = event.isExpanded) }
            is Event.OnCloseSearch -> setLoadedResult {
                copy(isSearchActive = false, searchQuery = "", filteredCategories = categories)
            }

            is Event.OnClearQuery -> onQueryChange("")
        }
    }

    @VisibleForTesting
    fun loadInitialData() {
        viewModelScope.launch {
            setLoadingResult(ResultType.WithTitleAndMessage())
            val result = categoriesService.getCategories().getOrElse {
                Log.e("Categories", "Failed to load categories", it)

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
                            message = stringResHelper.getString(R.string.failed_to_load_categories),
                            actionBtnText = stringResHelper.getString(R.string.retry),
                            actionBtnOnClick = ::loadInitialData
                        )
                    )
                }
                return@launch
            }

            if (result.isEmpty()) {
                setEmptyResult(
                    ResultType.WithTitleAndMessageAndAction(
                        title = stringResHelper.getString(R.string.nothing_here_title),
                        message = stringResHelper.getString(R.string.nothing_here_message),
                        actionBtnText = stringResHelper.getString(R.string.retry),
                        actionBtnOnClick = ::loadInitialData
                    )
                )
                return@launch
            }

            setLoadedResult {
                copy(
                    categories = result,
                    featuredCategory = result.shuffled().firstOrNull(),
                    quickCategories = result.shuffled().take(6),
                    filteredCategories = result,
                    searchVisible = result.isNotEmpty()
                )
            }
        }
    }

    @VisibleForTesting
    fun onQueryChange(query: String) {
        setLoadedResult {
            val filtered = if (query.isEmpty()) {
                categories
            } else {
                categories.filter {
                    it.name.startsWith(query, ignoreCase = true) ||
                    it.name.contains(query, ignoreCase = true)
                }
            }
            copy(searchQuery = query, filteredCategories = filtered)
        }
    }
}
