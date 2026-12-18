package com.example.shakechef.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.shakechef.data.FavoritesManager
import com.example.shakechef.data.Meal

@Composable
fun MealDetailsScreen(
    meal: Meal,
    favoritesManager: FavoritesManager,
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Button(onClick = onBackClick) {
            Text("Powrót")
        }

        Spacer(modifier = Modifier.height(16.dp))

        AsyncImage(
            model = meal.imageUrl,
            contentDescription = meal.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = meal.name,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text("Kategoria: ${meal.category}")
        Text("Kraj pochodzenia: ${meal.area}")

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                favoritesManager.addFavorite(meal)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Dodaj do ulubionych")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Składniki",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        meal.ingredients.forEach { ingredient ->
            Text("• $ingredient")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Sposób przygotowania",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = meal.instructions)
    }
}