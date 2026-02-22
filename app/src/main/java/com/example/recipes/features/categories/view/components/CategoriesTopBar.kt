package com.example.recipes.features.categories.view.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.twotone.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.recipes.R
import com.example.recipes.features.categories.model.Category
import com.example.recipes.ui.compose.common.ResultType
import com.example.recipes.ui.compose.components.screens.EmptyTypeScreen
import com.example.recipes.ui.theme.Theme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesTopBar(
    searchVisible: Boolean = false,
    isSearchActive: Boolean,
    searchQuery: String,
    categories: List<Category> = emptyList(),
    onSearchClick: () -> Unit = {},
    onQueryChange: (String) -> Unit = {},
    onSearch: (String) -> Unit = {},
    onExpandedChange: (Boolean) -> Unit = {},
    onCloseSearch: () -> Unit = {},
    onClearQuery: () -> Unit = {},
    onCategoryClick: (Category) -> Unit = {}
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    AnimatedContent(
        targetState = isSearchActive,
        transitionSpec = {
            if (targetState) {
                (slideInHorizontally { it } + fadeIn()) togetherWith
                        (slideOutHorizontally { -it } + fadeOut())
            } else {
                (slideInHorizontally { -it } + fadeIn()) togetherWith
                        (slideOutHorizontally { it } + fadeOut())
            }
        },
        label = "CategoriesTopBarAnimation"
    ) { active ->
        if (active) {
            SearchBar(
                inputField = {
                    SearchBarDefaults.InputField(
                        query = searchQuery,
                        onQueryChange = onQueryChange,
                        onSearch = {
                            keyboardController?.hide()
                            onSearch(it)
                        },
                        expanded = true,
                        onExpandedChange = onExpandedChange,
                        placeholder = { Text(stringResource(R.string.search_categories_placeholder)) },
                        leadingIcon = {
                            IconButton(onClick = onCloseSearch) {
                                Icon(
                                    Icons.AutoMirrored.TwoTone.ArrowBack,
                                    contentDescription = stringResource(R.string.close_search)
                                )
                            }
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = onClearQuery) {
                                    Icon(
                                        Icons.Default.Close,
                                        contentDescription = stringResource(R.string.clear_search)
                                    )
                                }
                            }
                        }
                    )
                },
                expanded = true,
                onExpandedChange = onExpandedChange,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (categories.isEmpty()) {
                    EmptyTypeScreen(
                        modifier = Modifier.fillMaxSize(),
                        resultType = ResultType.WithTitleAndMessage(
                            title = stringResource(R.string.nothing_here_title),
                            message = stringResource(R.string.search_nothing_here_message)
                        )
                    )
                } else {
                    CategoryLazyColumn(
                        modifier = Modifier.fillMaxWidth(),
                        isSearchActive = isSearchActive,
                        categories = categories,
                        onCategoryClick = onCategoryClick
                    )
                }

            }
        } else {
            CenterAlignedTopAppBar(
                title = { Text(text = stringResource(R.string.categories_title)) },
                actions = {
                    AnimatedVisibility(searchVisible) {
                        IconButton(onClick = onSearchClick) {
                            Icon(
                                imageVector = Icons.Outlined.Search,
                                contentDescription = stringResource(R.string.search)
                            )
                        }
                    }
                }
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun CategoriesTopBarPreview() {
    Theme {
        CategoriesTopBar(
            isSearchActive = false,
            searchQuery = ""
        )
    }
}

@PreviewLightDark
@Composable
private fun CategoriesTopBarSearchActivePreview() {
    Theme {
        CategoriesTopBar(
            isSearchActive = true,
            searchQuery = "Beef",
            categories = List(2) { index ->
                Category(
                    id = "$index",
                    name = "Category $index",
                    thumbnail = "https://www.themealdb.com/images/category/beef.png",
                    description = "This is a description for category $index. It contains some text to show how it looks in the UI."
                )
            }
        )
    }
}
