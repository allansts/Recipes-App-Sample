package com.example.recipes.ui.compose.components

import androidx.annotation.RawRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.example.recipes.R
import com.example.recipes.ui.theme.Theme

@Composable
fun EmptyScreen(
    modifier: Modifier = Modifier,
    title: String? = null,
    message: String,
    annotatedStringMessage: AnnotatedString? = null,
    @RawRes lottieFile: Int = R.raw.empty_anim,
    lottieSize: Dp? = 150.dp
) {
    val lottieComposition by rememberLottieComposition(
        LottieCompositionSpec.RawRes(lottieFile)
    )
    val progress by animateLottieCompositionAsState(
        composition = lottieComposition,
        iterations = LottieConstants.IterateForever
    )
    Surface(modifier = modifier, color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier.padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LottieAnimation(
                composition = lottieComposition,
                progress = { progress },
                modifier = (lottieSize?.let { Modifier.size(lottieSize) } ?: Modifier)
            )
            title?.run {
                Text(text = title, style = MaterialTheme.typography.titleLarge)
            }
            annotatedStringMessage?.run {
                Text(
                    text = this,
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.titleSmall
                )
            } ?: Text(
                text = message,
                modifier = Modifier.padding(horizontal = 16.dp),
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleSmall
            )
        }
    }
}

@Preview
@Composable
private fun EmptyScreenPreview() {
    Theme {
        EmptyScreen(
            modifier = Modifier.fillMaxSize(),
            title = "No results found",
            message = "There not items found to action"
        )
    }
}
