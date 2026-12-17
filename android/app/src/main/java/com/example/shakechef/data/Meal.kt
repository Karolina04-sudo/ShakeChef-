package com.example.shakechef.data

data class Meal(
    val id: String,
    val name: String,
    val category: String,
    val area: String,
    val imageUrl: String,
    val instructions: String,
    val ingredients: List<String>
) {
    companion object {
        val sample = Meal(
            id = "52772",
            name = "Teriyaki Chicken Casserole",
            category = "Chicken",
            area = "Japanese",
            imageUrl = "https://www.themealdb.com/images/media/meals/wvpsxx1468256321.jpg",
            instructions = "Mix the ingredients and bake until the chicken is cooked.",
            ingredients = listOf(
                "Chicken",
                "Soy sauce",
                "Brown sugar",
                "Garlic",
                "Ginger"
            )
        )
    }
}