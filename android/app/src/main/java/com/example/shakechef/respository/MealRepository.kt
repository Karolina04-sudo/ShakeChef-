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
                    meal.ingredient1 to meal.measure1,
                    meal.ingredient2 to meal.measure2,
                    meal.ingredient3 to meal.measure3,
                    meal.ingredient4 to meal.measure4,
                    meal.ingredient5 to meal.measure5,
                    meal.ingredient6 to meal.measure6,
                    meal.ingredient7 to meal.measure7,
                    meal.ingredient8 to meal.measure8,
                    meal.ingredient9 to meal.measure9,
                    meal.ingredient10 to meal.measure10,
                    meal.ingredient11 to meal.measure11,
                    meal.ingredient12 to meal.measure12,
                    meal.ingredient13 to meal.measure13,
                    meal.ingredient14 to meal.measure14,
                    meal.ingredient15 to meal.measure15,
                    meal.ingredient16 to meal.measure16,
                    meal.ingredient17 to meal.measure17,
                    meal.ingredient18 to meal.measure18,
                    meal.ingredient19 to meal.measure19,
                    meal.ingredient20 to meal.measure20
                ).mapNotNull { (ingredient, measure) ->
                    ingredient?.takeIf { it.isNotBlank() }?.let {
                        val amount = measure?.trim().orEmpty()
                        if (amount.isNotEmpty()) "$amount $it" else it
                    }
                }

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