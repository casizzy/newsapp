package com.example.newsapp.ui


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.newsapp.ui.theme.NewsAppTheme

// modelo simple de noticia
data class News(val title: String, val date: String = "febrero 08 · 2024")

// ejemplos
private val headlines = listOf(
    NewsScreen("El presidente de EE.UU. no muestra signos de arrepentimiento…"),
    NewsScreen("Bañarse en la piscina del desierto de Cleopatra"),
    NewsScreen("Gigantes tecnológicos")
)

private val worldNews = listOf(
    NewsScreen("El presidente de EE.UU. no muestra signos de arrepentimiento…"),
    NewsScreen("Bañarse en la piscina del desierto de Cleopatra"),
    NewsScreen("Gigantes tecnológicos"),
    NewsScreen("El rover de Marte envía nueva foto")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Newn() {
    var query by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    TextField(
                        value = query,
                        onValueChange = { query = it },
                        placeholder = { Text("Buscar") },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(44.dp)
                            .clip(RoundedCornerShape(16.dp)),
                        colors = TextFieldDefaults.colors(
                            unfocusedContainerColor = Color(0xFFF3F4F6),
                            focusedContainerColor   = Color(0xFFF3F4F6),
                            unfocusedIndicatorColor = Color.Transparent,
                            focusedIndicatorColor   = Color.Transparent
                        )
                    )
                }
            )
        }
    ) { inner ->
        Column(
            modifier = Modifier
                .padding(inner)
                .padding(horizontal = 16.dp)
                .fillMaxSize()
        ) {
            TabsRow()

            Spacer(Modifier.height(16.dp))

            Text(
                "Últimas noticias",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold)
            )
            Spacer(Modifier.height(12.dp))
            HeadlinesCarousel(headlines)

            Spacer(Modifier.height(20.dp))

            Text(
                "Alrededor del mundo",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold)
            )
            Spacer(Modifier.height(12.dp))
            WorldGrid(worldNews)
        }
    }
}

@Composable
private fun TabsRow() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        TabChip("Noticias", selected = true, enabled = true) {}
        TabChip("Eventos", selected = false, enabled = false) {}
        TabChip("Clima", selected = false, enabled = false) {}
    }
}

@Composable
private fun TabChip(text: String, selected: Boolean, enabled: Boolean, onClick: () -> Unit) {
    TextButton(onClick = onClick, enabled = enabled) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = text,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
                    color = if (enabled) Color.Black else Color(0xFFBDBDBD)
                )
            )
            if (selected) {
                Spacer(Modifier.height(4.dp))
                Box(
                    Modifier
                        .height(3.dp)
                        .width(28.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(Color(0xFF6C4DFF))
                )
            }
        }
    }
}

@Composable
private fun HeadlinesCarousel(items: List<NewsScreen>) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        items(items) { news ->
            Column(
                modifier = Modifier
                    .width(260.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFF7C5CFF))
                    .padding(16.dp)
            ) {
                Text(
                    news.title,
                    color = Color.White,
                    maxLines = 3,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold)
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    news.date,
                    color = Color(0xFFEDE7FF),
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}

@Composable
private fun WorldGrid(items: List<NewsScreen>) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(items) { news ->
            Column(
                modifier = Modifier
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color(0xFFF0F1F5))
            ) {
                // placeholder de imagen
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp)
                        .background(Color(0xFFE2E3E9))
                )
                Column(Modifier.padding(12.dp)) {
                    Text(
                        news.title,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewNews() {
    NewsAppTheme {
        NewsScreen()
    }
}
