package com.example.myapplication.ui.screens
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.articles
import com.example.myapplication.ui.components.ArticleItem
import com.example.myapplication.ui.components.TabsRow
import com.example.myapplication.ui.components.TopBar
@Composable
fun FeedScreen(
    modifier: Modifier = Modifier
)
{ Column(
        modifier = modifier.fillMaxSize()
    ) {

        TopBar(
            modifier = Modifier.padding(
                horizontal = 16.dp,
                vertical = 12.dp
            )
        )

        TabsRow()
        HorizontalDivider()
        articles.forEach { article ->

            ArticleItem(
                article = article
            )
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FeedScreenPreview() {
    FeedScreen()
}