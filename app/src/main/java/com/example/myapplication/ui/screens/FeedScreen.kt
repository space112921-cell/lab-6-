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
import com.example.myapplication.ui.components.ArticleItem
import com.example.myapplication.ui.components.TabsRow
import com.example.myapplication.ui.components.TopBar
import androidx.compose.runtime.remember

@Composable
fun FeedScreen(
    modifier: Modifier = Modifier
) {


    var selectedTab by rememberSaveable {
        mutableStateOf("Para ti")
    }

    // Estado del buscador
    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }
    var shortReadsOnly by rememberSaveable {
        mutableStateOf(false)
    }
    // Estado del contador de aplausos
    var applauseCount by remember {
        mutableStateOf(0)
    }
    val visibleArticles = articles.filter { article ->

        // aqui es el filtro según la pestaña seleccionada
        val matchesTab = when (selectedTab) {
            "Siguiendo" -> article.isAuthorFollowed
            "Destacados" -> article.isFeatured
            else -> true
        }

        // esto es el filtro según título o autor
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

        // Aqui el articulo tiene que cumplir ambos filtros
        matchesTab && matchesSearch && matchesDuration
    }


    val resultCount = visibleArticles.size

    Column(
        modifier = modifier.fillMaxSize()
    ) {


        TopBar(
            modifier = Modifier.padding(
                horizontal = 16.dp,
                vertical = 12.dp
            )
        )

        // Contador de aplausos, aqui me ayudo chat
        Button(
            onClick = {
                applauseCount++
            },
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Text(
                text = "👏 $applauseCount"
            )
        }
        TabsRow(
            selectedTab = selectedTab,
            onTabSelected = { newTab ->
                selectedTab = newTab
            }
        )
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { newText ->
                searchQuery = newText
            },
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
                onCheckedChange = { isChecked ->
                    shortReadsOnly = isChecked
                }
            )
        }
        Text(
            text = if (resultCount == 1) {
                "1 resultado"
            } else {
                "$resultCount resultados"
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
fun FeedScreenPreview() {
    FeedScreen()
}