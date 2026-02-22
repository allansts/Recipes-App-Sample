package com.example.recipes.features.recipes.view.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.twotone.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.recipes.R
import com.example.recipes.features.recipes.model.Recipe
import com.example.recipes.ui.compose.common.ResultType
import com.example.recipes.ui.compose.components.screens.EmptyTypeScreen
import com.example.recipes.ui.theme.Theme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipesTopBar(
    categoryName: String? = null,
    resultCount: Int = 0,
    searchVisible: Boolean = false,
    isSearchActive: Boolean,
    searchQuery: String,
    recipes: List<Recipe> = emptyList(),
    onBack: () -> Unit = {},
    onSearchClick: () -> Unit = {},
    onQueryChange: (String) -> Unit = {},
    onSearch: (String) -> Unit = {},
    onExpandedChange: (Boolean) -> Unit = {},
    onCloseSearch: () -> Unit = {},
    onClearQuery: () -> Unit = {},
    onRecipeClick: (String) -> Unit = {}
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
        label = "RecipesTopBarAnimation"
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
                        placeholder = { Text(stringResource(R.string.search_meals_placeholder)) },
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
                if (recipes.isEmpty()) {
                    EmptyTypeScreen(
                        modifier = Modifier.fillMaxSize(),
                        resultType = ResultType.WithTitleAndMessage(
                            title = stringResource(R.string.nothing_here_title),
                            message = stringResource(R.string.search_nothing_here_message)
                        )
                    )
                } else {
                    RecipesGrid(recipes = recipes, onRecipeClick = onRecipeClick)
                }
            }
        } else {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = if (categoryName.isNullOrEmpty()) {
                                stringResource(R.string.meals_title)
                            } else {
                                stringResource(R.string.recipes_context_title, categoryName)
                            },
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.headlineSmall
                        )
                        if (resultCount > 0) {
                            Text(
                                text = stringResource(R.string.showing_recipes_count, resultCount),
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                },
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
private fun RecipesTopBarPreview() {
    Theme {
        RecipesTopBar(
            isSearchActive = false,
            searchQuery = "",
            categoryName = "Beef",
            resultCount = 24
        )
    }
}

@PreviewLightDark
@Composable
private fun RecipesTopBarSearchActivePreview() {
    Theme {
        RecipesTopBar(
            isSearchActive = true,
            searchQuery = "Pizza",
            recipes = List(3) { index ->
                Recipe(
                    id = "$index",
                    name = "Recipe $index",
                    thumbnail = "https://www.themealdb.com/images/media/meals/wvpsxx1468256321.jpg"
                )
            }
        )
    }
}
