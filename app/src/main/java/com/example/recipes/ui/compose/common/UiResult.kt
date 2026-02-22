package com.example.recipes.ui.compose.common

import androidx.compose.runtime.Composable

sealed class UiResult<out T> {
    data class Empty(val emptyType: ResultType) : UiResult<Nothing>()
    data class Error(val errorType: ResultType) : UiResult<Nothing>()
    data class Loading(val loadingType: ResultType) : UiResult<Nothing>()
    data class Loaded<T>(val uiState: T) : UiResult<T>()
}

@Composable
fun <T> UiResult<T>.Compose(
    onLoaded: @Composable (T) -> Unit,
    onLoading: (@Composable (ResultType) -> Unit)? = null,
    onEmpty: (@Composable (ResultType) -> Unit)? = null,
    onError: (@Composable (ResultType) -> Unit)? = null
) {
    when (this) {
        is UiResult.Empty -> onEmpty?.invoke(this.emptyType)
        is UiResult.Error -> onError?.invoke(this.errorType)
        is UiResult.Loading -> onLoading?.invoke(this.loadingType)
        is UiResult.Loaded -> onLoaded(this.uiState)
    }
}
