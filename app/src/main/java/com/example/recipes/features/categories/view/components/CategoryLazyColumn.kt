package com.example.recipes.features.categories.view.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.example.recipes.R
import com.example.recipes.features.categories.model.Category
import com.example.recipes.ui.theme.Theme

@Composable
fun CategoryLazyColumn(
    modifier: Modifier = Modifier,
    isSearchActive: Boolean = false,
    featuredCategory: Category? = null,
    quickCategories: List<Category> = emptyList(),
    categories: List<Category> = emptyList(),
    onCategoryClick: (Category) -> Unit
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (!isSearchActive) {
            if (featuredCategory != null) {
                item {
                    CategoryHeroItem(
                        modifier = Modifier.fillMaxWidth().height(200.dp),
                        title = featuredCategory.name,
                        imageUrl = featuredCategory.thumbnail,
                        onClick = { onCategoryClick(featuredCategory) }
                    )
                }
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(
                            text = stringResource(R.string.home_quick_categories),
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleMedium
                        )
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(quickCategories) { category ->
                                QuickCategoryItem(
                                    category = category,
                                    onClick = { onCategoryClick(category) }
                                )
                            }
                        }
                    }
                }
            }

            item {
                Text(
                    text = stringResource(R.string.home_browse_all),
                    modifier = Modifier.fillMaxWidth(),
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }

        items(items = categories, key = { it.id }) { category ->
            CategoryCard(
                category = category,
                onClick = { onCategoryClick(it) }
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun CategoryLazyColumnPreview() {
    val categories = List(10) { index ->
        Category(
            id = "$index",
            name = "Category $index",
            thumbnail = "https://www.themealdb.com/images/category/beef.png",
            description = "This is a description for category $index. It contains some text to show how it looks in the UI."
        )
    }

    Theme {
        Surface {
            CategoryLazyColumn(
                featuredCategory = categories.random(),
                quickCategories = categories.take(6),
                categories = categories,
                onCategoryClick = {}
            )
        }
    }
}
