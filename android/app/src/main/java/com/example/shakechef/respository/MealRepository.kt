package com.example.shakechef.repository

import com.example.shakechef.api.RetrofitClient
import com.example.shakechef.data.Meal

class MealRepository {

    suspend fun getRandomMeal(): Meal? {
        return try {
            val response = RetrofitClient.mealApi.getRandomMeal()
            val apiMeal = response.meals?.firstOrNull()

            apiMeal?.let { meal ->

                val ingredients = listOf(
                    meal.ingredient1,
                    meal.ingredient2,
                    meal.ingredient3,
                    meal.ingredient4,
                    meal.ingredient5,
                    meal.ingredient6,
                    meal.ingredient7,
                    meal.ingredient8,
                    meal.ingredient9,
                    meal.ingredient10,
                    meal.ingredient11,
                    meal.ingredient12,
                    meal.ingredient13,
                    meal.ingredient14,
                    meal.ingredient15,
                    meal.ingredient16,
                    meal.ingredient17,
                    meal.ingredient18,
                    meal.ingredient19,
                    meal.ingredient20
                ).filterNotNull()
                    .filter { it.isNotBlank() }

                Meal(
                    id = meal.id,
                    name = meal.name,
                    category = meal.category ?: "",
                    area = meal.area ?: "",
                    imageUrl = meal.imageUrl ?: "",
                    instructions = meal.instructions ?: "",
                    ingredients = ingredients
                )
            }
        } catch (e: Exception) {
            null
        }
    }
}