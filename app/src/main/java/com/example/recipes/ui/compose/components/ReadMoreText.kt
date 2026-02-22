package com.example.recipes.ui.compose.components

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.example.recipes.R
import com.example.recipes.ui.theme.Theme

@Composable
fun ReadMoreText(
    text: String,
    modifier: Modifier = Modifier,
    collapsedMaxLines: Int = 2,
    style: TextStyle = LocalTextStyle.current
) {
    var isExpanded by remember { mutableStateOf(false) }
    var hasOverflow by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .then(if (hasOverflow || isExpanded) Modifier.clickable { isExpanded = !isExpanded } else Modifier)
            .animateContentSize()
    ) {
        Text(
            text = text,
            maxLines = if (isExpanded) Int.MAX_VALUE else collapsedMaxLines,
            overflow = TextOverflow.Ellipsis,
            onTextLayout = { textLayoutResult ->
                if (!isExpanded) {
                    hasOverflow = textLayoutResult.hasVisualOverflow
                }
            },
            style = style
        )
        if (hasOverflow || isExpanded) {
            Text(
                text = stringResource(if (isExpanded) R.string.read_less else R.string.read_more),
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                style = style
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun ReadMoreTextPreview() {
    Theme {
        Surface {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Short text (no overflow):", style = MaterialTheme.typography.titleMedium)
                ReadMoreText(
                    text = "This is a short description.",
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(text = "Long text (with overflow):", style = MaterialTheme.typography.titleMedium)
                ReadMoreText(
                    text = "This is a much longer description that will definitely overflow the default two-line limit. It provides more context and details about the item, allowing users to expand it if they are interested in reading the full content. By clicking 'Read More', the entire text will be revealed smoothly.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
