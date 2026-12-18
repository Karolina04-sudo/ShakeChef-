package com.example.shakechef.data

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class FavoritesManager(context: Context) {

    private val preferences = context.getSharedPreferences(
        "favorites",
        Context.MODE_PRIVATE
    )

    private val gson = Gson()

    fun getFavorites(): List<Meal> {
        val json = preferences.getString("meals", null) ?: return emptyList()

        val type = object : TypeToken<List<Meal>>() {}.type

        return gson.fromJson(json, type) ?: emptyList()
    }

    fun addFavorite(meal: Meal) {
        val favorites = getFavorites().toMutableList()

        if (favorites.none { it.id == meal.id }) {
            favorites.add(meal)
            saveFavorites(favorites)
        }
    }

    fun removeFavorite(id: String) {
        val favorites = getFavorites().filter { it.id != id }
        saveFavorites(favorites)
    }

    private fun saveFavorites(favorites: List<Meal>) {
        val json = gson.toJson(favorites)

        preferences.edit()
            .putString("meals", json)
            .apply()
    }
}