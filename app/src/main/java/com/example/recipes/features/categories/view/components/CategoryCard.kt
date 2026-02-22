package com.example.recipes.features.categories.view.components

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.recipes.R
import com.example.recipes.features.categories.model.Category
import com.example.recipes.ui.compose.components.ReadMoreText
import com.example.recipes.ui.theme.Theme

@Composable
fun CategoryCard(
    category: Category,
    modifier: Modifier = Modifier,
    onClick: (Category) -> Unit = {}
) {
    Card(
        onClick = { onClick(category) },
        modifier = modifier.fillMaxWidth()
    ) {
        Column {
            Box(modifier = Modifier.aspectRatio(1.6f)) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(category.thumbnail)
                        .crossfade(true)
                        .build(),
                    contentDescription = category.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Surface(
                    modifier = Modifier
                        .padding(16.dp)
                        .align(Alignment.TopStart),
                    color = Color.Black.copy(alpha = 0.4f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = category.name,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.2f)),
                                startY = 300f
                            )
                        )
                )
            }
            Row(
                modifier = Modifier.padding(20.dp).fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    ReadMoreText(
                        text = category.description,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = if (isSystemInDarkTheme()) Color.LightGray else Color.Gray,
                            lineHeight = 18.sp
                        ),
                        collapsedMaxLines = 2
                    )
                }
                IconButton(
                    onClick = { onClick(category) },
                    colors = IconButtonDefaults.iconButtonColors()
                        .copy(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        )
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = stringResource(R.string.explore)
                    )
                }
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun CategoryCardPreview() {
    Theme {
        Box(modifier = Modifier.padding(16.dp)) {
            CategoryCard(
                category = Category(
                    id = "1",
                    name = "Seafood",
                    thumbnail = "https://www.themealdb.com/images/category/seafood.png",
                    description = "Fresh from the ocean! Discover a wide variety of delicious seafood recipes ranging from grilled salmon to creamy pasta. This is a longer description to test the ReadMoreText component integration and ensure it works as expected when the user wants to see more content."
                )
            )
        }
    }
}
