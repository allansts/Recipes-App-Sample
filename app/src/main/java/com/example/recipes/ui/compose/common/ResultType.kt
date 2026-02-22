package com.example.recipes.ui.compose.common

import androidx.annotation.RawRes
import com.example.recipes.R

sealed interface ResultType {
    data class WithTitleAndMessage(
        val title: String = "Loading...",
        val message: String = "Wait a moment while we are requesting data"
    ) : ResultType

    data class WithTitleAndMessageAndAction(
        @param:RawRes val lottieFile: Int = R.raw.error_anim,
        val title: String,
        val message: String,
        val actionBtnText: String,
        val actionBtnOnClick: () -> Unit
    ) : ResultType
}