package com.example.recipes.ui.compose.components.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.example.recipes.ui.compose.common.ResultType
import com.example.recipes.ui.compose.components.LoadingScreen
import com.example.recipes.ui.theme.Theme

@Composable
fun LoadingTypeScreen(modifier: Modifier = Modifier, resultType: ResultType) {
    when (resultType) {
        is ResultType.WithTitleAndMessage ->
            LoadingScreen(
                modifier = modifier,
                title = resultType.title,
                message = resultType.message
            )
        else -> Unit
    }
}

@Preview
@Composable
private fun LoadingTypeScreenPreview(
    @PreviewParameter(LoadingTypeScreenPreviewProvider::class) resultType: ResultType
) {
    Theme {
        LoadingTypeScreen(modifier = Modifier.fillMaxSize(), resultType = resultType)
    }
}

private class LoadingTypeScreenPreviewProvider : PreviewParameterProvider<ResultType> {
    override val values: Sequence<ResultType> = sequenceOf(
        ResultType.WithTitleAndMessage(
            title = "Please wait...",
            message = "Wait a moment while we are requesting data"
        )
    )
}
