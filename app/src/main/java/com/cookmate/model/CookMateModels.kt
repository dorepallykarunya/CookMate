package com.cookmate.model

enum class AppLanguage(val code: String, val displayName: String, val localeTag: String) {
    ENGLISH("en", "English", "en-IN"),
    TELUGU("te", "తెలుగు", "te-IN"),
    HINDI("hi", "हिन्दी", "hi-IN")
}

data class UserSessionState(
    val language: AppLanguage = AppLanguage.ENGLISH,
    val selectedCuisine: String = "All",
    val selectedRegion: String = "All",
    val dietFilter: String = "All",
    val mealType: String = "All",
    val foodType: String = "All",     // add
    val category: String = "All",     // add
    val spiceLevel: String = "All",
    val oilPreference: String = "Normal",
    val healthCondition: String = "None",
    val allergies: Set<String> = emptySet(),
    val availableIngredients: Set<String> = emptySet(),
    val longTermHealthGoal: String = "No Preference"
)

data class Recipe(
    val id: String,
    val title: Map<AppLanguage, String>,
    val cuisine: String,
    val region: String? = null,
    val isVeg: Boolean = true,
    val mealType: String = "Lunch",
    val foodType: String = "Regular",
    val category: String = "Curries",
    val prepTimeMins: Int = 30,
    val rating: Double = 4.5,
    val baseSpice: String = "Medium",
    val ingredients: List<String> = emptyList(),
    val allergens: List<String> = emptyList(),
    val baseSteps: Map<AppLanguage, List<String>> = emptyMap()
)