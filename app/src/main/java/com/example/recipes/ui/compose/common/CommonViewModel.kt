package com.example.recipes.ui.compose.common

import androidx.annotation.VisibleForTesting
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.recipes.ui.compose.common.ResultType
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class CommonViewModel<State, Event, Effect>(
    initialState: State,
    initialResult: UiResult<State> = UiResult.Loaded(initialState)
) : ViewModel() {

    protected val _uiState: MutableStateFlow<State> = MutableStateFlow(initialState)
    open val uiState: StateFlow<State> get() = _uiState.asStateFlow()

    protected val _uiResult: MutableStateFlow<UiResult<State>> = MutableStateFlow(initialResult)
    open val uiResult: StateFlow<UiResult<State>> get() = _uiResult.asStateFlow()

    private val _effect by lazy { Channel<Effect>() }
    val effect: Flow<Effect> get() = _effect.receiveAsFlow()

    abstract fun onEvent(event: Event)

    @VisibleForTesting(otherwise = VisibleForTesting.PROTECTED)
    fun setLoadedResult(block: State.() -> State) {
        _uiState.update(block)
        _uiResult.update { UiResult.Loaded(_uiState.value) }
    }

    @VisibleForTesting(otherwise = VisibleForTesting.PROTECTED)
    fun setLoadingResult(loadingType: ResultType) {
        _uiResult.update { UiResult.Loading(loadingType) }
    }

    @VisibleForTesting(otherwise = VisibleForTesting.PROTECTED)
    fun setErrorResult(errorType: ResultType) {
        _uiResult.update { UiResult.Error(errorType) }
    }

    @VisibleForTesting(otherwise = VisibleForTesting.PROTECTED)
    fun setEmptyResult(emptyType: ResultType) {
        _uiResult.update { UiResult.Empty(emptyType) }
    }

    @VisibleForTesting(otherwise = VisibleForTesting.PROTECTED)
    fun CoroutineScope.emitEffect(effect: Effect) {
        this.launch { _effect.send(effect) }
    }
}

@Stable
@Composable
fun <State, Event, Effect> CommonViewModel<State, Event, Effect>.unpack() =
    Triple(uiResult.collectAsStateWithLifecycle().value, ::onEvent, effect)
