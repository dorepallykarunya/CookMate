package com.cookmate.database

import android.content.Context
import android.util.Log
import com.cookmate.model.AppLanguage
import com.cookmate.model.Recipe
import org.json.JSONArray
import org.json.JSONObject
import org.json.JSONTokener

object AssetRecipeLoader {

    private const val TAG = "AssetRecipeLoader"
    private const val RECIPES_ASSET_PATH = "Recipes/recipes_localized.json"

    var cachedRecipes: List<Recipe> = emptyList()
    private var jsonLocalizedIngredientsById: Map<String, Map<AppLanguage, List<String>>> = emptyMap()

    private val ingredientTranslations: Map<String, Map<AppLanguage, String>> = mapOf(
        "onion" to mapOf(AppLanguage.TELUGU to "ఉల్లిపాయ", AppLanguage.HINDI to "प्याज"),
        "onions" to mapOf(AppLanguage.TELUGU to "ఉల్లిపాయలు", AppLanguage.HINDI to "प्याज"),
        "garlic" to mapOf(AppLanguage.TELUGU to "వెల్లుల్లి", AppLanguage.HINDI to "लहसुन"),
        "ginger" to mapOf(AppLanguage.TELUGU to "అల్లం", AppLanguage.HINDI to "अदरक"),
        "ginger-garlic" to mapOf(AppLanguage.TELUGU to "అల్లం-వెల్లుల్లి", AppLanguage.HINDI to "अदरक-लहसुन"),
        "tomato" to mapOf(AppLanguage.TELUGU to "టమాటా", AppLanguage.HINDI to "टमाटर"),
        "tomatoes" to mapOf(AppLanguage.TELUGU to "టమాటాలు", AppLanguage.HINDI to "टमाटर"),
        "green chilli" to mapOf(AppLanguage.TELUGU to "పచ్చిమిర్చి", AppLanguage.HINDI to "हरी मिर्च"),
        "green chillies" to mapOf(AppLanguage.TELUGU to "పచ్చిమిర్చి", AppLanguage.HINDI to "हरी मिर्च"),
        "chilli" to mapOf(AppLanguage.TELUGU to "మిరపకాయ", AppLanguage.HINDI to "मिर्च"),
        "chili" to mapOf(AppLanguage.TELUGU to "మిరపకాయ", AppLanguage.HINDI to "मिर्च"),
        "turmeric" to mapOf(AppLanguage.TELUGU to "పసుపు", AppLanguage.HINDI to "हल्दी"),
        "red chilli powder" to mapOf(AppLanguage.TELUGU to "కారం", AppLanguage.HINDI to "लाल मिर्च पाउडर"),
        "chilli powder" to mapOf(AppLanguage.TELUGU to "కారం", AppLanguage.HINDI to "लाल मिर्च पाउडर"),
        "garam masala" to mapOf(AppLanguage.TELUGU to "గరం మసాలా", AppLanguage.HINDI to "गरम मसाला"),
        "cumin" to mapOf(AppLanguage.TELUGU to "జీలకర్ర", AppLanguage.HINDI to "जीरा"),
        "cumin seeds" to mapOf(AppLanguage.TELUGU to "జీలకర్ర", AppLanguage.HINDI to "जीरा"),
        "coriander" to mapOf(AppLanguage.TELUGU to "ధనియాలు", AppLanguage.HINDI to "धनिया"),
        "coriander powder" to mapOf(AppLanguage.TELUGU to "ధనియాల పొడి", AppLanguage.HINDI to "धनिया पाउडर"),
        "coriander leaves" to mapOf(AppLanguage.TELUGU to "కొత్తిమీర", AppLanguage.HINDI to "हरा धनिया"),
        "mustard" to mapOf(AppLanguage.TELUGU to "ఆవాలు", AppLanguage.HINDI to "राई"),
        "mustard seeds" to mapOf(AppLanguage.TELUGU to "ఆవాలు", AppLanguage.HINDI to "सरसों के दाने"),
        "fennel" to mapOf(AppLanguage.TELUGU to "సోంపు", AppLanguage.HINDI to "सौंफ"),
        "curry leaves" to mapOf(AppLanguage.TELUGU to "కరివేపాకు", AppLanguage.HINDI to "करी पत्ता"),
        "oil" to mapOf(AppLanguage.TELUGU to "నూనె", AppLanguage.HINDI to "तेल"),
        "ghee" to mapOf(AppLanguage.TELUGU to "నెయ్యి", AppLanguage.HINDI to "घी"),
        "salt" to mapOf(AppLanguage.TELUGU to "ఉప్పు", AppLanguage.HINDI to "नमक"),
        "water" to mapOf(AppLanguage.TELUGU to "నీరు", AppLanguage.HINDI to "पानी"),
        "potato" to mapOf(AppLanguage.TELUGU to "బంగాళాదుంప", AppLanguage.HINDI to "आलू"),
        "potatoes" to mapOf(AppLanguage.TELUGU to "బంగాళాదుంపలు", AppLanguage.HINDI to "आलू"),
        "chicken" to mapOf(AppLanguage.TELUGU to "చికెన్", AppLanguage.HINDI to "चिकन"),
        "paneer" to mapOf(AppLanguage.TELUGU to "పనీర్", AppLanguage.HINDI to "पनीर"),
        "rice" to mapOf(AppLanguage.TELUGU to "బియ్యం", AppLanguage.HINDI to "चावल"),
        "lentils" to mapOf(AppLanguage.TELUGU to "పప్పు", AppLanguage.HINDI to "दाल")
    )

    private fun localizeIngredient(raw: String, language: AppLanguage): String {
        if (language == AppLanguage.ENGLISH) return raw
        val key = raw.trim().lowercase()
        ingredientTranslations[key]?.get(language)?.let { return it }

        for ((enKey, langMap) in ingredientTranslations) {
            if (enKey in key) {
                langMap[language]?.let { return it }
            }
        }
        return raw
    }

    fun localizeIngredients(ingredients: List<String>, language: AppLanguage): List<String> {
        return ingredients.map { localizeIngredient(it, language) }
    }

    fun getLocalizedIngredients(recipe: Recipe, language: AppLanguage): List<String> {
        if (language == AppLanguage.ENGLISH) return recipe.ingredients
        jsonLocalizedIngredientsById[recipe.id]?.get(language)?.takeIf { it.isNotEmpty() }?.let { return it }
        return localizeIngredients(recipe.ingredients, language)
    }

    fun localizeSingleIngredient(raw: String, language: AppLanguage): String {
        return localizeIngredient(raw, language)
    }

    fun loadAllRecipes(context: Context, forceReload: Boolean = false): List<Recipe> {
        if (!forceReload && cachedRecipes.isNotEmpty()) {
            return cachedRecipes
        }
        val assetRecipes = try {
            val jsonString = context.assets.open(RECIPES_ASSET_PATH)
                .bufferedReader(Charsets.UTF_8)
                .use { it.readText() }
            parseRecipesJson(jsonString)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to load $RECIPES_ASSET_PATH", e)
            emptyList()
        }

        val assetIds = assetRecipes.map { it.id.trim().lowercase() }.toSet()
        val uniqueSampleRecipes = SampleRecipes.list.map { sample ->
            val key = sample.id.trim().lowercase()
            if (key in assetIds) sample.copy(id = "sample_${sample.id}") else sample
        }

        val combined = (uniqueSampleRecipes + assetRecipes).distinctBy { it.id.trim().lowercase() }
        Log.d(
            TAG,
            "Loaded assetRecipes=${assetRecipes.size}, sampleRecipes=${SampleRecipes.list.size}, total=${combined.size}"
        )
        cachedRecipes = combined
        return combined
    }

    fun ensureFullSteps(
        recipe: Recipe,
        language: AppLanguage
    ): List<String> {
        val existing = recipe.baseSteps[language]
            ?: recipe.baseSteps[AppLanguage.ENGLISH].orEmpty()
        if (existing.isNotEmpty()) return existing
        val title = recipe.title[language] ?: recipe.title[AppLanguage.ENGLISH].orEmpty()
        return expandToFullRecipeSteps(
            title = title,
            cuisine = recipe.cuisine,
            prepTimeMins = recipe.prepTimeMins,
            ingredients = recipe.ingredients,
            existingSteps = existing,
            language = language
        )
    }

    private fun expandToFullRecipeSteps(
        title: String,
        cuisine: String,
        prepTimeMins: Int,
        ingredients: List<String>,
        existingSteps: List<String>,
        language: AppLanguage = AppLanguage.ENGLISH
    ): List<String> {
        if (existingSteps.isNotEmpty()) return existingSteps

        val cleanedIngs = ingredients.filter {
            !it.equals("Salt", ignoreCase = true) && !it.equals("Water", ignoreCase = true)
        }

        val rawAromatics = cleanedIngs.filter { ing ->
            val k = ing.lowercase()
            "onion" in k || "garlic" in k || "ginger" in k || "chill" in k || "tomato" in k
        }.ifEmpty { cleanedIngs.take(2) }

        val rawSpices = cleanedIngs.filter { ing ->
            val k = ing.lowercase()
            "seed" in k || "powder" in k || "masala" in k || "turmeric" in k ||
                    "cumin" in k || "coriander" in k || "fennel" in k || "mustard" in k || "leaves" in k
        }

        val rawMainItems = (cleanedIngs - rawAromatics.toSet() - rawSpices.toSet())
            .ifEmpty { cleanedIngs.takeLast(3) }

        val aromatics = rawAromatics.map { localizeIngredient(it, language) }
        val spices = rawSpices.map { localizeIngredient(it, language) }.ifEmpty {
            when (language) {
                AppLanguage.TELUGU -> listOf("పసుపు", "కారం", "గరం మసాలా")
                AppLanguage.HINDI -> listOf("हल्दी", "लाल मिर्च पाउडर", "गरम मसाला")
                else -> listOf("turmeric", "red chilli powder", "garam masala")
            }
        }
        val mainItems = rawMainItems.map { localizeIngredient(it, language) }

        val prepMins = (prepTimeMins * 0.25).toInt().coerceAtLeast(5)
        val cookMins = (prepTimeMins * 0.60).toInt().coerceAtLeast(10)

        val aromaticsStr = aromatics.joinToString(", ").ifEmpty {
            when (language) {
                AppLanguage.TELUGU -> "ఉల్లిపాయలు, అల్లం-వెల్లుల్లి, టమాటాలు"
                AppLanguage.HINDI -> "प्याज, अदरक-लहसुन, टमाटर"
                else -> "onions, ginger-garlic, tomatoes"
            }
        }
        val spicesStr = spices.joinToString(", ")
        val mainStr = mainItems.joinToString(", ").ifEmpty {
            when (language) {
                AppLanguage.TELUGU -> "ప్రధాన పదార్థాలు"
                AppLanguage.HINDI -> "मुख्य सामग्री"
                else -> "main ingredients"
            }
        }
        val topSpicesStr = spices.take(2).joinToString(", ")
        val topMainStr = mainItems.take(3).joinToString(", ").ifEmpty {
            when (language) {
                AppLanguage.TELUGU -> "ప్రధాన పదార్థాలు"
                AppLanguage.HINDI -> "मुख्य सामग्री"
                else -> "all main ingredients"
            }
        }

        val fullSteps = mutableListOf<String>()

        fullSteps.add(
            when (language) {
                AppLanguage.TELUGU -> "తయారీ ($prepMins నిమిషాలు): $aromaticsStr శుభ్రంగా కడిగి సన్నగా తరగండి. $topMainStr సిద్ధంగా ఉంచుకోండి."
                AppLanguage.HINDI -> "तैयारी ($prepMins मिनट): $aromaticsStr को धोकर बारीक काट लें। $topMainStr को मापकर तैयार रखें।"
                else -> "Preparation ($prepMins mins): Wash, peel, and finely chop $aromaticsStr. Keep $topMainStr measured and ready."
            }
        )

        fullSteps.add(
            when (language) {
                AppLanguage.TELUGU -> "పోపు: పాన్‌లో 2 టేబుల్ స్పూన్ల నూనె లేదా నెయ్యి వేడి చేసి $topSpicesStr వేసి 30 సెకన్లు వేయించండి."
                AppLanguage.HINDI -> "तड़का: कड़ाही में 2 बड़े चम्मच तेल या घी गरम करें और $topSpicesStr डालकर 30 सेकंड तक भूनें।"
                else -> "Tempering (Tadka): Heat 2 tbsp cooking oil or ghee in a heavy-bottomed pan on medium flame and crackle $topSpicesStr for 30 seconds until aromatic."
            }
        )

        fullSteps.add(
            when (language) {
                AppLanguage.TELUGU -> "వేయించడం: $aromaticsStr మరియు చిటికెడు ఉప్పు వేసి బంగారు రంగు వచ్చేవరకు 5–6 నిమిషాలు వేయించండి."
                AppLanguage.HINDI -> "मसाला भूनना: $aromaticsStr और चुटकी भर नमक डालकर सुनहरा और नरम होने तक 5–6 मिनट भूनें।"
                else -> "Sauté Aromatics: Add $aromaticsStr with a pinch of salt. Sauté on medium flame for 5–6 minutes until golden brown and soft."
            }
        )

        fullSteps.add(
            when (language) {
                AppLanguage.TELUGU -> "మసాలాలు కలపడం: మంట తగ్గించి $spicesStr వేసి నూనె పైకి తేలే వరకు 1–2 నిమిషాలు వేయించండి."
                AppLanguage.HINDI -> "मसाले मिलाना: आंच धीमी करें और $spicesStr डालकर तेल अलग होने तक 1–2 मिनट भूनें।"
                else -> "Spice Infusion: Lower the flame and stir in $spicesStr. Roast the masala for 1–2 minutes until oil begins to separate from the sides."
            }
        )

        fullSteps.add(
            when (language) {
                AppLanguage.TELUGU -> "ప్రధాన వంట ($cookMins నిమిషాలు): $mainStr వేసి మసాలా అంతా బాగా పట్టేలా కలపండి."
                AppLanguage.HINDI -> "मुख्य पकाना ($cookMins मिनट): $mainStr डालें और अच्छी तरह मिलाएं ताकि मसाला हर टुकड़े पर लग जाए।"
                else -> "Main Cooking ($cookMins mins): Add $mainStr and toss well so every piece is evenly coated in the $cuisine masala."
            }
        )

        fullSteps.add(
            when (language) {
                AppLanguage.TELUGU -> "ఉడికించడం: అవసరమైనంత నీరు పోసి మూత పెట్టి తక్కువ మంటపై మెత్తగా ఉడికే వరకు ఉంచండి."
                AppLanguage.HINDI -> "धीमी आंच पर पकाना: आवश्यकतानुसार 1/2 से 1 कप गुनगुना पानी डालें, ढक दें और नरम होने तक पकाएं।"
                else -> "Simmer & Adjust Consistency: Pour in 1/2 to 1 cup warm water as needed, cover with a lid, and simmer on low-medium flame until tender and cooked through."
            }
        )

        fullSteps.add(
            when (language) {
                AppLanguage.TELUGU -> "వడ్డించడం: ఉప్పు కారం సరిచూసి స్టవ్ ఆపి కొత్తిమీరతో అలంకరించి వేడివేడిగా $title వడ్డించండి."
                AppLanguage.HINDI -> "परोसना: नमक और मसाले जांच लें, गैस बंद करें, हरे धनिये से सजाएं और गरमागरम $title परोसें।"
                else -> "Final Taste & Garnish: Check salt and spice levels, switch off the flame, garnish with fresh coriander leaves, and serve $title hot."
            }
        )

        return fullSteps
    }

    private fun extractRecipeArray(jsonString: String): JSONArray {
        val root = JSONTokener(jsonString).nextValue()
        return when (root) {
            is JSONArray -> root
            is JSONObject -> root.optJSONArray("recipes") ?: JSONArray()
            else -> JSONArray()
        }
    }

    private fun jsonStringArray(array: JSONArray?): List<String> {
        if (array == null) return emptyList()
        return List(array.length()) { idx -> array.optString(idx, "").trim() }
            .filter { it.isNotEmpty() && it != "null" }
    }

    private fun localizedStringFromObjOrFlat(
        obj: JSONObject,
        nestedKey: String,
        langCode: String,
        flatKey: String,
        fallback: String
    ): String {
        val nestedVal = obj.optJSONObject(nestedKey)?.optString(langCode, "").orEmpty().trim()
        if (nestedVal.isNotEmpty() && nestedVal != "null") return nestedVal

        val flatVal = obj.optString(flatKey, "").trim()
        if (flatVal.isNotEmpty() && flatVal != "null") return flatVal

        return fallback
    }

    private fun stepListFromObjOrFlat(
        obj: JSONObject,
        langCode: String,
        flatKey: String
    ): List<String> {
        val nestedSteps = jsonStringArray(obj.optJSONObject("baseSteps")?.optJSONArray(langCode))
        if (nestedSteps.isNotEmpty()) return nestedSteps
        return jsonStringArray(obj.optJSONArray(flatKey))
    }

    private fun parseRecipesJson(jsonString: String): List<Recipe> {
        val result = mutableListOf<Recipe>()
        val localizedIngMap = mutableMapOf<String, Map<AppLanguage, List<String>>>()
        val array = extractRecipeArray(jsonString)

        for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            val recipeId = obj.optString("id", "json_$i")

            val enTitle = localizedStringFromObjOrFlat(obj, "title", "en", "title_en", "Recipe")
            val teTitle = localizedStringFromObjOrFlat(obj, "title", "te", "title_te", enTitle)
            val hiTitle = localizedStringFromObjOrFlat(obj, "title", "hi", "title_hi", enTitle)
            val cuisine = obj.optString("cuisine", "Telugu")
            val prepTimeMins = obj.optInt("prepTimeMins", 30)
            val ingredients = jsonStringArray(obj.optJSONArray("ingredients"))

            val locIngObj = obj.optJSONObject("localizedIngredients")
            if (locIngObj != null) {
                val perLang = mutableMapOf<AppLanguage, List<String>>()
                jsonStringArray(locIngObj.optJSONArray("en")).takeIf { it.isNotEmpty() }?.let {
                    perLang[AppLanguage.ENGLISH] = it
                }
                jsonStringArray(locIngObj.optJSONArray("te")).takeIf { it.isNotEmpty() }?.let {
                    perLang[AppLanguage.TELUGU] = it
                }
                jsonStringArray(locIngObj.optJSONArray("hi")).takeIf { it.isNotEmpty() }?.let {
                    perLang[AppLanguage.HINDI] = it
                }
                if (perLang.isNotEmpty()) {
                    localizedIngMap[recipeId] = perLang
                }
            }

            val enSteps = stepListFromObjOrFlat(obj, "en", "steps_en").ifEmpty {
                expandToFullRecipeSteps(
                    title = enTitle,
                    cuisine = cuisine,
                    prepTimeMins = prepTimeMins,
                    ingredients = ingredients,
                    existingSteps = emptyList(),
                    language = AppLanguage.ENGLISH
                )
            }

            val teSteps = stepListFromObjOrFlat(obj, "te", "steps_te").ifEmpty {
                enSteps.takeIf { it.isNotEmpty() } ?: expandToFullRecipeSteps(
                    title = teTitle,
                    cuisine = cuisine,
                    prepTimeMins = prepTimeMins,
                    ingredients = ingredients,
                    existingSteps = emptyList(),
                    language = AppLanguage.TELUGU
                )
            }

            val hiSteps = stepListFromObjOrFlat(obj, "hi", "steps_hi").ifEmpty {
                enSteps.takeIf { it.isNotEmpty() } ?: expandToFullRecipeSteps(
                    title = hiTitle,
                    cuisine = cuisine,
                    prepTimeMins = prepTimeMins,
                    ingredients = ingredients,
                    existingSteps = emptyList(),
                    language = AppLanguage.HINDI
                )
            }

            result.add(
                Recipe(
                    id = recipeId,
                    title = mapOf(
                        AppLanguage.ENGLISH to enTitle,
                        AppLanguage.TELUGU to teTitle,
                        AppLanguage.HINDI to hiTitle
                    ),
                    cuisine = cuisine,
                    region = obj.optString("region", "").takeIf { it.isNotBlank() && it != "null" },
                    isVeg = obj.optBoolean("isVeg", true),
                    mealType = obj.optString("mealType", "Lunch"),
                    foodType = obj.optString("foodType", "Regular"),
                    category = obj.optString("category", "Curries"),
                    prepTimeMins = prepTimeMins,
                    rating = obj.optDouble("rating", 4.6),
                    baseSpice = obj.optString("baseSpice", "Medium"),
                    ingredients = ingredients,
                    allergens = jsonStringArray(obj.optJSONArray("allergens")),
                    baseSteps = mapOf(
                        AppLanguage.ENGLISH to enSteps,
                        AppLanguage.TELUGU to teSteps,
                        AppLanguage.HINDI to hiSteps
                    )
                )
            )
        }

        jsonLocalizedIngredientsById = localizedIngMap
        return result
    }
}