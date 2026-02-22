package com.example.recipes.ui.compose.components.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.example.recipes.ui.compose.common.ResultType
import com.example.recipes.ui.compose.components.ErrorScreen
import com.example.recipes.ui.theme.Theme

@Composable
fun ErrorTypeScreen(modifier: Modifier = Modifier, resultType: ResultType) {
    when (resultType) {
        is ResultType.WithTitleAndMessage ->
            ErrorScreen(modifier = modifier, title = resultType.title, message = resultType.message)

        is ResultType.WithTitleAndMessageAndAction ->
            ErrorScreen(
                modifier = modifier,
                title = resultType.title,
                message = resultType.message,
                actionText = resultType.actionBtnText,
                onRetry = resultType.actionBtnOnClick
            )
    }
}

@Preview
@Composable
private fun ErrorTypeScreenPreview(
    @PreviewParameter(ErrorTypeScreenPreviewProvider::class) resultType: ResultType
) {
    Theme {
        ErrorTypeScreen(modifier = Modifier.fillMaxSize(), resultType = resultType)
    }
}

private class ErrorTypeScreenPreviewProvider : PreviewParameterProvider<ResultType> {
    override val values: Sequence<ResultType> = sequenceOf(
        ResultType.WithTitleAndMessage(
            title = "Internet issue",
            message = "Your internet connection seems off. Make sure Wi-Fi or mobile data is turned on."
        ),
        ResultType.WithTitleAndMessageAndAction(
            title = "Internet issue",
            message = "Your internet connection seems off. Make sure Wi-Fi or mobile data is turned on.",
            actionBtnText = "Retry",
            actionBtnOnClick = {}
        )
    )
}
