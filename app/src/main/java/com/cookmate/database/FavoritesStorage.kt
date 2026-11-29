package com.cookmate.database

import android.content.Context

object FavoritesStorage {
    private const val PREFS_NAME = "cookmate_favorites_prefs"
    private const val KEY_FAVORITE_IDS = "favorite_recipe_ids"

    fun getFavoriteIds(context: Context): Set<String> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getStringSet(KEY_FAVORITE_IDS, emptySet())?.toSet() ?: emptySet()
    }

    fun isFavorite(context: Context, recipeId: String): Boolean {
        return recipeId in getFavoriteIds(context)
    }

    fun saveFavorite(context: Context, recipeId: String): Set<String> {
        val updated = getFavoriteIds(context) + recipeId
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putStringSet(KEY_FAVORITE_IDS, updated)
            .apply()
        return updated
    }

    fun removeFavorite(context: Context, recipeId: String): Set<String> {
        val updated = getFavoriteIds(context) - recipeId
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putStringSet(KEY_FAVORITE_IDS, updated)
            .apply()
        return updated
    }

    fun toggleFavorite(context: Context, recipeId: String): Set<String> {
        return if (isFavorite(context, recipeId)) {
            removeFavorite(context, recipeId)
        } else {
            saveFavorite(context, recipeId)
        }
    }
}