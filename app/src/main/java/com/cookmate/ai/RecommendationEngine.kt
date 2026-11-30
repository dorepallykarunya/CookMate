package com.cookmate.ai

import com.cookmate.model.Recipe
import com.cookmate.model.UserSessionState
import java.util.Locale

object RecommendationEngine {

    // Common ingredient aliases in English, Telugu and Hindi.
    // Unknown words are preserved rather than guessed.
    private val ingredientAliases = mapOf(
        // Vegetables
        "tomatoes" to "tomato",
        "టమాటా" to "tomato",
        "టమోటా" to "tomato",
        "टमाटर" to "tomato",

        "onions" to "onion",
        "ఉల్లిపాయ" to "onion",
        "ఉల్లిగడ్డ" to "onion",
        "प्याज" to "onion",

        "potatoes" to "potato",
        "బంగాళాదుంప" to "potato",
        "आलू" to "potato",

        "carrots" to "carrot",
        "క్యారెట్" to "carrot",
        "गाजर" to "carrot",

        "green chillies" to "green chilli",
        "green chilies" to "green chilli",
        "పచ్చిమిర్చి" to "green chilli",
        "हरी मिर्च" to "green chilli",

        // Dairy
        "పాలు" to "milk",
        "दूध" to "milk",

        "curd" to "curd",
        "yogurt" to "curd",
        "yoghurt" to "curd",
        "పెరుగు" to "curd",
        "दही" to "curd",

        "butter" to "butter",
        "వెన్న" to "butter",
        "मक्खन" to "butter",

        "paneer" to "paneer",
        "పనీర్" to "paneer",
        "पनीर" to "paneer",

        // Common proteins
        "eggs" to "egg",
        "గుడ్డు" to "egg",
        "గుడ్లు" to "egg",
        "अंडा" to "egg",
        "अंडे" to "egg",

        "chickens" to "chicken",
        "chicken" to "chicken",
        "కోడి" to "chicken",
        "కోడి మాంసం" to "chicken",
        "मुर्गा" to "chicken",
        "चिकन" to "chicken",

        "fish" to "fish",
        "చేప" to "fish",
        "చేపలు" to "fish",
        "मछली" to "fish",

        "prawns" to "prawn",
        "prawn" to "prawn",
        "shrimp" to "prawn",
        "రొయ్యలు" to "prawn",
        "झींगा" to "prawn",

        // Grains and pulses
        "rice" to "rice",
        "బియ్యం" to "rice",
        "అన్నం" to "rice",
        "चावल" to "rice",

        "wheat" to "wheat",
        "గోధుమ" to "wheat",
        "गेहूं" to "wheat",

        "చెనగపప్పు" to "chana dal",
        "శనగపప్పు" to "chana dal",
        "चना दाल" to "chana dal",

        "పెసరపప్పు" to "moong dal",
        "मूंग दाल" to "moong dal",

        // Nuts and seeds
        "peanuts" to "peanut",
        "peanut" to "peanut",
        "groundnuts" to "peanut",
        "వేరుశెనగ" to "peanut",
        "పల్లీలు" to "peanut",
        "मूंगफली" to "peanut",

        "నువ్వులు" to "sesame",
        "तिल" to "sesame"
    )

    private val quantityPattern = Regex(
        """^\s*\d+(?:\.\d+)?\s*(?:/\s*\d+)?\s*"""
    )

    private val unitPattern = Regex(
        """^\s*(?:cups?|tbsp|tablespoons?|tsp|teaspoons?|"""
                + """grams?|g|kg|kilograms?|ml|litres?|liters?|"""
                + """l|pieces?|pcs|bunches?|pinches?|"""
                + """cloves?|slices?|medium|large|small)\s+""",
        RegexOption.IGNORE_CASE
    )

    private fun normalizeText(value: String): String {
        return value
            .trim()
            .lowercase(Locale.ROOT)
            .replace("&", " and ")
            .replace(Regex("[^\\p{L}\\p{N}\\s]"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    private fun canonicalIngredient(value: String): String {
        val normalized = normalizeText(value)
        return ingredientAliases[normalized] ?: normalizePlural(normalized)
    }

    private fun normalizePlural(value: String): String {
        if (value.length < 4 || !value.all { it.code < 128 }) {
            return value
        }

        return when {
            value.endsWith("ies") && value.length > 4 ->
                value.dropLast(3) + "y"

            value.endsWith("oes") && value.length > 4 ->
                value.dropLast(2)

            value.endsWith("s") &&
                    !value.endsWith("ss") &&
                    !value.endsWith("us") ->
                value.dropLast(1)

            else -> value
        }
    }

    private fun normalizeIngredient(value: String): String {
        var result = normalizeText(value)

        result = quantityPattern.replace(result, "")
        result = unitPattern.replace(result, "")

        val preparationWords = listOf(
            "finely chopped",
            "roughly chopped",
            "chopped",
            "finely sliced",
            "sliced",
            "diced",
            "crushed",
            "grated",
            "boiled",
            "soaked",
            "peeled",
            "minced",
            "fresh",
            "optional"
        )

        preparationWords.forEach { word ->
            result = result.replace(
                Regex("\\b${Regex.escape(word)}\\b"),
                " "
            )
        }

        result = result
            .replace(Regex("\\s+"), " ")
            .trim()

        return canonicalIngredient(result)
    }

    private fun normalizeFoodType(value: String): String {
        val normalized = normalizeText(value)
        return when {
            "light" in normalized -> "light"
            "heavy" in normalized -> "heavy"
            else -> normalized
        }
    }

    private fun ingredientsMatch(
        recipeIngredient: String,
        availableIngredient: String
    ): Boolean {
        val recipeName = normalizeIngredient(recipeIngredient)
        val availableName = normalizeIngredient(availableIngredient)

        if (recipeName.isBlank() || availableName.isBlank()) {
            return false
        }

        return recipeName == availableName
    }

    private fun containsSearchText(
        source: String,
        query: String
    ): Boolean {
        val normalizedSource = normalizeText(source)
        val normalizedQuery = normalizeText(query)

        if (normalizedQuery.isBlank()) return true
        if (normalizedSource.isBlank()) return false

        return normalizedSource.contains(normalizedQuery)
    }

    private fun effectiveRegion(recipe: Recipe): String? {
        val explicit = recipe.region
            ?.trim()
            ?.takeIf { it.isNotEmpty() && !it.equals("null", ignoreCase = true) }
        if (explicit != null) return explicit

        val searchable = (
                recipe.title.values.joinToString(" ") + " " + recipe.cuisine
                ).lowercase(Locale.ROOT)

        return when {
            "telangana" in searchable ||
                    "hyderabad" in searchable ||
                    "తెలంగాణ" in searchable ||
                    "హైదరాబాద్" in searchable -> "Telangana"

            "godavari" in searchable ||
                    "గోదావరి" in searchable -> "Godavari"

            "rayalaseema" in searchable ||
                    "రాయలసీమ" in searchable -> "Rayalaseema"

            "andhra" in searchable ||
                    "ఆంధ్ర" in searchable -> "Andhra"

            else -> null
        }
    }

    private fun hasAllergyConflict(
        recipe: Recipe,
        session: UserSessionState
    ): Boolean {
        if (session.allergies.isEmpty()) return false

        val userAllergies = session.allergies
            .map { canonicalIngredient(it) }
            .filter { it.isNotBlank() }
            .toSet()

        val recipeAllergens = recipe.allergens
            .map { canonicalIngredient(it) }
            .filter { it.isNotBlank() }

        return recipeAllergens.any { it in userAllergies }
    }

    private fun matchesHealthGoal(
        recipe: Recipe,
        session: UserSessionState
    ): Boolean {
        val rawGoal = when {
            session.healthCondition.isNotBlank() &&
                    session.healthCondition != "None" &&
                    session.healthCondition != "No Preference" -> session.healthCondition

            session.longTermHealthGoal.isNotBlank() &&
                    session.longTermHealthGoal != "None" &&
                    session.longTermHealthGoal != "No Preference" -> session.longTermHealthGoal

            else -> return true
        }.lowercase(Locale.ROOT)

        val normalizedIngs = recipe.ingredients.map { normalizeIngredient(it) }
        val titleAndStepsText = (
                recipe.title.values.joinToString(" ") + " " +
                        recipe.baseSteps.values.flatten().joinToString(" ")
                ).lowercase(Locale.ROOT)

        return when {
            "diabetic" in rawGoal -> {
                val hasSugar = normalizedIngs.any {
                    it in setOf("sugar", "jaggery", "honey", "condensed milk", "khoya", "mawa")
                }
                val isDessert = recipe.category.equals("Sweets", ignoreCase = true) ||
                        recipe.mealType.equals("Dessert", ignoreCase = true)
                !hasSugar && !isDessert
            }

            "weight loss" in rawGoal || "low carb" in rawGoal -> {
                val isHeavy = normalizeFoodType(recipe.foodType) == "heavy"
                val isDeepFried = "deep fry" in titleAndStepsText || "deep-fry" in titleAndStepsText
                val hasSugar = normalizedIngs.any { it in setOf("sugar", "jaggery", "condensed milk") }
                !isHeavy && !isDeepFried && !hasSugar
            }

            "heart" in rawGoal || "cholesterol" in rawGoal || "bp" in rawGoal -> {
                val isDeepFried = "deep fry" in titleAndStepsText || "deep-fry" in titleAndStepsText
                val hasRedMeatOrCream = normalizedIngs.any {
                    it in setOf("mutton", "beef", "pork", "cream", "butter", "ghee", "dalda")
                }
                !isDeepFried && !hasRedMeatOrCream
            }

            "high protein" in rawGoal -> {
                val proteinIngredients = setOf(
                    "chicken", "egg", "fish", "prawn", "mutton", "paneer", "tofu",
                    "soya", "soya chunks", "dal", "chana dal", "moong dal", "urad dal",
                    "toor dal", "chickpea", "rajma", "lentil", "curd", "milk", "peanut"
                )
                normalizedIngs.any { ing ->
                    ing in proteinIngredients || proteinIngredients.any { p -> ing.contains(p) }
                }
            }

            "weight gain" in rawGoal -> {
                normalizeFoodType(recipe.foodType) != "light"
            }

            "kid" in rawGoal -> {
                !recipe.baseSpice.equals("Spicy", ignoreCase = true)
            }

            else -> true
        }
    }

    private fun calculateIngredientMatch(
        recipe: Recipe,
        session: UserSessionState
    ): Int {
        if (recipe.ingredients.isEmpty()) return 0
        if (session.availableIngredients.isEmpty()) return 0

        val availableIngredients = session.availableIngredients
            .map { normalizeIngredient(it) }
            .filter { it.isNotBlank() }
            .toSet()

        if (availableIngredients.isEmpty()) return 0

        val recipeIngredients = recipe.ingredients
            .map { normalizeIngredient(it) }
            .filter { it.isNotBlank() }
            .distinct()

        if (recipeIngredients.isEmpty()) return 0

        val matchedCount = recipeIngredients.count { ingredient ->
            ingredient in availableIngredients
        }

        return (
                matchedCount.toFloat() /
                        recipeIngredients.size * 100
                ).toInt().coerceIn(0, 100)
    }

    fun filterAndScoreRecipes(
        allRecipes: List<Recipe>,
        session: UserSessionState,
        searchQuery: String = ""
    ): List<Pair<Recipe, Int>> {

        return allRecipes
            .filter { recipe ->
                !hasAllergyConflict(recipe, session)
            }
            .filter { recipe ->
                searchQuery.isBlank() ||
                        recipe.title.values.any { title ->
                            containsSearchText(title, searchQuery)
                        } ||
                        recipe.ingredients.any { ingredient ->
                            containsSearchText(ingredient, searchQuery) ||
                                    ingredientsMatch(ingredient, searchQuery)
                        }
            }
            .filter { recipe ->
                when (session.dietFilter) {
                    "Veg" -> recipe.isVeg
                    "Non-Veg" -> !recipe.isVeg
                    else -> true
                }
            }
            .filter { recipe ->
                val matchesCuisine =
                    session.selectedCuisine.isBlank() ||
                            session.selectedCuisine == "All" ||
                            recipe.cuisine.equals(
                                session.selectedCuisine,
                                ignoreCase = true
                            )

                val matchesRegion =
                    session.selectedRegion.isBlank() ||
                            session.selectedRegion == "All" ||
                            effectiveRegion(recipe)?.equals(
                                session.selectedRegion,
                                ignoreCase = true
                            ) == true

                matchesCuisine && matchesRegion
            }
            .filter { recipe ->
                session.mealType.isBlank() ||
                        session.mealType == "All" ||
                        recipe.mealType.equals(
                            session.mealType,
                            ignoreCase = true
                        ) ||
                        recipe.category.equals(
                            session.mealType,
                            ignoreCase = true
                        )
            }
            .filter { recipe ->
                session.foodType.isBlank() ||
                        session.foodType.equals("All", ignoreCase = true) ||
                        normalizeFoodType(recipe.foodType) == normalizeFoodType(session.foodType)
            }
            .filter { recipe ->
                session.category.isBlank() ||
                        session.category == "All" ||
                        recipe.category.equals(
                            session.category,
                            ignoreCase = true
                        )
            }
            .filter { recipe ->
                session.spiceLevel.isBlank() ||
                        session.spiceLevel == "All" ||
                        recipe.baseSpice.equals(
                            session.spiceLevel,
                            ignoreCase = true
                        )
            }
            .filter { recipe ->
                matchesHealthGoal(recipe, session)
            }
            .map { recipe ->
                recipe to calculateIngredientMatch(recipe, session)
            }
            .sortedByDescending { it.second }
    }

    fun adjustStepsForHealth(
        steps: List<String>,
        session: UserSessionState
    ): List<String> {
        return steps
    }
}