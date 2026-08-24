package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.articles
import com.example.myapplication.model.Article
import com.example.myapplication.ui.components.ArticleItem
import com.example.myapplication.ui.components.TabsRow
import com.example.myapplication.ui.components.TopBar

@Composable
fun FeedScreen(
    modifier: Modifier = Modifier
) {

    var selectedTab by rememberSaveable {
        mutableStateOf("Para ti")
    }

    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }

    var shortReadsOnly by rememberSaveable {
        mutableStateOf(false)
    }

    var applauseCount by rememberSaveable {
        mutableStateOf(0)
    }


    val visibleArticles = articles.filter { article ->

        val matchesTab = when (selectedTab) {
            "Siguiendo" -> article.isAuthorFollowed
            "Destacados" -> article.isFeatured
            else -> true
        }

        val matchesSearch =
            article.title.contains(
                searchQuery,
                ignoreCase = true
            ) ||
                    article.author.contains(
                        searchQuery,
                        ignoreCase = true
                    )

        val matchesDuration =
            !shortReadsOnly || article.minutes <= 5


        matchesTab && matchesSearch && matchesDuration
    }


    FeedContent(
        visibleArticles = visibleArticles,
        searchQuery = searchQuery,
        onSearchQueryChange = {
            searchQuery = it
        },
        shortReadsOnly = shortReadsOnly,
        onShortReadsOnlyChange = {
            shortReadsOnly = it
        },
        selectedTab = selectedTab,
        onTabSelected = {
            selectedTab = it
        },
        applauseCount = applauseCount,
        onApplaud = {
            applauseCount++
        },
        modifier = modifier
    )
}


@Composable
fun FeedContent(
    visibleArticles: List<Article>,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    shortReadsOnly: Boolean,
    onShortReadsOnlyChange: (Boolean) -> Unit,
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    applauseCount: Int,
    onApplaud: () -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier.fillMaxSize()
    ) {

        TopBar(
            modifier = Modifier.padding(
                horizontal = 16.dp,
                vertical = 12.dp
            )
        )


        Button(
            onClick = onApplaud,
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Text(
                text = "👏 $applauseCount"
            )
        }


        TabsRow(
            selectedTab = selectedTab,
            onTabSelected = onTabSelected
        )


        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            label = {
                Text("Buscar por título o autor")
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )


        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Solo lecturas ≤ 5 min"
            )

            Switch(
                checked = shortReadsOnly,
                onCheckedChange = onShortReadsOnlyChange
            )
        }


        Text(
            text = if (visibleArticles.size == 1) {
                "1 resultado"
            } else {
                "${visibleArticles.size} resultados"
            },
            modifier = Modifier.padding(
                horizontal = 16.dp,
                vertical = 8.dp
            )
        )


        HorizontalDivider()


        if (visibleArticles.isEmpty()) {

            Text(
                text = "No hay resultados",
                modifier = Modifier.padding(16.dp)
            )

        } else {

            visibleArticles.forEach { article ->

                ArticleItem(
                    article = article
                )

                HorizontalDivider(
                    modifier = Modifier.padding(
                        horizontal = 16.dp
                    )
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun FeedContentPreview() {

    FeedContent(
        visibleArticles = articles,
        searchQuery = "",
        onSearchQueryChange = {},
        shortReadsOnly = false,
        onShortReadsOnlyChange = {},
        selectedTab = "Para ti",
        onTabSelected = {},
        applauseCount = 3,
        onApplaud = {}
    )
}

@Preview(showBackground = true)
@Composable
fun FeedContentEmptyPreview() {

    FeedContent(
        visibleArticles = emptyList(),
        searchQuery = "No existe",
        onSearchQueryChange = {},
        shortReadsOnly = false,
        onShortReadsOnlyChange = {},
        selectedTab = "Para ti",
        onTabSelected = {},
        applauseCount = 0,
        onApplaud = {}
    )
}