package com.example.recipes.ui.compose.components.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.example.recipes.ui.compose.common.ResultType
import com.example.recipes.ui.compose.components.EmptyScreen
import com.example.recipes.ui.theme.Theme

@Composable
fun EmptyTypeScreen(modifier: Modifier = Modifier, resultType: ResultType) {
    when (resultType) {
        is ResultType.WithTitleAndMessage ->
            EmptyScreen(modifier = modifier, title = resultType.title, message = resultType.message)
        else -> Unit
    }
}

@Preview
@Composable
private fun EmptyTypeScreenPreview(
    @PreviewParameter(EmptyTypeScreenPreviewProvider::class) resultType: ResultType
) {
    Theme {
        EmptyTypeScreen(modifier = Modifier.fillMaxSize(), resultType = resultType)
    }
}

private class EmptyTypeScreenPreviewProvider : PreviewParameterProvider<ResultType> {
    override val values: Sequence<ResultType> = sequenceOf(
        ResultType.WithTitleAndMessage(
            title = "No results found",
            message = "No recipes details was found, please try again later"
        )
    )
}
