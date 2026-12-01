package com.cookmate.database

import android.content.Context
import com.cookmate.model.AppLanguage
import com.cookmate.model.Recipe
import org.json.JSONArray
import org.json.JSONObject

object UserRecipeStorage {
    private const val PREFS_NAME = "cookmate_user_recipes"
    private const val KEY_RECIPES_JSON = "recipes_json"

    fun loadRecipes(context: Context): List<Recipe> {
        val raw = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_RECIPES_JSON, null)
            .orEmpty()
        if (raw.isBlank()) return emptyList()

        return runCatching {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    val titleObj = obj.optJSONObject("title") ?: JSONObject()
                    val titleMap = mapOf(
                        AppLanguage.ENGLISH to titleObj.optString("en", ""),
                        AppLanguage.TELUGU to titleObj.optString("te", ""),
                        AppLanguage.HINDI to titleObj.optString("hi", "")
                    ).filterValues { it.isNotBlank() }

                    val ingArray = obj.optJSONArray("ingredients") ?: JSONArray()
                    val ingredients = List(ingArray.length()) { idx -> ingArray.optString(idx) }

                    val stepsObj = obj.optJSONObject("baseSteps") ?: JSONObject()
                    fun readSteps(key: String): List<String> {
                        val arr = stepsObj.optJSONArray(key) ?: return emptyList()
                        return List(arr.length()) { idx -> arr.optString(idx) }
                    }
                    val stepsMap = mapOf(
                        AppLanguage.ENGLISH to readSteps("en"),
                        AppLanguage.TELUGU to readSteps("te"),
                        AppLanguage.HINDI to readSteps("hi")
                    ).filterValues { it.isNotEmpty() }

                    add(
                        Recipe(
                            id = obj.getString("id"),
                            title = titleMap,
                            cuisine = obj.optString("cuisine", "Telugu"),
                            region = obj.optString("region", "").ifBlank { null },
                            isVeg = obj.optBoolean("isVeg", true),
                            mealType = obj.optString("mealType", "Lunch"),
                            foodType = obj.optString("foodType", "Regular"),
                            category = obj.optString("category", "Curries"),
                            prepTimeMins = obj.optInt("prepTimeMins", 25),
                            rating = obj.optDouble("rating", 5.0),
                            baseSpice = obj.optString("baseSpice", "Medium"),
                            ingredients = ingredients,
                            allergens = emptyList(),
                            baseSteps = stepsMap
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    fun saveRecipes(context: Context, recipes: List<Recipe>) {
        val array = JSONArray()
        recipes.forEach { recipe ->
            val obj = JSONObject().apply {
                put("id", recipe.id)
                put("title", JSONObject().apply {
                    put("en", recipe.title[AppLanguage.ENGLISH].orEmpty())
                    put("te", recipe.title[AppLanguage.TELUGU].orEmpty())
                    put("hi", recipe.title[AppLanguage.HINDI].orEmpty())
                })
                put("cuisine", recipe.cuisine)
                put("region", recipe.region.orEmpty())
                put("isVeg", recipe.isVeg)
                put("mealType", recipe.mealType)
                put("foodType", recipe.foodType)
                put("category", recipe.category)
                put("prepTimeMins", recipe.prepTimeMins)
                put("rating", recipe.rating)
                put("baseSpice", recipe.baseSpice)
                put("ingredients", JSONArray(recipe.ingredients))
                put("baseSteps", JSONObject().apply {
                    put("en", JSONArray(recipe.baseSteps[AppLanguage.ENGLISH].orEmpty()))
                    put("te", JSONArray(recipe.baseSteps[AppLanguage.TELUGU].orEmpty()))
                    put("hi", JSONArray(recipe.baseSteps[AppLanguage.HINDI].orEmpty()))
                })
            }
            array.put(obj)
        }
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_RECIPES_JSON, array.toString())
            .apply()
    }
}