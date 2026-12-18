package com.example.shakechef.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.shakechef.data.FavoritesManager
import com.example.shakechef.data.Meal

@Composable
fun FavoritesScreen(
    favoritesManager: FavoritesManager,
    onMealClick: (Meal) -> Unit
) {
    var favorites by remember {
        mutableStateOf(favoritesManager.getFavorites())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Ulubione przepisy",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (favorites.isEmpty()) {
            Text("Nie masz jeszcze ulubionych przepisów.")
        } else {
            LazyColumn {
                items(favorites, key = { it.id }) { meal ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onMealClick(meal) }
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AsyncImage(
                            model = meal.imageUrl,
                            contentDescription = meal.name,
                            modifier = Modifier.size(80.dp)
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Text(
                            text = meal.name,
                            modifier = Modifier.weight(1f)
                        )

                        IconButton(
                            onClick = {
                                favoritesManager.removeFavorite(meal.id)
                                favorites = favoritesManager.getFavorites()
                            }
                        ) {
                            Text("🗑")
                        }
                    }

                    HorizontalDivider()
                }
            }
        }
    }
}