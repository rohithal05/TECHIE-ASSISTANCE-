package com.example.technewshub.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.technewshub.data.model.Article
import com.example.technewshub.ui.components.GlassCard
import com.example.technewshub.ui.theme.*
import com.example.technewshub.viewmodel.NewsUiState
import com.example.technewshub.viewmodel.NewsViewModel

@Composable
fun HomeScreen(viewModel: NewsViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    var selectedCategory by remember { mutableStateOf("All") }
    val categories = listOf("All", "Space", "Engineering", "AI")

    LaunchedEffect(selectedCategory) {
        val query = when(selectedCategory) {
            "All" -> "technology"
            "Space" -> "space technology OR NASA OR SpaceX"
            "Engineering" -> "engineering OR industry"
            "AI" -> "artificial intelligence OR machine learning"
            else -> "technology"
        }
        viewModel.fetchNews(query)
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(DeepBlack, DarkNavy)))
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item {
            HeaderSection()
            CategorySelector(
                categories = categories,
                selectedCategory = selectedCategory,
                onCategorySelected = { selectedCategory = it }
            )
            Text(
                "Top News",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 16.dp)
            )
        }

        when (val state = uiState) {
            is NewsUiState.Loading -> {
                item {
                    Box(modifier = Modifier.fillMaxWidth().height(300.dp), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = AccentPurple)
                    }
                }
            }
            is NewsUiState.Success -> {
                if (state.articles.isNotEmpty()) {
                    item {
                        FeaturedNewsCard(state.articles.first())
                    }
                    item {
                        TrendingSection()
                    }
                    items(state.articles.drop(1)) { article ->
                        NewsListItem(article)
                    }
                }
            }
            is NewsUiState.Error -> {
                item {
                    Text(state.message, color = Color.Red, modifier = Modifier.padding(16.dp))
                }
            }
        }
    }
}

@Composable
fun HeaderSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 24.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                "TechPulse by KARO",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold,
                color = TextPrimary
            )
            Text(
                "Stay Ahead. Stay Informed.",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }
        IconButton(
            onClick = {},
            modifier = Modifier
                .clip(CircleShape)
                .background(GlassWhite)
        ) {
            Icon(Icons.Default.Notifications, contentDescription = null, tint = TextPrimary)
        }
    }
}

@Composable
fun CategorySelector(
    categories: List<String>,
    selectedCategory: String,
    onCategorySelected: (String) -> Unit
) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(categories) { category ->
            val isSelected = category == selectedCategory
            val backgroundColor = if (isSelected) AccentPurple else GlassWhite
            val textColor = if (isSelected) Color.White else TextSecondary

            Surface(
                onClick = { onCategorySelected(category) },
                shape = RoundedCornerShape(24.dp),
                color = backgroundColor,
                modifier = Modifier.height(40.dp)
            ) {
                Box(modifier = Modifier.padding(horizontal = 24.dp), contentAlignment = Alignment.Center) {
                    Text(category, color = textColor, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
fun FeaturedNewsCard(article: Article) {
    GlassCard(modifier = Modifier.height(350.dp)) {
        Box(modifier = Modifier.fillMaxSize()) {
            AsyncImage(
                model = article.urlToImage,
                contentDescription = null,
                modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f))))
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
            ) {
                Surface(
                    color = AccentPurple.copy(alpha = 0.8f),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        "TECH",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    article.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    maxLines = 2
                )
            }
        }
    }
}

@Composable
fun TrendingSection() {
    Column(modifier = Modifier.padding(vertical = 16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Trending Now", fontWeight = FontWeight.Bold, color = TextPrimary)
            Text("View All", color = AccentPurple, style = MaterialTheme.typography.bodySmall)
        }
        Spacer(modifier = Modifier.height(12.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            val tags = listOf("#SpaceX", "#AI", "#Robotics", "#ChatGPT")
            items(tags) { tag ->
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = GlassWhite,
                    border = androidx.compose.foundation.BorderStroke(1.dp, GlassBorder)
                ) {
                    Text(
                        tag,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        color = TextSecondary,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}

@Composable
fun NewsListItem(article: Article) {
    GlassCard(modifier = Modifier.padding(vertical = 8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
                model = article.urlToImage,
                contentDescription = null,
                modifier = Modifier.size(80.dp).clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    article.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary,
                    maxLines = 2
                )
                Text(
                    article.source.name,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
        }
    }
}