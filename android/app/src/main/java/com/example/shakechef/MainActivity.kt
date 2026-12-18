package com.example.shakechef

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.shakechef.data.FavoritesManager
import com.example.shakechef.data.Meal
import com.example.shakechef.ui.screens.FavoritesScreen
import com.example.shakechef.ui.screens.MealDetailsScreen
import com.example.shakechef.ui.theme.ShakeChefTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val favoritesManager = FavoritesManager(this)

        setContent {
            ShakeChefTheme {

                var selectedMeal by remember {
                    mutableStateOf<Meal?>(null)
                }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        if (selectedMeal == null) {
                            FavoritesScreen(
                                favoritesManager = favoritesManager,
                                onMealClick = { meal ->
                                    selectedMeal = meal
                                }
                            )
                        } else {
                            MealDetailsScreen(
                                meal = selectedMeal!!,
                                favoritesManager = favoritesManager,
                                onBackClick = {
                                    selectedMeal = null
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}