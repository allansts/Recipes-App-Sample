package com.example.recipes.features.categories.view.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.example.recipes.R
import com.example.recipes.features.categories.contract.CategoriesContract.Event
import com.example.recipes.features.categories.contract.CategoriesContract.UIState
import com.example.recipes.features.categories.model.Category
import com.example.recipes.ui.theme.Theme

@Composable
fun CategoriesLoaded(
    modifier: Modifier = Modifier,
    uiState: UIState,
    onEvent: (Event) -> Unit
) {
    Column(modifier = modifier) {
        Text(
            text = stringResource(R.string.home_welcome_header),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.headlineMedium
        )
        CategoryLazyColumn(
            modifier = Modifier.fillMaxWidth(),
            featuredCategory = uiState.featuredCategory,
            quickCategories = uiState.quickCategories,
            categories = uiState.categories,
            onCategoryClick = {
                onEvent(Event.OnCategoryClick(it.name))
            }
        )
    }
}

@PreviewLightDark
@Composable
private fun CategoriesLoadedPreview() {
    Theme {
        Surface {
            CategoriesLoaded(
                uiState = UIState(
                    categories = List(10) { index ->
                        Category(
                            id = "$index",
                            name = "Category $index",
                            thumbnail = "https://www.themealdb.com/images/category/beef.png",
                            description = "This is a description for category $index. It contains some text to show how it looks in the UI."
                        )
                    }
                ),
                onEvent = {}
            )
        }
    }
}
