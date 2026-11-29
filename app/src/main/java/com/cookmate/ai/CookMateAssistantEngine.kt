package com.cookmate.ai

import com.cookmate.model.AppLanguage
import com.cookmate.model.Recipe
import com.cookmate.model.UserSessionState
import java.util.Locale

object CookMateAssistantEngine {

    private data class LocalizedSwap(
        val en: String,
        val te: String,
        val hi: String
    ) {
        fun forLang(lang: AppLanguage): String = when (lang) {
            AppLanguage.TELUGU -> te
            AppLanguage.HINDI -> hi
            else -> en
        }
    }

    private val substitutions = mapOf(
        "curd" to LocalizedSwap(
            en = "yogurt, buttermilk, or lemon juice with warm milk",
            te = "పెరుగు, మజ్జిగ లేదా గోరువెచ్చని పాలలో కొద్దిగా నిమ్మరసం",
            hi = "दही, छाछ या गुनगुने दूध में थोड़ा नींबू का रस"
        ),
        "yogurt" to LocalizedSwap(
            en = "fresh curd, sour cream, or coconut milk",
            te = "తాజా పెరుగు, క్రీమ్ లేదా కొబ్బరి పాలు",
            hi = "ताज़ा दही, क्रीम या नारियल का दूध"
        ),
        "paneer" to LocalizedSwap(
            en = "tofu or halloumi",
            te = "టోఫు లేదా ఉడికించిన బంగాళాదుంప ముక్కలు",
            hi = "टोफू या उबले आलू के टुकड़े"
        ),
        "tomato" to LocalizedSwap(
            en = "tamarind pulp or amchur powder",
            te = "చింతపండు గుజ్జు లేదా ఆమ్చూర్ పొడి",
            hi = "इमली का गूदा या अमचूर पाउडर"
        ),
        "onion" to LocalizedSwap(
            en = "shallots or spring onion",
            te = "చిన్న ఉల్లిపాయలు లేదా ఉల్లికాడలు",
            hi = "छोटे प्याज या हरा प्याज"
        ),
        "ginger" to LocalizedSwap(
            en = "dry ginger powder",
            te = "శొంఠి పొడి",
            hi = "सोंठ पाउडर"
        ),
        "garlic" to LocalizedSwap(
            en = "garlic powder",
            te = "వెల్లుల్లి పొడి या ఇంగువ",
            hi = "लहसुन पाउडर या हींग"
        ),
        "cream" to LocalizedSwap(
            en = "cashew paste or malai",
            te = "జీడిపప్పు పేస్ట్ లేదా మీగడ",
            hi = "काजू का पेस्ट या मलाई"
        ),
        "ghee" to LocalizedSwap(
            en = "butter or cooking oil",
            te = "వెన్న లేదా వంట నూనె",
            hi = "मक्खन या खाना पकाने का तेल"
        ),
        "coriander" to LocalizedSwap(
            en = "mint leaves or curry leaves",
            te = "పుదీనా ఆకులు లేదా కరివేపాకు",
            hi = "पुदीना या करी पत्ता"
        ),
        "gongura" to LocalizedSwap(
            en = "spinach with tamarind paste",
            te = "చింతపండు గుజ్జుతో కలిపిన పాలకూర",
            hi = "इमली के पेस्ट के साथ पालक"
        ),
        "lemon" to LocalizedSwap(
            en = "vinegar or tamarind extract",
            te = "నిమ్మరసం లేదా చింతపండు రసం",
            hi = "सिरका या इमली का रस"
        )
    )

    private val howToMakePrefixes = listOf(
        "how to make ",
        "how do i make ",
        "how to prepare ",
        "how do i prepare ",
        "how to cook ",
        "recipe for ",
        "steps for ",
        "make me ",
        "prepare ",
        "ఎలా చేయాలి ",
        "ఎలా వండాలి ",
        "కैसे बनाएं ",
        "कैसे पकाएं "
    )

    private val aliases = mapOf(
        // Chicken
        "chickens" to "chicken",
        "kodi" to "chicken",
        "కోడి" to "chicken",
        "చికెన్" to "chicken",
        "కోడి మాంసం" to "chicken",
        "मुर्गा" to "chicken",
        "मुर्गी" to "chicken",
        "चिकन" to "chicken",

        // Mutton
        "goat" to "mutton",
        "lamb" to "mutton",
        "మటన్" to "mutton",
        "మేక మాంసం" to "mutton",
        "मटन" to "mutton",

        // Fish
        "చేప" to "fish",
        "చేపలు" to "fish",
        "మత్స్యం" to "fish",
        "मछली" to "fish",

        // Prawns
        "prawns" to "prawn",
        "shrimp" to "prawn",
        "రొయ్యలు" to "prawn",
        "झींगा" to "prawn",

        // Egg
        "eggs" to "egg",
        "గుడ్డు" to "egg",
        "గుడ్లు" to "egg",
        "अंडा" to "egg",
        "अंडे" to "egg",

        // Noodles
        "noodle" to "noodles",
        "నూడుల్స్" to "noodles",
        "నూడిల్" to "noodles",
        "नूडल" to "noodles",
        "नूडल्स" to "noodles",

        // Rice
        "బియ్యం" to "rice",
        "అన్నం" to "rice",
        "चावल" to "rice",

        // Paneer
        "పనీర్" to "paneer",
        "पनीर" to "paneer",

        // Vegetables
        "టమాటా" to "tomato",
        "టమోటా" to "tomato",
        "टमाटर" to "tomato",

        "ఉల్లిపాయ" to "onion",
        "ఉల్లిగడ్డ" to "onion",
        "प्याज" to "onion",

        "బంగాళాదుంప" to "potato",
        "आलू" to "potato",

        "క్యారెట్" to "carrot",
        "गाजर" to "carrot",

        "పచ్చిమిర్చి" to "green chilli",
        "हरी मिर्च" to "green chilli",

        // Dairy
        "పెరుగు" to "curd",
        "दही" to "curd",
        "పాలు" to "milk",
        "दूध" to "milk"
    )

    private val nonVegIngredients = setOf(
        "chicken",
        "mutton",
        "fish",
        "prawn",
        "egg",
        "beef",
        "pork"
    )

    private fun normalizeText(text: String): String {
        return text
            .lowercase(Locale.ROOT)
            .replace("&", " and ")
            .replace(Regex("""[^\p{L}\p{N}\s]"""), " ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    private fun normalizeTokens(text: String): Set<String> {
        val normalized = normalizeText(text)
        if (normalized.isBlank()) return emptySet()

        return normalized
            .split(Regex("\\s+"))
            .filter { it.isNotBlank() }
            .map { token -> aliases[token] ?: token }
            .toSet()
    }

    private fun containsWholeNormalizedWord(normalizedQuery: String, term: String): Boolean {
        val cleanTerm = normalizeText(term)
        if (cleanTerm.isBlank() || normalizedQuery.isBlank()) return false
        return Regex("""(?:^|\s)${Regex.escape(cleanTerm)}(?=$|\s)""").containsMatchIn(normalizedQuery)
    }

    private fun containsAny(query: String, words: List<String>): Boolean {
        val normalized = normalizeText(query)
        return words.any { word ->
            val normWord = normalizeText(word)
            if (normWord.contains(" ")) normalized.contains(normWord)
            else containsWholeNormalizedWord(normalized, normWord)
        }
    }

    private fun hasAllergyConflict(recipe: Recipe, session: UserSessionState): Boolean {
        val userAllergies = session.allergies
            .flatMap { normalizeTokens(it) }
            .toSet()

        val recipeAllergens = recipe.allergens
            .flatMap { normalizeTokens(it) }
            .toSet()

        return userAllergies.any { it in recipeAllergens }
    }

    private fun isDietAllowed(recipe: Recipe, session: UserSessionState): Boolean {
        return when (session.dietFilter) {
            "Veg" -> recipe.isVeg
            "Non-Veg" -> !recipe.isVeg
            else -> true
        }
    }

    private fun isRecipeSafe(recipe: Recipe, session: UserSessionState): Boolean {
        return isDietAllowed(recipe, session) && !hasAllergyConflict(recipe, session)
    }

    private fun extractDishTerm(query: String): String {
        var cleaned = normalizeText(query)

        for (prefix in howToMakePrefixes) {
            val normPrefix = normalizeText(prefix)
            if (cleaned.startsWith("$normPrefix ")) {
                cleaned = cleaned.removePrefix("$normPrefix ")
                break
            }
            if (cleaned.endsWith(" $normPrefix")) {
                cleaned = cleaned.removeSuffix(" $normPrefix")
                break
            }
        }

        val stopWords = setOf(
            "how", "to", "do", "i", "make",
            "prepare", "cook", "recipe", "for",
            "steps", "of", "a", "an", "the",
            "please", "show", "me", "give",
            "suggest", "tell", "want", "some",
            "can", "you", "what", "is",
            "quick", "fast", "easy", "simple",
            "ఎలా", "చేయాలి", "వండాలి", "వంటకం", "దశలు", "చెప్పండి",
            "कैसे", "बनाएं", "पकाएं", "रेसिपी", "विधि", "बताएं"
        )

        return cleaned
            .split(Regex("\\s+"))
            .filter { it.isNotBlank() && it !in stopWords }
            .joinToString(" ")
            .trim()
    }

    private fun findBestRecipeMatch(
        dishTerm: String,
        recipes: List<Recipe>,
        session: UserSessionState
    ): Recipe? {
        if (dishTerm.isBlank()) return null

        val queryTokens = normalizeTokens(dishTerm)
        if (queryTokens.isEmpty()) return null

        val explicitlyRequestedNonVeg = queryTokens.any { it in nonVegIngredients }

        return recipes
            .mapNotNull { recipe ->
                if (!isRecipeSafe(recipe, session)) return@mapNotNull null
                if (explicitlyRequestedNonVeg && recipe.isVeg) return@mapNotNull null

                val titleTokens = recipe.title.values
                    .flatMap { normalizeTokens(it) }
                    .toSet()

                val ingredientTokens = recipe.ingredients
                    .flatMap { normalizeTokens(it) }
                    .toSet()

                val allRecipeTokens = titleTokens + ingredientTokens

                val missingTokens = queryTokens.filterNot { it in allRecipeTokens }
                if (missingTokens.isNotEmpty()) return@mapNotNull null

                if (explicitlyRequestedNonVeg) {
                    val requestedProteins = queryTokens.filter { it in nonVegIngredients }
                    if (!allRecipeTokens.containsAll(requestedProteins)) return@mapNotNull null
                }

                val titleHits = queryTokens.count { it in titleTokens }
                val ingredientHits = queryTokens.count { it in ingredientTokens }

                var score = 0
                score += titleHits * 50
                score += ingredientHits * 20
                if (titleTokens.containsAll(queryTokens)) score += 100
                if (titleTokens == queryTokens) score += 50

                recipe to score
            }
            .maxByOrNull { it.second }
            ?.first
    }

    private fun getRecommendedRecipes(
        query: String,
        recipes: List<Recipe>,
        session: UserSessionState
    ): List<Recipe> {
        val isQuick = containsAny(query, listOf("quick", "fast", "15 minutes", "15 min", "త్వరగా", "झटपट"))

        return recipes
            .filter { recipe ->
                if (!isRecipeSafe(recipe, session)) return@filter false
                if (isQuick && recipe.prepTimeMins > 25) return@filter false

                if (
                    session.selectedCuisine != "All" &&
                    session.selectedCuisine.isNotBlank() &&
                    !recipe.cuisine.equals(session.selectedCuisine, ignoreCase = true)
                ) return@filter false

                if (
                    session.selectedRegion != "All" &&
                    session.selectedRegion.isNotBlank() &&
                    !recipe.region.isNullOrEmpty() &&
                    !recipe.region.equals(session.selectedRegion, ignoreCase = true)
                ) return@filter false

                if (
                    session.mealType != "All" &&
                    session.mealType.isNotBlank() &&
                    !recipe.mealType.equals(session.mealType, ignoreCase = true) &&
                    !recipe.category.equals(session.mealType, ignoreCase = true)
                ) return@filter false

                if (
                    session.foodType != "All" &&
                    session.foodType.isNotBlank() &&
                    !recipe.foodType.equals(session.foodType, ignoreCase = true)
                ) return@filter false

                if (
                    session.category != "All" &&
                    session.category.isNotBlank() &&
                    !recipe.category.equals(session.category, ignoreCase = true)
                ) return@filter false

                if (
                    session.spiceLevel != "All" &&
                    session.spiceLevel.isNotBlank() &&
                    !recipe.baseSpice.equals(session.spiceLevel, ignoreCase = true)
                ) return@filter false

                true
            }
            .map { recipe ->
                val available = session.availableIngredients
                    .flatMap { normalizeTokens(it) }
                    .toSet()

                val recipeIngredients = recipe.ingredients
                    .flatMap { normalizeTokens(it) }
                    .toSet()

                val ingredientScore = if (recipeIngredients.isEmpty()) {
                    0
                } else {
                    recipeIngredients.count { it in available } * 100 / recipeIngredients.size
                }

                recipe to ingredientScore
            }
            .sortedByDescending { it.second }
            .take(3)
            .map { it.first }
    }

    fun generateReply(
        userQuery: String,
        recipes: List<Recipe>,
        session: UserSessionState
    ): String {
        val rawQuery = userQuery.trim()
        val q = normalizeText(rawQuery)
        val lang = session.language

        if (q.isBlank()) {
            return when (lang) {
                AppLanguage.TELUGU -> "దయచేసి మీ ప్రశ్నను టైప్ చేయండి! 👨‍🍳"
                AppLanguage.HINDI -> "कृपया अपना सवाल लिखें! 👨‍🍳"
                else -> "Please enter your question, Chef! 👨‍🍳"
            }
        }

        // 1. Greetings
        if (
            q in listOf("hi", "hello", "hey", "namaste", "hii", "నమస్తే", "नमस्ते") ||
            q.startsWith("hi ") ||
            q.startsWith("hello ")
        ) {
            return when (lang) {
                AppLanguage.TELUGU -> "నమస్తే చెఫ్! 👨‍🍳✨ ఈరోజు ఏం వండుదాం?"
                AppLanguage.HINDI -> "नमस्ते शेफ! 👨‍🍳✨ आज क्या पकाना चाहेंगे?"
                else -> "Namaste Chef! 👨‍🍳✨ What would you like to cook today?"
            }
        }

        // 2. Thank you
        if (containsAny(q, listOf("thank", "thanks", "ధన్యవాద", "धन्यवाद"))) {
            return when (lang) {
                AppLanguage.TELUGU -> "మీకు సహాయం చేయడం నాకు ఆనందంగా ఉంది! 😊"
                AppLanguage.HINDI -> "आपकी मदद करके खुशी हुई! 😊"
                else -> "You're welcome, Chef! Happy cooking! 😊"
            }
        }

        // 3. Kitchen problem detection
        val spicyProblem = containsAny(
            q,
            listOf(
                "too spicy", "too much spicy", "too much chilli", "too much chili",
                "too hot", "spice is too much", "కారం ఎక్కువ", "చాలా కారం",
                "तीखा ज्यादा", "बहुत तीखा"
            )
        )
        if (spicyProblem) {
            return when (lang) {
                AppLanguage.TELUGU -> "కారం ఎక్కువైందా? 😅 కూరకు సరిపడా పెరుగు లేదా కొబ్బరి పాలు కొద్దికొద్దిగా కలిపి రుచి చూడండి."
                AppLanguage.HINDI -> "तीखापन ज़्यादा हो गया? 😅 थोड़ा दही या नारियल का दूध मिलाएं और स्वाद जांचें।"
                else -> "Too spicy? 😅 Add a little curd or coconut milk gradually, tasting as you go."
            }
        }

        val saltProblem = containsAny(
            q,
            listOf(
                "too salty", "too much salt", "salt is too much", "excess salt",
                "ఉప్పు ఎక్కువ", "చాలా ఉప్పు", "नमक ज्यादा", "बहुत नमक"
            )
        )
        if (saltProblem) {
            return when (lang) {
                AppLanguage.TELUGU -> "ఉప్పు ఎక్కువైతే ఉప్పు లేని గ్రేవీ లేదా ఇతర పదార్థాలను కొద్దికొద్దిగా కలిపి రుచిని సమతుల్యం చేయండి."
                AppLanguage.HINDI -> "नमक ज़्यादा हो तो बिना नमक वाली ग्रेवी या अन्य सामग्री मिलाकर स्वाद संतुलित करें।"
                else -> "If the dish is too salty, gradually add unsalted ingredients or more unsalted gravy to balance it."
            }
        }

        // 4. Ingredient substitutions
        val substitutionRequest = containsAny(
            q,
            listOf(
                "substitute", "instead of", "replace", "don't have", "dont have",
                "alternative for", "లేకపోతే", "బదులుగా", "बदले", "की जगह"
            )
        )
        if (substitutionRequest) {
            val matchedSub = substitutions.entries.firstOrNull { (key, _) ->
                containsWholeNormalizedWord(q, key)
            }
            if (matchedSub != null) {
                val (item, swap) = matchedSub
                val swapText = swap.forLang(lang)
                return when (lang) {
                    AppLanguage.TELUGU -> "💡 $item లేకపోతే దానికి బదులుగా $swapText వాడవచ్చు. వంటకాన్ని బట్టి పరిమాణాన్ని సర్దుబాటు చేయండి."
                    AppLanguage.HINDI -> "💡 $item की जगह $swapText इस्तेमाल कर सकते हैं। डिश के अनुसार मात्रा समायोजित करें।"
                    else -> "💡 You can use $swapText instead of $item. Adjust the quantity according to your dish."
                }
            }
        }

        // 5. Identify recipe requests
        val explicitHowToMake =
            howToMakePrefixes.any {
                val norm = normalizeText(it)
                q.startsWith(norm) || q.endsWith(" $norm")
            } ||
                    q.contains("how to make") ||
                    q.contains("how do i make") ||
                    q.contains("how to prepare") ||
                    q.contains("how to cook") ||
                    q.contains("ఎలా చేయాలి") ||
                    q.contains("कैसे बनाएं")

        val dishTerm = extractDishTerm(q)

        val isGeneralSuggest = containsAny(
            q,
            listOf(
                "suggest", "recommend", "what can i cook", "what should i cook",
                "give me ideas", "recipe ideas", "something to cook",
                "వంటకం సూచించు", "ఏం వండాలి", "रेसिपी सुझाओ", "क्या बनाऊं"
            )
        )

        val hasSpecificDish =
            dishTerm.split(Regex("\\s+")).count { it.isNotBlank() } >= 2 ||
                    normalizeTokens(dishTerm).any { it in nonVegIngredients }

        val shouldFindRecipe =
            explicitHowToMake ||
                    (dishTerm.length >= 2 && (!isGeneralSuggest || hasSpecificDish))

        if (shouldFindRecipe) {
            val matchedRecipe = findBestRecipeMatch(dishTerm, recipes, session)
            if (matchedRecipe != null) {
                return formatHowToMakeSection(matchedRecipe, lang)
            }
            return when (lang) {
                AppLanguage.TELUGU -> "🔎 \"$dishTerm\" కోసం మీ రెసిపీ డేటాబేస్‌లో సరిపోలే వంటకం దొరకలేదు. దయచేసి వేరే పేరు ప్రయత్నించండి."
                AppLanguage.HINDI -> "🔎 \"$dishTerm\" के लिए आपके रेसिपी डेटाबेस में सही रेसिपी नहीं मिली। कृपया दूसरा नाम आज़माएं।"
                else -> "🔎 I couldn't find an exact matching recipe for \"$dishTerm\" in your recipe database. Please try another name or check whether this recipe exists in your catalog."
            }
        }

        // 6. General recommendations
        val generalRecommendation =
            isGeneralSuggest ||
                    containsAny(
                        q,
                        listOf("quick recipe", "easy recipe", "hungry", "suggest food", "recommend food", "వంటకాలు", "रेसिपी")
                    )

        if (generalRecommendation) {
            val recommended = getRecommendedRecipes(q, recipes, session)
            if (recommended.isNotEmpty()) {
                val listText = recommended.joinToString("\n") { recipe ->
                    val title = recipe.title[lang]
                        ?.takeIf { it.isNotBlank() }
                        ?: recipe.title[AppLanguage.ENGLISH].orEmpty()
                    "• **$title** (${recipe.prepTimeMins} mins)"
                }
                return when (lang) {
                    AppLanguage.TELUGU -> "✨ మీ ప్రాధాన్యతలకు సరిపోయే వంటకాలు ఇవిగో:\n$listText\n\nవాటిలో ఏదైనా పేరు అడిగితే తయారీ విధానం చెప్తాను! 😋"
                    AppLanguage.HINDI -> "✨ आपकी पसंद के अनुसार कुछ रेसिपी:\n$listText\n\nकिसी भी डिश का नाम पूछें, मैं विधि बताऊंगा! 😋"
                    else -> "✨ Here are some recipes matching your preferences:\n$listText\n\nAsk me for the preparation steps of any dish! 😋"
                }
            }
            return when (lang) {
                AppLanguage.TELUGU -> "మీ ప్రస్తుత ఆహార ప్రాధాన్యతలకు సరిపోయే వంటకాలు దొరకలేదు. మీ ఫిల్టర్లను మార్చి ప్రయత్నించండి."
                AppLanguage.HINDI -> "आपकी मौजूदा भोजन प्राथमिकताओं से मेल खाने वाली रेसिपी नहीं मिली। अपने फ़िल्टर बदलकर देखें।"
                else -> "I couldn't find recipes matching your current preferences. Try changing your filters or adding more recipes."
            }
        }

        // 7. Helpful fallback
        val pantryHint = if (session.availableIngredients.isNotEmpty()) {
            session.availableIngredients.take(3).joinToString(", ")
        } else {
            when (lang) {
                AppLanguage.TELUGU -> "చికెన్, పనీర్, ఉల్లిపాయ, టమాటా"
                AppLanguage.HINDI -> "चिकन, पनीर, प्याज, टमाटर"
                else -> "Chicken, Paneer, Onion, Tomato"
            }
        }

        return when (lang) {
            AppLanguage.TELUGU -> "🤔 నేను మీకు వంటకాల సూచనలు, తయారీ విధానం, పదార్థాల ప్రత్యామ్నాయాలు మరియు వంట సమస్యల పరిష్కారంలో సహాయం చేయగలను!\n\nమీ దగ్గర ఉన్న పదార్థాలు: $pantryHint"
            AppLanguage.HINDI -> "🤔 मैं आपको रेसिपी सुझाव, बनाने की विधि, सामग्री के विकल्प और खाना पकाने की समस्याओं में मदद कर सकता हूं!\n\nआपकी सामग्री: $pantryHint"
            else -> "🤔 I can help with recipe suggestions, cooking instructions, ingredient substitutions and kitchen problems!\n\nIngredients available: $pantryHint"
        }
    }

    private fun formatHowToMakeSection(
        recipe: Recipe,
        lang: AppLanguage
    ): String {
        val title = recipe.title[lang]
            ?.takeIf { it.isNotBlank() }
            ?: recipe.title[AppLanguage.ENGLISH].orEmpty()

        val steps = recipe.baseSteps[lang]
            ?.takeIf { it.isNotEmpty() }
            ?: recipe.baseSteps[AppLanguage.ENGLISH].orEmpty()

        val ingredients = recipe.ingredients
            .takeIf { it.isNotEmpty() }
            ?.joinToString(", ")
            ?: when (lang) {
                AppLanguage.TELUGU -> "పదార్థాల సమాచారం అందుబాటులో లేదు."
                AppLanguage.HINDI -> "सामग्री की जानकारी उपलब्ध नहीं है।"
                else -> "Ingredient information is not available."
            }

        val formattedSteps = if (steps.isNotEmpty()) {
            steps.mapIndexed { index, step -> "${index + 1}. $step" }.joinToString("\n")
        } else {
            when (lang) {
                AppLanguage.TELUGU -> "ఈ వంటకానికి తయారీ దశలు ఇంకా అందుబాటులో లేవు."
                AppLanguage.HINDI -> "इस रेसिपी के लिए बनाने के चरण अभी उपलब्ध नहीं हैं।"
                else -> "Preparation steps are not available for this recipe yet."
            }
        }

        return when (lang) {
            AppLanguage.TELUGU ->
                "🍳 **తయారీ విధానం: $title** (${recipe.prepTimeMins} నిమిషాలు)\n\n" +
                        "🛒 **పదార్థాలు:** $ingredients\n\n" +
                        "👨‍🍳 **తయారీ దశలు:**\n$formattedSteps\n\n" +
                        "💡 ఏదైనా పదార్థం లేకపోతే దాని ప్రత్యామ్నాయం అడగండి!"

            AppLanguage.HINDI ->
                "🍳 **बनाने की विधि: $title** (${recipe.prepTimeMins} मिनट)\n\n" +
                        "🛒 **सामग्री:** $ingredients\n\n" +
                        "👨‍🍳 **बनाने के चरण:**\n$formattedSteps\n\n" +
                        "💡 किसी सामग्री का विकल्प चाहिए तो पूछें!"

            else ->
                "🍳 **How to Make: $title** (${recipe.cuisine} • ${recipe.prepTimeMins} mins)\n\n" +
                        "🛒 **Ingredients:** $ingredients\n\n" +
                        "👨‍🍳 **Preparation Steps:**\n$formattedSteps\n\n" +
                        "💡 Need an ingredient substitute? Just ask!"
        }
    }
}