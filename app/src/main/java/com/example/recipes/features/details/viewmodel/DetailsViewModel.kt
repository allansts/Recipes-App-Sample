package com.example.recipes.features.details.viewmodel

import android.util.Log
import androidx.annotation.VisibleForTesting
import androidx.lifecycle.viewModelScope
import com.example.recipes.R
import com.example.recipes.api.exception.NoConnectivityException
import com.example.recipes.features.details.contract.DetailsContract.Effect
import com.example.recipes.features.details.contract.DetailsContract.Event
import com.example.recipes.features.details.contract.DetailsContract.UIState
import com.example.recipes.features.details.navigation.DetailsRoute
import com.example.recipes.features.details.service.DetailsService
import com.example.recipes.ui.compose.common.CommonViewModel
import com.example.recipes.ui.compose.common.ResultType
import com.example.recipes.ui.compose.common.UiResult
import com.example.recipes.ui.compose.navigation.SavedStateHandleHelper
import com.example.recipes.utils.StringResHelper
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DetailsViewModel(
    private val detailsService: DetailsService,
    private val stringResHelper: StringResHelper,
    savedStateHandleHelper: SavedStateHandleHelper
) : CommonViewModel<UIState, Event, Effect>(initialState = UIState()) {

    @VisibleForTesting
    val route: DetailsRoute = savedStateHandleHelper.toRoute()

    override val uiResult = _uiResult.onStart {
        loadInitialData()
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Lazily,
        initialValue = UiResult.Loading(ResultType.WithTitleAndMessage())
    )

    override fun onEvent(event: Event) {
        Log.i("Details", "$event")
        when (event) {
            is Event.OnBackPressed -> viewModelScope.emitEffect(Effect.NavigateBack)
            is Event.OnHomePressed -> viewModelScope.emitEffect(Effect.NavigateHome)
            is Event.OnSourceClick -> viewModelScope.emitEffect(Effect.NavigateToBrowser(event.url))
            is Event.OnWatchVideoClick -> viewModelScope.emitEffect(Effect.NavigateToBrowser(event.url))
        }
    }

    @VisibleForTesting
    fun loadInitialData() {
        viewModelScope.launch {
            setLoadingResult(ResultType.WithTitleAndMessage())
            val mealDetail = detailsService.getMealDetails(route.recipeId).getOrElse {
                Log.e("Details", it.localizedMessage ?: "An unexpected error occurred.", it)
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
                            message = it.localizedMessage
                                ?: stringResHelper.getString(R.string.unexpected_error),
                            actionBtnText = stringResHelper.getString(R.string.retry),
                            actionBtnOnClick = ::loadInitialData
                        )
                    )
                }
                return@launch
            }

            setLoadedResult { copy(mealDetail = mealDetail) }
        }
    }
}
