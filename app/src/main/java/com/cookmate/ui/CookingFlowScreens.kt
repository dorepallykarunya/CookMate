package com.cookmate.ui

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.cookmate.ai.RecommendationEngine
import com.cookmate.ai.VoiceAssistant
import com.cookmate.database.AssetRecipeLoader
import com.cookmate.database.AssetSubstitutionLoader
import com.cookmate.database.FavoritesStorage
import com.cookmate.database.SampleRecipes
import com.cookmate.model.AppLanguage
import com.cookmate.model.Recipe
import com.cookmate.model.UserSessionState
import com.cookmate.ui.theme.*
import com.cookmate.utils.LocalizationHelper

private data class LocalizedSwapTip(
    val en: String,
    val te: String,
    val hi: String
)

private fun getSubstitutionTip(
    ingredient: String,
    language: AppLanguage = AppLanguage.ENGLISH,
    context: Context? = null
): String {
    if (context != null) {
        AssetSubstitutionLoader.findTip(context, ingredient, language)?.let { return it }
    }
    val key = ingredient.lowercase()

    val tip = when {
        // Vegetables & Aromatics
        "tomato" in key || "టమాటా" in key || "టమోటా" in key || "टमाटर" in key -> LocalizedSwapTip(
            en = "Swap with Tamarind pulp, Curd (yogurt), or Amchur powder for tanginess",
            te = "పులుపు కోసం చింతపండు గుజ్జు, పెరుగు లేదా ఆమ్చూర్ పొడి వాడండి",
            hi = "खटास के लिए इमली का गूदा, दही या अमचूर पाउडर का उपयोग करें"
        )
        "onion" in key || "ఉల్లిపాయ" in key || "प्याज" in key -> LocalizedSwapTip(
            en = "Swap with Shallots, Spring onion whites, or Hing (asafoetida) + Cabbage",
            te = "చిన్న ఉల్లిపాయలు, ఉల్లికాడలు లేదా ఇంగువ + క్యాబేజీ వాడండి",
            hi = "छोटे प्याज, हरे प्याज का सफेद हिस्सा या हींग + पत्तागोभी का उपयोग करें"
        )
        "garlic" in key || "వెల్లుల్లి" in key || "लहसुन" in key -> LocalizedSwapTip(
            en = "Swap with Hing (asafoetida) or Garlic powder",
            te = "ఇంగువ లేదా వెల్లుల్లి పొడి వాడండి",
            hi = "हींग या लहसुन पाउडर का उपयोग करें"
        )
        "ginger" in key || "అల్లం" in key || "अदरक" in key -> LocalizedSwapTip(
            en = "Swap with Dry ginger powder (Sonth) or Galangal",
            te = "శొంఠి పొడి వాడండి",
            hi = "सोंठ पाउडर का उपयोग करें"
        )
        "potato" in key || "బంగాళాదుంప" in key || "आलू" in key -> LocalizedSwapTip(
            en = "Swap with Sweet potato, Raw banana, or Yam (Suran)",
            te = "చిలగడదుంప, పచ్చి అరటికాయ లేదా కందగడ్డ వాడండి",
            hi = "शकरकंद, कच्चा केला या सूरन का उपयोग करें"
        )
        "capsicum" in key || "bell pepper" in key -> LocalizedSwapTip(
            en = "Swap with French beans, Zucchini, or Cabbage",
            te = "బీన్స్ లేదా క్యాబేజీ వాడండి",
            hi = "बीन्स या पत्तागोभी का उपयोग करें"
        )
        "carrot" in key -> LocalizedSwapTip(
            en = "Swap with Pumpkin, Beetroot, or Sweet potato",
            te = "గుమ్మడికాయ లేదా చిలగడదుంప వాడండి",
            hi = "कद्दू या शकरकंद का उपयोग करें"
        )
        "spinach" in key || "palak" in key || "పాలకూర" in key || "पालक" in key -> LocalizedSwapTip(
            en = "Swap with Methi (fenugreek) leaves, Amaranth (Thotakura), or Kale",
            te = "మెంతికూర లేదా తోటకూర వాడండి",
            hi = "मेथी के पत्ते या चौलाई का साग उपयोग करें"
        )
        "gongura" in key || "sorrel" in key || "గోంగూర" in key -> LocalizedSwapTip(
            en = "Swap with Tamarind paste + fresh Spinach leaves",
            te = "చింతపండు గుజ్జు + తాజా పాలకూర ఆకులు వాడండి",
            hi = "इमली का पेस्ट + ताज़ा पालक के पत्ते उपयोग करें"
        )
        "green chill" in key || "పచ్చిమిర్చి" in key || "हरी मिर्च" in key -> LocalizedSwapTip(
            en = "Swap with Red chilli powder, Black pepper, or Jalapeno",
            te = "కారం పొడి లేదా మిరియాల పొడి వాడండి",
            hi = "लाल मिर्च पाउडर या काली मिर्च का उपयोग करें"
        )

        // Whole & Ground Indian Spices
        "fennel" in key || "saunf" in key || "సోంపు" in key || "सौंफ" in key -> LocalizedSwapTip(
            en = "Swap with Cumin seeds (Jeera) + Ajwain or Anise",
            te = "జీలకర్ర లేదా వాము వాడండి",
            hi = "जीरा या अजवाइन का उपयोग करें"
        )
        "coriander" in key || "dhania" in key || "ధనియాలు" in key || "धनिया" in key -> LocalizedSwapTip(
            en = "Swap with Cumin powder + Garam masala (or fresh Parsley/Mint for leaves)",
            te = "జీలకర్ర పొడి + గరం మసాలా (లేదా ఆకుల కోసం పుదీనా/కొత్తిమీర) వాడండి",
            hi = "जीरा पाउडर + गरम मसाला (या पत्तों के लिए पुदीना) का उपयोग करें"
        )
        "cumin" in key || "jeera" in key || "జీలకర్ర" in key || "जीरा" in key -> LocalizedSwapTip(
            en = "Swap with Caraway seeds (Shahi jeera) or Coriander powder",
            te = "షాహీ జీరా లేదా ధనియాల పొడి వాడండి",
            hi = "शाही जीरा या धनिया पाउडर का उपयोग करें"
        )
        "mustard" in key || "rai" in key || "ఆవాలు" in key || "राई" in key -> LocalizedSwapTip(
            en = "Swap with Cumin seeds (Jeera) or Sesame seeds for tempering",
            te = "పోపు కోసం జీలకర్ర లేదా నువ్వులు వాడండి",
            hi = "तड़के के लिए जीरा या तिल का उपयोग करें"
        )
        "fenugreek" in key || "methi" in key -> LocalizedSwapTip(
            en = "Swap with Mustard seeds (for tempering) or Celery leaves",
            te = "పోపు కోసం ఆవాలు లేదా మెంతులు వాడండి",
            hi = "तड़के के लिए राई या मेथी का उपयोग करें"
        )
        "cardamom" in key || "elaichi" in key -> LocalizedSwapTip(
            en = "Swap with Cinnamon + Nutmeg",
            te = "దాల్చినచెక్క + జాజికాయ వాడండి",
            hi = "दालचीनी + जायफल का उपयोग करें"
        )
        "cinnamon" in key || "dalchini" in key -> LocalizedSwapTip(
            en = "Swap with Cloves + Cardamom powder",
            te = "లవంగాలు + యాలకుల పొడి వాడండి",
            hi = "लौंग + इलायची पाउडर का उपयोग करें"
        )
        "clove" in key || "laung" in key -> LocalizedSwapTip(
            en = "Swap with Allspice or Cinnamon + Black pepper",
            te = "దాల్చినచెక్క లేదా మిరియాలు వాడండి",
            hi = "दालचीनी या काली मिर्च का उपयोग करें"
        )
        "turmeric" in key || "haldi" in key || "పసుపు" in key || "हल्दी" in key -> LocalizedSwapTip(
            en = "Swap with Saffron strands or Curry powder",
            te = "కుంకుమపువ్వు లేదా కర్రీ పౌడర్ వాడండి",
            hi = "केसर के धागे या करी पाउडर का उपयोग करें"
        )
        "red chill" in key || "paprika" in key || "కారం" in key -> LocalizedSwapTip(
            en = "Swap with Crushed black pepper or Slit green chillies",
            te = "మిరియాల పొడి లేదా పచ్చిమిర్చి వాడండి",
            hi = "काली मिर्च या हरी मिर्च का उपयोग करें"
        )
        "garam masala" in key || "గరం మసాలా" in key || "गरम मसाला" in key -> LocalizedSwapTip(
            en = "Swap with Curry powder or Cumin + Coriander + Black pepper",
            te = "జీలకర్ర + ధనియాలు + మిరియాల పొడి కలిపి వాడండి",
            hi = "जीरा + धनिया + काली मिर्च पाउडर मिलाकर उपयोग करें"
        )
        "tamarind" in key || "imli" in key || "చింతపండు" in key -> LocalizedSwapTip(
            en = "Swap with Lemon juice, Amchur (dry mango powder), or Kokum",
            te = "నిమ్మరసం లేదా ఆమ్చూర్ పొడి వాడండి",
            hi = "नींबू का रस या अमचूर पाउडर का उपयोग करें"
        )
        "curry leaves" in key || "kadi patta" in key || "కరివేపాకు" in key -> LocalizedSwapTip(
            en = "Swap with Bay leaf (Tej patta) or Basil leaves",
            te = "బిర్యానీ ఆకు లేదా తులసి ఆకులు వాడండి",
            hi = "तेज पत्ता या तुलसी के पत्ते उपयोग करें"
        )
        "asafoetida" in key || "hing" in key -> LocalizedSwapTip(
            en = "Swap with Finely minced garlic or Onion powder",
            te = "వెల్లుల్లి లేదా ఉల్లిపాయ పొడి వాడండి",
            hi = "लहसुन या प्याज पाउडर का उपयोग करें"
        )

        // Oils & Fats
        "sesame" in key || "gingelly" in key -> LocalizedSwapTip(
            en = "Swap with Sunflower oil, Groundnut oil, or Olive oil",
            te = "సన్‌ఫ్లవర్ నూనె లేదా వేరుశనగ నూనె వాడండి",
            hi = "सूरजमुखी या मूंगफली तेल का उपयोग करें"
        )
        "coconut oil" in key -> LocalizedSwapTip(
            en = "Swap with Ghee, Olive oil, or Neutral vegetable oil",
            te = "నెయ్యి లేదా వంట నూనె వాడండి",
            hi = "घी या खाना पकाने के तेल का उपयोग करें"
        )
        "mustard oil" in key -> LocalizedSwapTip(
            en = "Swap with Olive oil + Mustard powder",
            te = "వంట నూనె + ఆవాల పొడి వాడండి",
            hi = "खाना पकाने का तेल + राई पाउडर उपयोग करें"
        )
        "butter" in key || "ghee" in key || "నెయ్యి" in key || "घी" in key -> LocalizedSwapTip(
            en = "Swap with Olive oil, Coconut oil, or Sunflower oil",
            te = "ఆలివ్ నూనె, కొబ్బరి నూనె లేదా సన్‌ఫ్లవర్ నూనె వాడండి",
            hi = "जैतून, नारियल या सूरजमुखी तेल का उपयोग करें"
        )
        "oil" in key || "నూనె" in key || "तेल" in key -> LocalizedSwapTip(
            en = "Use any available cooking oil (Sunflower, Groundnut, or Olive oil)",
            te = "ఇంట్లో ఉన్న ఏదైనా వంట నూనె (వేరుశనగ లేదా సన్‌ఫ్లవర్ నూనె) వాడండి",
            hi = "घर में उपलब्ध कोई भी खाना पकाने का तेल उपयोग करें"
        )

        // Dairy & Proteins
        "paneer" in key || "పనీర్" in key || "पनीर" in key -> LocalizedSwapTip(
            en = "Swap with Firm Tofu, Halloumi, or Boiled potato cubes",
            te = "టోఫు లేదా ఉడికించిన బంగాళాదుంప ముక్కలు వాడండి",
            hi = "टोफू या उबले आलू के टुकड़ों का उपयोग करें"
        )
        "curd" in key || "yogurt" in key || "పెరుగు" in key || "दही" in key -> LocalizedSwapTip(
            en = "Swap with Buttermilk, Sour cream, or Lemon juice + warm milk",
            te = "మజ్జిగ లేదా గోరువెచ్చని పాలలో కొద్దిగా నిమ్మరసం కలిపి వాడండి",
            hi = "छाछ या गुनगुने दूध में थोड़ा नींबू का रस मिलाकर उपयोग करें"
        )
        "milk" in key || "cream" in key || "పాలు" in key || "दूध" in key -> LocalizedSwapTip(
            en = "Swap with Coconut milk, Cashew paste, or Almond milk",
            te = "కొబ్బరి పాలు లేదా జీడిపప్పు పేస్ట్ వాడండి",
            hi = "नारियल का दूध या काजू का पेस्ट उपयोग करें"
        )
        "chicken" in key || "చికెన్" in key || "चिकन" in key -> LocalizedSwapTip(
            en = "Swap with Soya chunks (Meal maker), Paneer, or Button mushrooms",
            te = "సోయా చంక్స్, పనీర్ లేదా మష్రూమ్స్ వాడండి",
            hi = "सोया चंक्स, पनीर या मशरूम का उपयोग करें"
        )
        "mutton" in key || "lamb" in key || "మటన్" in key || "मटन" in key -> LocalizedSwapTip(
            en = "Swap with Jackfruit (Kathal), Soya chunks, or Chicken",
            te = "పనసకాయ ముక్కలు, సోయా చంక్స్ లేదా చికెన్ వాడండి",
            hi = "कटहल, सोया चंक्स या चिकन का उपयोग करें"
        )
        "fish" in key || "prawn" in key || "చేప" in key || "मछली" in key -> LocalizedSwapTip(
            en = "Swap with Paneer cubes, Tofu, or Baby corn",
            te = "పనీర్ ముక్కలు, టోఫు లేదా బేబీ కార్న్ వాడండి",
            hi = "पनीर, टोफू या बेबी कॉर्न का उपयोग करें"
        )
        "egg" in key || "గుడ్డు" in key || "अंडा" in key -> LocalizedSwapTip(
            en = "Swap with Mashed banana, Curd, or Flaxseed gel",
            te = "మెత్తగా చేసిన అరటిపండు లేదా పెరుగు వాడండి",
            hi = "मसला हुआ केला या दही का उपयोग करें"
        )

        // Nuts, Dals & Staples
        "peanut" in key || "groundnut" in key -> LocalizedSwapTip(
            en = "Swap with Roasted chana dal (Putnalu), Cashews, or Sunflower seeds",
            te = "వేపుడు శనగపప్పు (పుట్నాలు) లేదా జీడిపప్పు వాడండి",
            hi = "भुनी चना दाल या काजू का उपयोग करें"
        )
        "cashew" in key || "kaju" in key -> LocalizedSwapTip(
            en = "Swap with Blanched almonds, Melon seeds (Magaz), or Poppy seeds",
            te = "బాదం లేదా పుచ్చగింజలు వాడండి",
            hi = "बादाम या खरबूजे के बीज का उपयोग करें"
        )
        "coconut" in key -> LocalizedSwapTip(
            en = "Swap with Cashew paste, Almond meal, or Thick milk/cream",
            te = "జీడిపప్పు పేస్ట్ లేదా చిక్కటి పాలు వాడండి",
            hi = "काजू का पेस्ट या गाढ़ा दूध उपयोग करें"
        )
        "besan" in key || "gram flour" in key -> LocalizedSwapTip(
            en = "Swap with Rice flour + Cornflour or Chickpea flour",
            te = "బియ్యం పిండి + మొక్కజొన్న పిండి వాడండి",
            hi = "चावल का आटा + कॉर्नफ्लोर उपयोग करें"
        )
        "rice" in key || "బియ్యం" in key || "चावल" in key -> LocalizedSwapTip(
            en = "Swap with Quinoa, Broken wheat (Dalia), or Millets (Foxtail/Little millet)",
            te = "కొర్రలు, సామలు లేదా గోధుమ రవ్వ వాడండి",
            hi = "दलिया, बाजरा या क्विनोआ का उपयोग करें"
        )
        "salt" in key || "ఉప్పు" in key || "नमक" in key -> LocalizedSwapTip(
            en = "Use regular table salt, rock salt (Sendha namak), or black salt",
            te = "సాధారణ ఉప్పు, సైంధవ లవణం లేదా నల్ల ఉప్పు వాడండి",
            hi = "साधारण नमक, सेंधा नमक या काला नमक उपयोग करें"
        )
        else -> LocalizedSwapTip(
            en = "Replace with a similar ingredient from your pantry or omit if optional for the dish",
            te = "మీ వంటగదిలో ఉన్న అలాంటి మరో పదార్థాన్ని వాడండి లేదా అది తప్పనిసరి కాకపోతే వదిలేయండి",
            hi = "अपनी रसोई की मिलती-जुलती सामग्री का उपयोग करें या वैकल्पिक होने पर छोड़ दें"
        )
    }

    return when (language) {
        AppLanguage.TELUGU -> tip.te
        AppLanguage.HINDI -> tip.hi
        else -> tip.en
    }
}

private data class ChatBubbleMessage(
    val sender: String,
    val text: String,
    val youtubeSearchQuery: String? = null,
    val candidateRecipes: List<Recipe> = emptyList()
)

private data class ChefReplyResult(
    val text: String,
    val activeRecipe: Recipe? = null,
    val youtubeSearchQuery: String? = null,
    val candidateRecipes: List<Recipe> = emptyList()
)

private data class HealthGoalOption(
    val key: String,
    val title: Map<AppLanguage, String>,
    val description: Map<AppLanguage, String>
)

private data class HealthGoalFilter(
    val label: String,
    val predicate: (Recipe) -> Boolean
)

private fun sanitizeSpeechText(text: String): String {
    return text
        .replace(Regex("""[🍳🛒👩‍🍳🔄🧺⏱️🍽️🌶️🧂😔📺▶🍲⭐]"""), " ")
        .replace(Regex("""\s+"""), " ")
        .trim()
}

private fun translateStepOrFallback(step: String, language: AppLanguage): String {
    if (language == AppLanguage.ENGLISH) return step

    val hasIndicScript = step.any { ch ->
        ch.code in 0x0900..0x097F || ch.code in 0x0C00..0x0C7F
    }
    if (hasIndicScript) return step

    var translated = step
    val replacements = when (language) {
        AppLanguage.TELUGU -> listOf(
            Regex("""(?i)\bheat\b""") to "వేడి చేయండి",
            Regex("""(?i)\boil\b""") to "నూనె",
            Regex("""(?i)\bghee\b""") to "నెయ్యి",
            Regex("""(?i)\badd\b""") to "వేసి",
            Regex("""(?i)\bstir\b""") to "కలపండి",
            Regex("""(?i)\bmix\b""") to "కలపండి",
            Regex("""(?i)\bsimmer\b""") to "తక్కువ మంటపై ఉడికించండి",
            Regex("""(?i)\bboil\b""") to "మరగబెట్టండి",
            Regex("""(?i)\bchop\b|\bdice\b""") to "తరుక్కోండి",
            Regex("""(?i)\bonion\b|\bonions\b""") to "ఉల్లిపాయ",
            Regex("""(?i)\btomato\b|\btomatoes\b""") to "టమాటా",
            Regex("""(?i)\bgarlic\b""") to "వెల్లుల్లి",
            Regex("""(?i)\bginger\b""") to "అల్లం",
            Regex("""(?i)\bsalt\b""") to "ఉప్పు",
            Regex("""(?i)\bwater\b""") to "నీరు",
            Regex("""(?i)\bserve\s*hot\b""") to "వేడిగా వడ్డించండి",
            Regex("""(?i)\bserve\b""") to "వడ్డించండి",
            Regex("""(?i)\bminutes?\b|\bmins?\b""") to "నిమిషాలు"
        )
        AppLanguage.HINDI -> listOf(
            Regex("""(?i)\bheat\b""") to "गर्म करें",
            Regex("""(?i)\boil\b""") to "तेल",
            Regex("""(?i)\bghee\b""") to "घी",
            Regex("""(?i)\badd\b""") to "डालें",
            Regex("""(?i)\bstir\b""") to "चलाएं",
            Regex("""(?i)\bmix\b""") to "मिलाएं",
            Regex("""(?i)\bsimmer\b""") to "धीमी आंच पर पकाएं",
            Regex("""(?i)\bboil\b""") to "उबालें",
            Regex("""(?i)\bchop\b|\bdice\b""") to "काट लें",
            Regex("""(?i)\bonion\b|\bonions\b""") to "प्याज",
            Regex("""(?i)\btomato\b|\btomatoes\b""") to "टमाटर",
            Regex("""(?i)\bgarlic\b""") to "लहसुन",
            Regex("""(?i)\bginger\b""") to "अदरक",
            Regex("""(?i)\bsalt\b""") to "नमक",
            Regex("""(?i)\bwater\b""") to "पानी",
            Regex("""(?i)\bserve\s*hot\b""") to "गरमागरम परोसें",
            Regex("""(?i)\bserve\b""") to "परोसें",
            Regex("""(?i)\bminutes?\b|\bmins?\b""") to "मिनट"
        )
        else -> emptyList()
    }

    for ((pattern, replacement) in replacements) {
        translated = translated.replace(pattern, replacement)
    }

    return translated
}

private fun formatDatabaseHowToMake(recipe: Recipe, language: AppLanguage): String {
    val title = recipe.title[language].orEmpty().ifBlank { recipe.title[AppLanguage.ENGLISH].orEmpty() }
    val steps = AssetRecipeLoader.ensureFullSteps(recipe, language)
    val numberedSteps = steps.mapIndexed { idx, step ->
        "${idx + 1}. ${translateStepOrFallback(step, language)}"
    }.joinToString("\n")
    val localizedIngs = AssetRecipeLoader.getLocalizedIngredients(recipe, language)
    val ingText = if (localizedIngs.isNotEmpty()) {
        localizedIngs.joinToString(", ")
    } else {
        when (language) {
            AppLanguage.TELUGU -> "రెసిపీ కార్డ్‌లో చూడండి"
            AppLanguage.HINDI -> "रेसिपी कार्ड पर देखें"
            else -> "Listed on recipe card"
        }
    }

    val minsLabel = when (language) {
        AppLanguage.TELUGU -> "నిమిషాలు"
        AppLanguage.HINDI -> "मिनट"
        else -> "mins"
    }

    return when (language) {
        AppLanguage.TELUGU -> "🍳 ఎలా చేయాలి: $title (${recipe.prepTimeMins} $minsLabel)\n" +
                "🛒 పదార్థాలు: $ingText\n\n" +
                "👩‍🍳 తయారీ దశలు:\n$numberedSteps\n\n" +
                "🔄 పదార్థం లేకపోతే '🔄 ప్రత్యామ్నాయాలు' నొక్కి ప్రత్యామ్నాయం అడగండి."
        AppLanguage.HINDI -> "🍳 कैसे बनाएं: $title (${recipe.prepTimeMins} $minsLabel)\n" +
                "🛒 सामग्री: $ingText\n\n" +
                "👩‍🍳 बनाने के चरण:\n$numberedSteps\n\n" +
                "🔄 सामग्री न हो तो '🔄 विकल्प' से विकल्प पूछें।"
        else -> "🍳 How to Make: $title (${recipe.cuisine} • ${recipe.prepTimeMins} $minsLabel)\n" +
                "🛒 Ingredients: $ingText\n\n" +
                "👩‍🍳 How to Make Steps:\n$numberedSteps\n\n" +
                "🔄 Missing an ingredient? Tap '🔄 Substitutions' above for a swap."
    }
}

private fun isRecipeSafeForSession(recipe: Recipe, session: UserSessionState): Boolean {
    val allergySafe = recipe.allergens.none { allergen ->
        session.allergies.any { it.equals(allergen, ignoreCase = true) }
    }
    val dietSafe = when (session.dietFilter) {
        "Veg" -> recipe.isVeg
        "Non-Veg" -> !recipe.isVeg
        else -> true
    }
    return allergySafe && dietSafe
}

private fun normalizeCulinaryTokens(text: String): List<String> {
    val stopWords = setOf(
        // English
        "how", "to", "make", "cook", "prepare", "recipe", "recipes",
        "for", "a", "an", "the", "please", "tell", "me", "give",
        "what", "is", "can", "i", "with", "dish", "dishes",
        "show", "some", "best", "suggest", "recommend", "recommendations",
        "ela", "cheyali", "kaise", "banaye", "banao",
        "quick", "easy", "fast", "minutes", "minute",
        "veg", "non", "vegetarian", "nonveg",

        // Telugu
        "ఎలా", "చేయాలి", "వండాలి", "తయారు", "వంటకం", "వంటకాలు",
        "సూచించు", "చెప్పండి", "చూపించు", "త్వరగా", "అయ్యే",
        "వెజ్", "నాన్", "నాన్వెజ్", "నాన్-వెజ్", "ఏదైనా", "నాకు",

        // Hindi
        "कैसे", "बनाएं", "बनाए", "बनाओ", "पकाएं", "रेसिपी",
        "बताएं", "बताओ", "दिखाएं", "सुझाएं", "झटपट", "आसान",
        "वेज", "नॉन", "नॉनवेज", "नॉन-वेज", "कोई", "मुझे", "विधि"
    )

    val aliases = mapOf(
        // Dish spelling variants
        "biriyani" to "biryani",
        "biryani" to "biryani",
        "బిర్యానీ" to "biryani",
        "బిరియానీ" to "biryani",
        "बिरयानी" to "biryani",

        // English variations
        "noodle" to "noodles",
        "chickens" to "chicken",
        "prawns" to "prawn",
        "shrimp" to "prawn",
        "eggs" to "egg",
        "potatoes" to "potato",
        "tomatoes" to "tomato",

        // Telugu
        "కోడి" to "chicken",
        "చికెన్" to "chicken",
        "కోడి మాంసం" to "chicken",
        "మటన్" to "mutton",
        "చేప" to "fish",
        "చేపలు" to "fish",
        "రొయ్యలు" to "prawn",
        "గుడ్డు" to "egg",
        "గుడ్లు" to "egg",
        "నూడుల్స్" to "noodles",
        "నూడిల్" to "noodles",
        "అన్నం" to "rice",
        "బియ్యం" to "rice",
        "పనీర్" to "paneer",
        "పెరుగు" to "curd",
        "టమాటా" to "tomato",
        "టమోటా" to "tomato",
        "ఉల్లిపాయ" to "onion",
        "బంగాళాదుంప" to "potato",
        "పాలకూర" to "spinach",
        "బెండకాయ" to "okra",
        "వంకాయ" to "brinjal",
        "గోంగూర" to "gongura",

        // Hindi
        "चिकन" to "chicken",
        "मुर्गा" to "chicken",
        "मटन" to "mutton",
        "मछली" to "fish",
        "झींगा" to "prawn",
        "अंडा" to "egg",
        "अंडे" to "egg",
        "नूडल" to "noodles",
        "नूडल्स" to "noodles",
        "चावल" to "rice",
        "पनीर" to "paneer",
        "दही" to "curd",
        "टमाटर" to "tomato",
        "प्याज" to "onion",
        "आलू" to "potato",
        "पालक" to "spinach",
        "भिंडी" to "okra",
        "बैंगन" to "brinjal",

        // Common transliterations
        "kodi" to "chicken",
        "murgh" to "chicken",
        "murgi" to "chicken",
        "anda" to "egg",
        "guddu" to "egg",
        "perugu" to "curd",
        "dahi" to "curd",
        "aloo" to "potato",
        "bangaladumpa" to "potato",
        "ullipaya" to "onion",
        "pyaz" to "onion",
        "palakura" to "spinach",
        "palak" to "spinach",
        "bendakaya" to "okra",
        "vankaya" to "brinjal",
        "baingan" to "brinjal",
        "imli" to "tamarind",
        "cintapandu" to "tamarind",
        "chintapandu" to "tamarind",
        "puliyogare" to "pulihora"
    )

    val normalized = text
        .lowercase()
        .replace(Regex("""[^\p{L}\p{N}\s]"""), " ")
        .replace(Regex("""\s+"""), " ")
        .trim()

    return normalized
        .split(Regex("""\s+"""))
        .filter { it.isNotBlank() && it !in stopWords }
        .map { token -> aliases[token] ?: token }
        .distinct()
}

private fun detectCuisineFilter(q: String): String? {
    return when {
        "telugu" in q || "తెలుగు" in q || "तेलुगु" in q -> "Telugu"
        "chinese" in q || "చైనీస్" in q || "चीनी" in q -> "Chinese"
        "north indian" in q || "ఉత్తర భారతీయ" in q || "उत्तर भारतीय" in q -> "North Indian"
        "tamil" in q || "తమిళ" in q || "तमिल" in q -> "Tamil Nadu"
        "maharashtra" in q || "మహారాష్ట్ర" in q || "महाराष्ट्र" in q -> "Maharashtra"
        "continental" in q -> "Continental"
        "international" in q -> "International"
        "street food" in q -> "Street Food"
        else -> null
    }
}

private fun detectHealthGoalFilter(q: String): HealthGoalFilter? {
    val sugarOrSweetWords = setOf(
        "sugar", "jaggery", "honey", "condensed milk", "khoya", "mawa"
    )
    val heavyOrFriedWords = setOf(
        "mutton", "beef", "pork", "cream", "butter", "ghee", "dalda"
    )
    val highProteinWords = setOf(
        "chicken", "egg", "fish", "prawn", "mutton", "paneer", "tofu",
        "soya", "soya chunks", "dal", "chana dal", "moong dal", "urad dal",
        "toor dal", "chickpea", "rajma", "lentil", "curd", "milk", "peanut"
    )

    val predicates = mutableListOf<(Recipe) -> Boolean>()
    val labels = mutableListOf<String>()

    fun matchesSingleGoal(goalText: String): HealthGoalFilter? {
        return when {
            "diabet" in goalText || "sugar" in goalText || "మధుమేహం" in goalText || "డయాబెటిక్" in goalText || "मधुमेह" in goalText || "डायबिटीज" in goalText -> {
                HealthGoalFilter("Diabetic Friendly") { recipe ->
                    val ingText = recipe.ingredients.joinToString(" ").lowercase()
                    val hasSugar = sugarOrSweetWords.any { ingText.contains(it) }
                    val isSweet = recipe.category.equals("Sweets", ignoreCase = true) ||
                            recipe.mealType.equals("Dessert", ignoreCase = true)
                    !hasSugar && !isSweet
                }
            }

            "weight loss" in goalText || "low carb" in goalText || "బరువు తగ్గ" in goalText || "वजन घटा" in goalText -> {
                HealthGoalFilter("Weight Loss") { recipe ->
                    val ingText = recipe.ingredients.joinToString(" ").lowercase()
                    val stepsText = recipe.baseSteps.values.flatten().joinToString(" ").lowercase()
                    val hasSugar = setOf("sugar", "jaggery", "condensed milk").any { ingText.contains(it) }
                    val isDeepFried = "deep fry" in stepsText || "deep-fry" in stepsText
                    !recipe.foodType.equals("Heavy Food", ignoreCase = true) && !hasSugar && !isDeepFried
                }
            }

            "heart" in goalText || "cholesterol" in goalText || "bp" in goalText || "గుండె" in goalText || "हृदय" in goalText -> {
                HealthGoalFilter("Heart Healthy") { recipe ->
                    val ingText = recipe.ingredients.joinToString(" ").lowercase()
                    val stepsText = recipe.baseSteps.values.flatten().joinToString(" ").lowercase()
                    val hasRichFat = heavyOrFriedWords.any { ingText.contains(it) }
                    val isDeepFried = "deep fry" in stepsText || "deep-fry" in stepsText
                    !hasRichFat && !isDeepFried
                }
            }

            "high protein" in goalText || "protein" in goalText || "ప్రోటీన్" in goalText || "प्रोटीन" in goalText -> {
                HealthGoalFilter("High Protein") { recipe ->
                    val ingText = recipe.ingredients.joinToString(" ").lowercase()
                    highProteinWords.any { ingText.contains(it) }
                }
            }

            "kid" in goalText || "children" in goalText || "పిల్లల" in goalText || "बच्च" in goalText -> {
                HealthGoalFilter("Kid Friendly") { recipe ->
                    !recipe.baseSpice.equals("Spicy", ignoreCase = true)
                }
            }

            else -> null
        }
    }

    q.split(",").map { it.trim() }.filter { it.isNotEmpty() }.forEach { part ->
        matchesSingleGoal(part)?.let { match ->
            if (match.label !in labels) {
                labels.add(match.label)
                predicates.add(match.predicate)
            }
        }
    }

    if (predicates.isEmpty()) {
        matchesSingleGoal(q)?.let { match ->
            labels.add(match.label)
            predicates.add(match.predicate)
        }
    }

    if (predicates.isEmpty()) return null

    return HealthGoalFilter(labels.joinToString(" + ")) { recipe ->
        predicates.all { pred -> pred(recipe) }
    }
}

private fun generateConversationalChefReply(
    query: String,
    language: AppLanguage,
    recipes: List<Recipe>,
    lastDiscussedRecipe: Recipe?,
    isSwapMode: Boolean,
    session: UserSessionState = UserSessionState(language = language),
    context: Context? = null
): ChefReplyResult {
    val activeLang = language
    val q = query.trim().lowercase()
    val safeRecipes = recipes.filter { isRecipeSafeForSession(it, session) }

    // 1. SUBSTITUTION MODE OR EXPLICIT SWAP REQUEST
    val explicitSwapPhrase = "substitut" in q || "instead of" in q || "replace " in q ||
            "don't have" in q || "dont have" in q || "out of " in q || "alternative" in q ||
            "లేకపోతే" in q || "బదులుగా" in q || "बदले" in q || "जगह" in q

    if (isSwapMode || explicitSwapPhrase) {
        val cleanedIngredient = q
            .replace("what can i use instead of", "")
            .replace("what can i use", "")
            .replace("can i use instead of", "")
            .replace("can i use", "")
            .replace("substitute for", "")
            .replace("substitute", "")
            .replace("instead of", "")
            .replace("replace", "")
            .replace("i don't have", "")
            .replace("i dont have", "")
            .replace("don't have", "")
            .replace("dont have", "")
            .replace("out of", "")
            .replace("alternative for", "")
            .replace("please", "")
            .replace("no ", "")
            .replace(Regex("""\s+"""), " ")
            .trim()

        if (cleanedIngredient.isNotBlank()) {
            val localizedIng = AssetRecipeLoader.localizeIngredients(listOf(cleanedIngredient), activeLang).first()
            val tip = getSubstitutionTip(cleanedIngredient, activeLang, context)
            val recipeContext = lastDiscussedRecipe?.let { r ->
                val t = r.title[activeLang] ?: r.title[AppLanguage.ENGLISH].orEmpty()
                if (t.isNotBlank()) " ($t)" else ""
            }.orEmpty()

            val msg = when (activeLang) {
                AppLanguage.TELUGU -> "🔄 $localizedIng$recipeContext ప్రత్యామ్నాయం:\n$tip.\n\nమరో పదార్థం పేరు టైప్ చేయండి."
                AppLanguage.HINDI -> "🔄 $localizedIng$recipeContext का विकल्प:\n$tip.\n\nकिसी अन्य सामग्री का नाम लिखें।"
                else -> "🔄 Substitution for $localizedIng$recipeContext:\n$tip.\n\nAsk about another ingredient or share what you are cooking."
            }
            return ChefReplyResult(msg, lastDiscussedRecipe)
        }
        val askIng = when (activeLang) {
            AppLanguage.TELUGU -> "ఏ పదార్థానికి ప్రత్యామ్నాయం కావాలి? దయచేసి పదార్థం పేరు చెప్పండి."
            AppLanguage.HINDI -> "किस सामग्री का विकल्प चाहिए? कृपया सामग्री का नाम बताएं।"
            else -> "Which ingredient do you need a substitute for? Please name the ingredient."
        }
        return ChefReplyResult(askIng, lastDiscussedRecipe)
    }

    // 2. CONTEXTUAL FOLLOW-UPS ON ACTIVE RECIPE
    if (lastDiscussedRecipe != null) {
        val activeTitle = lastDiscussedRecipe.title[activeLang] ?: lastDiscussedRecipe.title[AppLanguage.ENGLISH].orEmpty()

        if (q in listOf("ingredients", "ingredients?", "what ingredients", "items", "list", "పదార్థాలు", "सामग्री") ||
            ("ingredient" in q && q.split(" ").size <= 4)
        ) {
            val localizedIngs = AssetRecipeLoader.getLocalizedIngredients(lastDiscussedRecipe, activeLang)
            val fullIngs = if (localizedIngs.isNotEmpty()) {
                localizedIngs.mapIndexed { i, item -> "${i + 1}. $item" }.joinToString("\n")
            } else {
                when (activeLang) {
                    AppLanguage.TELUGU -> "ఈ వంటకానికి పదార్థాల జాబితా నమోదు కాలేదు."
                    AppLanguage.HINDI -> "इस रेसिपी के लिए सामग्री सूची दर्ज नहीं है।"
                    else -> "No ingredient list recorded for this recipe in the database."
                }
            }
            val msg = when (activeLang) {
                AppLanguage.TELUGU -> "🧺 $activeTitle పదార్థాలు:\n$fullIngs"
                AppLanguage.HINDI -> "🧺 $activeTitle की सामग्री:\n$fullIngs"
                else -> "🧺 Ingredients for $activeTitle:\n$fullIngs"
            }
            return ChefReplyResult(msg, lastDiscussedRecipe)
        }

        if (q in listOf("steps", "full steps", "all steps", "method", "how to cook", "next step", "తయారీ", "विधि") ||
            ("step" in q && q.split(" ").size <= 4)
        ) {
            val allSteps = AssetRecipeLoader.ensureFullSteps(lastDiscussedRecipe, activeLang)
                .mapIndexed { idx, s -> "${idx + 1}. ${translateStepOrFallback(s, activeLang)}" }
                .joinToString("\n")
            val msg = when (activeLang) {
                AppLanguage.TELUGU -> "👩‍🍳 $activeTitle పూర్తి తయారీ దశలు:\n$allSteps"
                AppLanguage.HINDI -> "👩‍🍳 $activeTitle के पूरे चरण:\n$allSteps"
                else -> "👩‍🍳 Full How-to-Make Steps for $activeTitle:\n$allSteps"
            }
            return ChefReplyResult(msg, lastDiscussedRecipe)
        }

        if ("time" in q || "how long" in q || "minutes" in q || "సమయం" in q || "समय" in q) {
            val msg = when (activeLang) {
                AppLanguage.TELUGU -> "⏱️ $activeTitle సిద్ధం చేయడానికి ${lastDiscussedRecipe.prepTimeMins} నిమిషాలు పడుతుంది."
                AppLanguage.HINDI -> "⏱️ $activeTitle तैयार करने में ${lastDiscussedRecipe.prepTimeMins} मिनट लगते हैं।"
                else -> "⏱️ $activeTitle takes ${lastDiscussedRecipe.prepTimeMins} mins (recorded prep time)."
            }
            return ChefReplyResult(msg, lastDiscussedRecipe)
        }

        if ("another" in q || "more" in q || "something else" in q || "other" in q || "మరొకటి" in q || "और" in q) {
            val similar = safeRecipes.filter { it.id != lastDiscussedRecipe.id }.shuffled().take(3)
            if (similar.isNotEmpty()) {
                val listText = similar.joinToString("\n") { r ->
                    val t = r.title[activeLang] ?: r.title[AppLanguage.ENGLISH].orEmpty()
                    "• $t (${r.cuisine} • ${r.prepTimeMins} mins)"
                }
                val msg = when (activeLang) {
                    AppLanguage.TELUGU -> "🍽️ డేటాబేస్ నుండి మరికొన్ని వంటకాలు:\n$listText"
                    AppLanguage.HINDI -> "🍽️ डेटाबेस से अन्य विकल्प:\n$listText"
                    else -> "🍽️ Other recipes from the database:\n$listText"
                }
                return ChefReplyResult(msg, similar.first())
            }
        }
    }

    // 3. FOOD SAFETY & KITCHEN RESCUE GUIDANCE
    if ("spicy" in q || "chilli" in q || "కారం" in q || "तीखा" in q) {
        val msg = when (activeLang) {
            AppLanguage.TELUGU -> "🌶️ కారం తగ్గించడానికి 2 స్పూన్ల పెరుగు, కొంచెం నిమ్మరసం, లేదా కాస్త నెయ్యి/కొబ్బరి పాలు కలిపి తక్కువ మంటపై కలపండి."
            AppLanguage.HINDI -> "🌶️ तीखापन कम करने के लिए 2 चम्मच दही, थोड़ा नींबू का रस, या थोड़ा घी/नारियल दूध मिलाकर धीमी आंच पर चलाएं।"
            else -> "🌶️ To reduce excess heat, stir in 2 tbsp curd/yogurt, a squeeze of lemon juice, or a little ghee/coconut milk over low heat."
        }
        return ChefReplyResult(msg, lastDiscussedRecipe)
    }

    if ("salt" in q || "salty" in q || "ఉప్పు" in q || "नमक" in q) {
        val msg = when (activeLang) {
            AppLanguage.TELUGU -> "🧂 ఉప్పు ఎక్కువైతే ఉడికే కూరలో పచ్చి బంగాళదుంప ముక్క వేసి 5–7 నిమిషాల తర్వాత తీసేయండి, లేదా ఉప్పు లేని బేస్/అన్నంతో కలపండి."
            AppLanguage.HINDI -> "🧂 नमक ज़्यादा होने पर उबलती ग्रेवी में कच्चे आलू का टुकड़ा डालकर 5–7 मिनट बाद निकाल दें या बिना नमक वाले हिस्से से संतुलित करें।"
            else -> "🧂 For excess salt, simmer a peeled raw potato piece in the dish for 5–7 minutes and remove it, or balance with unsalted cooked base/rice."
        }
        return ChefReplyResult(msg, lastDiscussedRecipe)
    }

    // 4. GREETINGS
    if (q in listOf("hi", "hello", "hey", "namaste", "hii") || q.startsWith("hi ") || q.startsWith("hello ")) {
        val msg = when (activeLang) {
            AppLanguage.TELUGU -> "నమస్తే! నేను CookMate AI. వంటకం పేరు (ఉదా: బిర్యానీ), \"తెలుగు వంటకాలు\" లేదా \"నాకు డయాబెటిస్ ఉంది, ఏమి తినాలి?\" అని అడగండి."
            AppLanguage.HINDI -> "नमस्ते! मैं CookMate AI हूँ। डिश का नाम (जैसे: बिरयानी), \"तेलुगु रेसिपी\" या \"मुझे डायबिटीज है, क्या खाऊं?\" पूछें।"
            else -> "Hello! I'm CookMate AI. Type or speak a dish name (like \"biriyani\"), ask for \"telugu dishes\", or tell me a health need like \"i have diabetes recommend food\"."
        }
        return ChefReplyResult(msg, lastDiscussedRecipe)
    }

    val strippedQuery = query.trim()
        .replace(
            Regex("""(?i)^(how to make|how do i make|how to cook|how to prepare|recipe for|make|cook|prepare)\s+"""),
            ""
        )
        .replace(
            Regex("""\s+(ఎలా చేయాలి|ఎలా వండాలి|ఎలా చేయాలో|ఎలా వండాలో|కैसे बनाएं|कैसे बनाएँ|कैसे पकाएं)$"""),
            ""
        )
        .trim()
        .ifBlank { query.trim() }

    val healthGoalFilter = detectHealthGoalFilter(q)
    val cuisineFilter = detectCuisineFilter(q)
    val isNonVegAsk = "non veg" in q || "non-veg" in q || "nonveg" in q ||
            "నాన్ వెజ్" in q || "నాన్-వెజ్" in q ||
            "नॉन वेज" in q || "नॉन-वेज" in q
    val isVegAsk = !isNonVegAsk && (
            Regex("\\bveg\\b").containsMatchIn(q) ||
                    "vegetarian" in q ||
                    "వెజ్" in q ||
                    "वेज" in q
            )
    val mealFilter = when {
        "breakfast" in q || "morning" in q || "tiffin" in q || "టిఫిన్" in q || "అల్పాహారం" in q || "ఉదయం" in q || "नाश्ता" in q || "सुबह" in q -> "Breakfast"
        "lunch" in q || "భోజనం" in q || "दोपहर" in q -> "Lunch"
        "dinner" in q || "రాత్రి" in q || "रात" in q -> "Dinner"
        "snack" in q || "స్నాక్స్" in q || "स्नैक्स" in q -> "Snacks"
        else -> null
    }
    val maxMins = Regex("""\b(\d{1,3})\s*(min|mins|minute|minutes|నిమిషాలు|मिनट)\b""").find(q)?.groupValues?.getOrNull(1)?.toIntOrNull()
        ?: if ("quick" in q || "fast" in q || "త్వరగా" in q || "झटपट" in q) 25 else null

    val isSuggestAsk = "suggest" in q || "recommend" in q || "recommendations" in q ||
            "సూచించు" in q || "వంటకాలు" in q || "వంటకం" in q ||
            "बताएं" in q || "बताओ" in q || "रेसिपी" in q

    // 5. HEALTH / CUISINE / MEAL / DIETARY / TIME RECOMMENDATIONS (TOP 15 BY RATING)
    if (healthGoalFilter != null || cuisineFilter != null || mealFilter != null || isNonVegAsk || isVegAsk || maxMins != null || isSuggestAsk) {
        val allMatched = safeRecipes.filter { r ->
            val healthOk = healthGoalFilter?.predicate?.invoke(r) ?: true
            val cuisineOk = cuisineFilter == null || r.cuisine.equals(cuisineFilter, ignoreCase = true)
            val dietOk = when {
                isNonVegAsk -> !r.isVeg
                isVegAsk -> r.isVeg
                else -> true
            }
            val mealOk = mealFilter == null ||
                    r.mealType.equals(mealFilter, ignoreCase = true) ||
                    (mealFilter == "Breakfast" && r.category.equals("Tiffins", ignoreCase = true))
            val timeOk = maxMins == null || r.prepTimeMins <= maxMins
            healthOk && cuisineOk && dietOk && mealOk && timeOk
        }.sortedByDescending { it.rating }

        if (allMatched.isNotEmpty()) {
            val topPick = allMatched.first()
            val topTitle = topPick.title[activeLang]?.takeIf { it.isNotBlank() }
                ?: topPick.title[AppLanguage.ENGLISH].orEmpty()
            val totalCount = allMatched.size
            val cappedList = allMatched.take(15)
            val countSummary = if (totalCount > 15) {
                when (activeLang) {
                    AppLanguage.TELUGU -> "filtered 15 of $totalCount recipes"
                    AppLanguage.HINDI -> "filtered 15 of $totalCount recipes"
                    else -> "filtered 15 of $totalCount recipes"
                }
            } else {
                when (activeLang) {
                    AppLanguage.TELUGU -> "$totalCount వంటకాలు"
                    AppLanguage.HINDI -> "$totalCount रेसिपी"
                    else -> "$totalCount matching recipes"
                }
            }

            val filterLabel = listOfNotNull(
                healthGoalFilter?.label,
                cuisineFilter,
                mealFilter,
                when {
                    isNonVegAsk -> "Non-Veg"
                    isVegAsk -> "Veg"
                    else -> null
                }
            ).joinToString(" • ").ifBlank {
                when (activeLang) {
                    AppLanguage.TELUGU -> "వంటకాలు"
                    AppLanguage.HINDI -> "रेसिपी"
                    else -> "matching recipes"
                }
            }

            val msg = when (activeLang) {
                AppLanguage.TELUGU ->
                    "🍽️ $filterLabel ($countSummary).\n" +
                            "⭐ My recommendation is $topTitle (${topPick.rating}★).\n\n" +
                            "వివరాల కోసం కింది వంటకాల్లో ఏదైనా నొక్కండి:"
                AppLanguage.HINDI ->
                    "🍽️ $filterLabel ($countSummary)।\n" +
                            "⭐ My recommendation is $topTitle (${topPick.rating}★)。\n\n" +
                            "चरण देखने के लिए नीचे किसी रेसिपी पर टैप करें:"
                else ->
                    "🍽️ $filterLabel ($countSummary).\n" +
                            "⭐ My recommendation is $topTitle (${topPick.rating}★).\n\n" +
                            "Tap any recipe below to view how to make it:"
            }
            return ChefReplyResult(
                text = msg,
                activeRecipe = topPick,
                candidateRecipes = cappedList
            )
        }
    }

    val dishTokens = normalizeCulinaryTokens(strippedQuery)

    // 6. TITLE-ONLY DATABASE RECIPE LOOKUP (TOP 15 BY RATING FOR USER SELECTION)
    if (dishTokens.isNotEmpty()) {
        val requestedProteins = dishTokens.filter {
            it in setOf("chicken", "mutton", "fish", "prawn", "egg", "beef", "pork")
        }

        fun findMatchingTitles(pool: List<Recipe>): List<Recipe> {
            return pool.filter { recipe ->
                if (isVegAsk && !recipe.isVeg) return@filter false
                if (isNonVegAsk && recipe.isVeg) return@filter false

                val titleTokens = recipe.title.values
                    .flatMap { normalizeCulinaryTokens(it) }
                    .toSet()

                val titleLower = recipe.title.values
                    .joinToString(" ")
                    .lowercase()

                val matchesAllTokens = dishTokens.all { token ->
                    token in titleTokens || token in titleLower
                }
                if (!matchesAllTokens) return@filter false

                if (requestedProteins.isNotEmpty() && !titleTokens.containsAll(requestedProteins)) {
                    return@filter false
                }

                true
            }.sortedByDescending { it.rating }
        }

        var matchingRecipes = findMatchingTitles(safeRecipes)
        if (matchingRecipes.isEmpty() && requestedProteins.isNotEmpty() && session.dietFilter == "Veg") {
            val allergySafeOnly = recipes.filter { r ->
                r.allergens.none { allergen ->
                    session.allergies.any { it.equals(allergen, ignoreCase = true) }
                }
            }
            matchingRecipes = findMatchingTitles(allergySafeOnly)
        }

        if (matchingRecipes.isNotEmpty()) {
            val totalCount = matchingRecipes.size
            val cappedList = matchingRecipes.take(15)
            val countSummary = if (totalCount > 15) {
                when (activeLang) {
                    AppLanguage.TELUGU -> "filtered 15 of $totalCount recipes"
                    AppLanguage.HINDI -> "filtered 15 of $totalCount recipes"
                    else -> "filtered 15 of $totalCount recipes"
                }
            } else {
                when (activeLang) {
                    AppLanguage.TELUGU -> "$totalCount వంటకాలు"
                    AppLanguage.HINDI -> "$totalCount रेसिपी"
                    else -> "$totalCount recipes"
                }
            }

            val header = when (activeLang) {
                AppLanguage.TELUGU -> "🍽️ '$strippedQuery' ($countSummary). మీ ఎంపికపై నొక్కండి:"
                AppLanguage.HINDI -> "🍽️ '$strippedQuery' ($countSummary)। अपना विकल्प चुनें:"
                else -> "🍽️ '$strippedQuery' ($countSummary). Tap your choice:"
            }
            return ChefReplyResult(
                text = header,
                activeRecipe = cappedList.first(),
                candidateRecipes = cappedList
            )
        }

        val cleanDish = strippedQuery
        val langSuffix = when (activeLang) {
            AppLanguage.TELUGU -> " recipe in Telugu"
            AppLanguage.HINDI -> " recipe in Hindi"
            else -> " recipe"
        }

        val missingMsg = when (activeLang) {
            AppLanguage.TELUGU ->
                "😔 '$cleanDish' పేరుతో వంటకాలు CookMate డేటాబేస్‌లో దొరకలేదు.\n\n📺 YouTubeలో వీడియో కోసం వెతకవచ్చు."
            AppLanguage.HINDI ->
                "😔 '$cleanDish' नाम से कोई रेसिपी CookMate डेटाबेस में नहीं मिली।\n\n📺 YouTube पर वीडियो खोज सकते हैं।"
            else ->
                "😔 No recipes named '$cleanDish' were found in your CookMate database.\n\n📺 You can search YouTube for a video tutorial."
        }

        return ChefReplyResult(
            text = missingMsg,
            activeRecipe = lastDiscussedRecipe,
            youtubeSearchQuery = "$cleanDish$langSuffix"
        )
    }

    // 7. CLARIFICATION FOR AMBIGUOUS QUERIES
    val clarifyMsg = when (activeLang) {
        AppLanguage.TELUGU -> "🤔 ఏ వంటకం పేరు వెతకాలో చెప్పండి—ఉదాహరణకు \"బిర్యానీ\", \"తెలుగు వంటకాలు\" లేదా \"డయాబెటిస్ వంటకాలు\"."
        AppLanguage.HINDI -> "🤔 कृपया डिश या श्रेणी बताएं—जैसे \"बिरयानी\", \"सुबह का नाश्ता\" या \"डायबिटीज रेसिपी\"।"
        else -> "🤔 Please enter a dish name or category—for example, \"biriyani\", \"telugu dishes\", \"morning breakfasts\", or \"i have diabetes recommend food\"."
    }
    return ChefReplyResult(clarifyMsg, lastDiscussedRecipe)
}

@Composable
fun RecipeDetailAndVoiceScreen(
    recipe: Recipe,
    session: UserSessionState,
    onOpenChatbot: () -> Unit,
    onBack: () -> Unit,
    startInVoiceMode: Boolean = false,
    missingIngredients: List<String> = emptyList(),
    onLanguageSelected: ((AppLanguage) -> Unit)? = null
) {
    val context = LocalContext.current
    val haptics = LocalHapticFeedback.current
    val voiceAssistant = remember { VoiceAssistant(context) }
    DisposableEffect(Unit) { onDispose { voiceAssistant.shutdown() } }

    val lang = session.language
    val recipeName = recipe.title[lang] ?: recipe.title[AppLanguage.ENGLISH].orEmpty()
    val rawSteps = remember(recipe, lang) {
        AssetRecipeLoader.ensureFullSteps(recipe, lang)
    }
    val adjustedSteps = remember(rawSteps, session) {
        RecommendationEngine.adjustStepsForHealth(rawSteps, session)
    }
    val localizedIngredients = remember(recipe, lang) {
        AssetRecipeLoader.getLocalizedIngredients(recipe, lang)
    }
    val localizedMissing = remember(missingIngredients, lang) {
        AssetRecipeLoader.localizeIngredients(missingIngredients, lang)
    }
    val stepWord = LocalizationHelper.getString("step", lang)

    var currentStepIndex by remember(recipe.id, lang) { mutableIntStateOf(0) }
    var voiceMode by remember(recipe.id) { mutableStateOf<Boolean>(startInVoiceMode) }
    var isSaved by remember(recipe.id) {
        mutableStateOf<Boolean>(FavoritesStorage.isFavorite(context, recipe.id))
    }
    var showSavePromptDialog by remember { mutableStateOf<Boolean>(false) }

    val currentIndexState by rememberUpdatedState(currentStepIndex)
    val isSavedState by rememberUpdatedState(isSaved)
    val voiceModeState by rememberUpdatedState(voiceMode)

    fun speakStep(index: Int) {
        if (index in adjustedSteps.indices) {
            voiceAssistant.speak("$stepWord ${index + 1}: ${adjustedSteps[index]}", lang)
        }
    }

    fun speakAllStepsSequentially() {
        if (adjustedSteps.isEmpty()) return
        val fullNarration = adjustedSteps.mapIndexed { idx, stepText ->
            "$stepWord ${idx + 1}. $stepText"
        }.joinToString(". ")
        voiceAssistant.speak(fullNarration, lang)
    }

    fun startVoiceSession() {
        if (adjustedSteps.isEmpty()) return
        speakStep(currentIndexState)
        voiceAssistant.startListeningForCommands(
            language = lang,
            onNext = {
                val idx = currentIndexState
                if (idx < adjustedSteps.lastIndex) {
                    val nextIdx = idx + 1
                    currentStepIndex = nextIdx
                    speakStep(nextIdx)
                    if (voiceModeState) startVoiceSession()
                } else if (!isSavedState) {
                    showSavePromptDialog = true
                }
            },
            onPrevious = {
                val idx = currentIndexState
                if (idx > 0) {
                    val prevIdx = idx - 1
                    currentStepIndex = prevIdx
                    speakStep(prevIdx)
                    if (voiceModeState) startVoiceSession()
                }
            },
            onRepeat = {
                speakStep(currentIndexState)
                if (voiceModeState) startVoiceSession()
            }
        )
    }

    LaunchedEffect(startInVoiceMode, recipe.id, lang) {
        if (startInVoiceMode && adjustedSteps.isNotEmpty()) {
            voiceMode = true
            startVoiceSession()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
    ) {
        CookMateTopBar(
            title = recipeName,
            onBack = onBack,
            currentLanguage = lang,
            onLanguageSelected = onLanguageSelected
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${recipe.prepTimeMins} mins • ${recipe.baseSpice} • Health: ${session.healthCondition}",
                        color = DarkText.copy(alpha = 0.75f),
                        modifier = Modifier.weight(1f)
                    )
                    val checkedSaved: Boolean = isSaved
                    FilterChip(
                        selected = checkedSaved,
                        onClick = {
                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            FavoritesStorage.toggleFavorite(context, recipe.id)
                            isSaved = FavoritesStorage.isFavorite(context, recipe.id)
                        },
                        label = {
                            Text(
                                text = when {
                                    checkedSaved && lang == AppLanguage.TELUGU -> "❤️ సేవ్ చేయబడింది"
                                    checkedSaved && lang == AppLanguage.HINDI -> "❤️ सेव किया गया"
                                    checkedSaved -> "❤️ Saved"
                                    lang == AppLanguage.TELUGU -> "🤍 సేవ్"
                                    lang == AppLanguage.HINDI -> "🤍 सेव करें"
                                    else -> "🤍 Save"
                                },
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 12.sp
                            )
                        }
                    )
                }

                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            val langSuffix = when (lang) {
                                AppLanguage.TELUGU -> "in Telugu"
                                AppLanguage.HINDI -> "in Hindi"
                                else -> "recipe"
                            }
                            val query = Uri.encode("$recipeName $langSuffix")
                            val intent = Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("https://www.youtube.com/results?search_query=$query")
                            )
                            context.startActivity(intent)
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = when (lang) {
                                AppLanguage.TELUGU -> "📺 వీడియో"
                                AppLanguage.HINDI -> "📺 वीडियो"
                                else -> "📺 Video"
                            },
                            color = Color(0xFFD32F2F),
                            fontWeight = FontWeight.Bold
                        )
                    }

                    OutlinedButton(
                        onClick = {
                            val shareBody = buildString {
                                appendLine("🍲 $recipeName (${recipe.prepTimeMins} mins)")
                                if (localizedIngredients.isNotEmpty()) {
                                    appendLine()
                                    appendLine(
                                        when (lang) {
                                            AppLanguage.TELUGU -> "🛒 పదార్థాలు:"
                                            AppLanguage.HINDI -> "🛒 सामग्री:"
                                            else -> "🛒 Ingredients:"
                                        }
                                    )
                                    localizedIngredients.forEach { appendLine("• $it") }
                                }
                                if (adjustedSteps.isNotEmpty()) {
                                    appendLine()
                                    appendLine(
                                        when (lang) {
                                            AppLanguage.TELUGU -> "👩‍🍳 తయారీ దశలు:"
                                            AppLanguage.HINDI -> "👩‍🍳 बनाने के चरण:"
                                            else -> "👩‍🍳 Steps:"
                                        }
                                    )
                                    adjustedSteps.forEachIndexed { idx, step -> appendLine("${idx + 1}. $step") }
                                }
                            }
                            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_SUBJECT, recipeName)
                                putExtra(Intent.EXTRA_TEXT, shareBody.trim())
                            }
                            context.startActivity(Intent.createChooser(shareIntent, recipeName))
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = when (lang) {
                                AppLanguage.TELUGU -> "📤 షేర్"
                                AppLanguage.HINDI -> "📤 शेयर"
                                else -> "📤 Share"
                            },
                            color = DarkText,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))

                if (voiceMode && adjustedSteps.isNotEmpty()) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(210.dp),
                        colors = CardDefaults.cardColors(containerColor = CardWhite)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "$stepWord ${currentStepIndex + 1}/${adjustedSteps.size}:\n\n${adjustedSteps[currentStepIndex]}",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    Spacer(Modifier.height(10.dp))

                    Button(
                        onClick = { speakAllStepsSequentially() },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = when (lang) {
                                AppLanguage.TELUGU -> "🔊 మొత్తం వంటకం చదవండి (అన్ని ${adjustedSteps.size} దశలు)"
                                AppLanguage.HINDI -> "🔊 पूरी रेसिपी पढ़ें (सभी ${adjustedSteps.size} चरण)"
                                else -> "🔊 Read Full Recipe (All ${adjustedSteps.size} Steps)"
                            },
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = {
                                if (currentStepIndex > 0) {
                                    currentStepIndex--
                                    speakStep(currentStepIndex)
                                }
                            },
                            modifier = Modifier.weight(1f)
                        ) { Text(LocalizationHelper.getString("previous", lang)) }

                        Button(
                            onClick = { speakStep(currentStepIndex) },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = RoboBlue)
                        ) { Text(LocalizationHelper.getString("repeat", lang)) }

                        Button(
                            onClick = {
                                if (currentStepIndex < adjustedSteps.lastIndex) {
                                    currentStepIndex++
                                    speakStep(currentStepIndex)
                                } else {
                                    showSavePromptDialog = true
                                }
                            },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange)
                        ) {
                            Text(
                                if (currentStepIndex == adjustedSteps.lastIndex) {
                                    when (lang) {
                                        AppLanguage.TELUGU -> "పూర్తి ✅"
                                        AppLanguage.HINDI -> "पूरा ✅"
                                        else -> "Finish ✅"
                                    }
                                } else {
                                    LocalizationHelper.getString("next_step", lang)
                                }
                            )
                        }
                    }
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        if (localizedIngredients.isNotEmpty()) {
                            item {
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Text(
                                            text = when (lang) {
                                                AppLanguage.TELUGU -> "🧺 పదార్థాలు (${localizedIngredients.size})"
                                                AppLanguage.HINDI -> "🧺 सामग्री (${localizedIngredients.size})"
                                                else -> "🧺 Ingredients (${localizedIngredients.size})"
                                            },
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 15.sp,
                                            color = DarkText
                                        )
                                        Spacer(Modifier.height(6.dp))
                                        localizedIngredients.forEachIndexed { idx, ing ->
                                            val rawIng = recipe.ingredients.getOrElse(idx) { ing }
                                            val isBasicStaple = rawIng.equals("Salt", ignoreCase = true) ||
                                                    rawIng.equals("Water", ignoreCase = true)
                                            val isMissing = !isBasicStaple && (
                                                    missingIngredients.any { it.equals(rawIng, ignoreCase = true) } ||
                                                            localizedMissing.any { it.equals(ing, ignoreCase = true) }
                                                    )
                                            val statusLabel = when {
                                                isBasicStaple -> when (lang) {
                                                    AppLanguage.TELUGU -> "ప్రాథమిక పదార్థం"
                                                    AppLanguage.HINDI -> "सामान्य सामग्री"
                                                    else -> "Pantry Staple"
                                                }
                                                isMissing -> "${
                                                    when (lang) {
                                                        AppLanguage.TELUGU -> "లేదు"
                                                        AppLanguage.HINDI -> "अनुपलब्ध"
                                                        else -> "Missing"
                                                    }
                                                } -> ${getSubstitutionTip(rawIng, lang, context)}"
                                                else -> when (lang) {
                                                    AppLanguage.TELUGU -> "అందుబాటులో ఉంది"
                                                    AppLanguage.HINDI -> "उपलब्ध"
                                                    else -> "Available"
                                                }
                                            }
                                            Text(
                                                text = "• $ing — $statusLabel",
                                                fontSize = 13.sp,
                                                color = if (isMissing) Color(0xFFC62828) else DarkText.copy(alpha = 0.85f),
                                                modifier = Modifier.padding(vertical = 3.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        items(adjustedSteps.indices.toList()) { idx ->
                            Card(colors = CardDefaults.cardColors(containerColor = CardWhite)) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "$stepWord ${idx + 1}: ${adjustedSteps[idx]}",
                                        modifier = Modifier.weight(1f)
                                    )
                                    IconButton(
                                        onClick = { speakStep(idx) }
                                    ) {
                                        Text("🔊")
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(10.dp))
            Button(
                onClick = { showSavePromptDialog = true },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = when (lang) {
                        AppLanguage.TELUGU -> "✅ వంటకం పూర్తయింది"
                        AppLanguage.HINDI -> "✅ रेसिपी पूरी हुई"
                        else -> "✅ Complete Recipe"
                    },
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = {
                        val nextVoiceMode = !voiceMode
                        voiceMode = nextVoiceMode
                        if (nextVoiceMode && adjustedSteps.isNotEmpty()) {
                            startVoiceSession()
                        }
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = RoboBlue)
                ) {
                    Text(
                        if (voiceMode) LocalizationHelper.getString("exit_voice", lang)
                        else LocalizationHelper.getString("start_voice", lang)
                    )
                }
                Button(
                    onClick = onOpenChatbot,
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange)
                ) {
                    Text("🤖 AI")
                }
            }
        }
    }

    if (showSavePromptDialog) {
        AlertDialog(
            onDismissRequest = { showSavePromptDialog = false },
            containerColor = CardWhite,
            icon = { Text("🎉🍲", fontSize = 36.sp) },
            title = {
                Text(
                    text = when (lang) {
                        AppLanguage.TELUGU -> "వంటకం పూర్తయింది!"
                        AppLanguage.HINDI -> "रेसिपी पूरी हुई!"
                        else -> "Recipe Completed!"
                    },
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )
            },
            text = {
                Text(
                    text = when (lang) {
                        AppLanguage.TELUGU -> "మీరు '$recipeName' వంటకాన్ని మీ ఇష్టమైన వంటకాలలో (Browse Recipes -> Saved) సేవ్ చేయాలనుకుంటున్నారా?"
                        AppLanguage.HINDI -> "क्या आप '$recipeName' को अपनी पसंदीदा रेसिपी (Browse Recipes -> Saved) में सेव करना चाहते हैं?"
                        else -> "Do you want to save '$recipeName' to your favorite recipes in Browse Recipes?"
                    },
                    color = DarkText
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        FavoritesStorage.saveFavorite(context, recipe.id)
                        isSaved = true
                        showSavePromptDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange)
                ) {
                    Text(
                        when (lang) {
                            AppLanguage.TELUGU -> "❤️ అవును, సేవ్ చేయి"
                            AppLanguage.HINDI -> "❤️ हाँ, सेव करें"
                            else -> "❤️ Yes, Save"
                        }
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showSavePromptDialog = false }) {
                    Text(
                        when (lang) {
                            AppLanguage.TELUGU -> "వద్దు"
                            AppLanguage.HINDI -> "नहीं"
                            else -> "No, Thanks"
                        },
                        color = DarkText.copy(alpha = 0.7f)
                    )
                }
            }
        )
    }
}

private fun toggleHealthGoalSelection(current: Set<String>, clickedKey: String): Set<String> {
    return if (clickedKey == "No Preference") {
        setOf("No Preference")
    } else {
        val withoutDefault = current - "No Preference"
        val updated = if (clickedKey in withoutDefault) {
            withoutDefault - clickedKey
        } else {
            withoutDefault + clickedKey
        }
        updated.ifEmpty { setOf("No Preference") }
    }
}

private fun parseHealthGoalKeys(rawGoal: String): Set<String> {
    val tokens = rawGoal
        .split(",")
        .map { it.trim() }
        .filter { it.isNotEmpty() && !it.equals("None", ignoreCase = true) }
        .toSet()
    return tokens.ifEmpty { setOf("No Preference") }
}

private fun healthGoalEmoji(key: String): String {
    return when (key) {
        "No Preference" -> "✨"
        "Weight Loss" -> "⚖️"
        "Weight Gain" -> "📈"
        "High Protein" -> "💪"
        "Low Carb" -> "🥗"
        "Diabetic Friendly" -> "🩸"
        "Heart Healthy" -> "🫀"
        "Kid Friendly" -> "🧒"
        else -> "🌿"
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HealthProfileScreen(
    language: AppLanguage,
    currentGoal: String,
    onSaveGoal: (String) -> Unit,
    onBack: () -> Unit,
    onLanguageSelected: ((AppLanguage) -> Unit)? = null
) {
    val haptics = LocalHapticFeedback.current

    val goalOptions = remember {
        listOf(
            HealthGoalOption(
                key = "No Preference",
                title = mapOf(
                    AppLanguage.ENGLISH to "No Preference",
                    AppLanguage.TELUGU to "ప్రత్యేక ప్రాధాన్యత లేదు",
                    AppLanguage.HINDI to "कोई विशेष प्राथमिकता नहीं"
                ),
                description = mapOf(
                    AppLanguage.ENGLISH to "Show all recipes without health restrictions",
                    AppLanguage.TELUGU to "ఆరోగ్య పరిమితులు లేకుండా అన్ని వంటకాలను చూపించు",
                    AppLanguage.HINDI to "बिना किसी स्वास्थ्य प्रतिबंध के सभी रेसिपी दिखाएं"
                )
            ),
            HealthGoalOption(
                key = "Weight Loss",
                title = mapOf(
                    AppLanguage.ENGLISH to "Weight Loss",
                    AppLanguage.TELUGU to "బరువు తగ్గడం",
                    AppLanguage.HINDI to "वजन घटाना"
                ),
                description = mapOf(
                    AppLanguage.ENGLISH to "Avoids heavy, deep-fried & high-sugar dishes",
                    AppLanguage.TELUGU to "బరువైన, నూనెలో వేయించిన మరియు అధిక చక్కెర వంటకాలను నివారిస్తుంది",
                    AppLanguage.HINDI to "भारी, तले हुए और अधिक चीनी वाले व्यंजनों से बचाता है"
                )
            ),
            HealthGoalOption(
                key = "Weight Gain",
                title = mapOf(
                    AppLanguage.ENGLISH to "Weight Gain",
                    AppLanguage.TELUGU to "బరువు పెరగడం",
                    AppLanguage.HINDI to "वजन बढ़ाना"
                ),
                description = mapOf(
                    AppLanguage.ENGLISH to "Focuses on nutrient-dense, wholesome meals",
                    AppLanguage.TELUGU to "పోషకాలు అధికంగా ఉండే పూర్తి భోజనాలపై దృష్టి పెడుతుంది",
                    AppLanguage.HINDI to "पोषक तत्वों से भरपूर संपूर्ण भोजन पर ध्यान केंद्रित करता है"
                )
            ),
            HealthGoalOption(
                key = "High Protein",
                title = mapOf(
                    AppLanguage.ENGLISH to "High Protein",
                    AppLanguage.TELUGU to "అధిక ప్రోటీన్",
                    AppLanguage.HINDI to "उच्च प्रोटीन"
                ),
                description = mapOf(
                    AppLanguage.ENGLISH to "Prioritizes dals, paneer, eggs, chicken, fish & pulses",
                    AppLanguage.TELUGU to "పప్పులు, పనీర్, గుడ్లు, చికెన్, చేపలు మరియు పల్లీలకు ప్రాధాన్యత ఇస్తుంది",
                    AppLanguage.HINDI to "दाल, पनीर, अंडे, चिकन, मछली और दलहन को प्राथमिकता देता है"
                )
            ),
            HealthGoalOption(
                key = "Low Carb",
                title = mapOf(
                    AppLanguage.ENGLISH to "Low Carb",
                    AppLanguage.TELUGU to "తక్కువ కార్బ్స్ (Low Carb)",
                    AppLanguage.HINDI to "कम कार्ब (Low Carb)"
                ),
                description = mapOf(
                    AppLanguage.ENGLISH to "Reduces refined grains, rice & heavy starches",
                    AppLanguage.TELUGU to "అధిక పిండి పదార్థాలు మరియు బియ్యం ఆధారిత వంటకాలను తగ్గిస్తుంది",
                    AppLanguage.HINDI to "अधिक स्टार्च और चावल वाले व्यंजनों को कम करता है"
                )
            ),
            HealthGoalOption(
                key = "Diabetic Friendly",
                title = mapOf(
                    AppLanguage.ENGLISH to "Diabetic Friendly",
                    AppLanguage.TELUGU to "మధుమేహం (డయాబెటిక్) అనుకూలం",
                    AppLanguage.HINDI to "मधुमेह (डायबिटीज) के अनुकूल"
                ),
                description = mapOf(
                    AppLanguage.ENGLISH to "Excludes added sugars, jaggery, honey & sweets",
                    AppLanguage.TELUGU to "చక్కెర, బెల్లం, తేనె మరియు స్వీట్లను మినహాయిస్తుంది",
                    AppLanguage.HINDI to "चीनी, गुड़, शहद और मिठाइयों को बाहर रखता है"
                )
            ),
            HealthGoalOption(
                key = "Heart Healthy",
                title = mapOf(
                    AppLanguage.ENGLISH to "Heart Healthy",
                    AppLanguage.TELUGU to "గుండె ఆరోగ్యం",
                    AppLanguage.HINDI to "हृदय के लिए स्वस्थ"
                ),
                description = mapOf(
                    AppLanguage.ENGLISH to "Filters out deep-fried foods, heavy cream & red meat",
                    AppLanguage.TELUGU to "డీప్-ఫ్రై వంటకాలు, క్రీమ్ మరియు రెడ్ మీట్‌ను తొలగిస్తుంది",
                    AppLanguage.HINDI to "तले हुए भोजन, क्रीम और रेड मीट को हटाता है"
                )
            ),
            HealthGoalOption(
                key = "Kid Friendly",
                title = mapOf(
                    AppLanguage.ENGLISH to "Kid Friendly",
                    AppLanguage.TELUGU to "పిల్లలకు అనుకూలం",
                    AppLanguage.HINDI to "बच्चों के अनुकूल"
                ),
                description = mapOf(
                    AppLanguage.ENGLISH to "Mild spice levels and approachable everyday dishes",
                    AppLanguage.TELUGU to "తక్కువ కారం మరియు పిల్లలకు నచ్చే రుచికరమైన వంటకాలు",
                    AppLanguage.HINDI to "कम मसालेदार और बच्चों के लिए आसान व्यंजन"
                )
            )
        )
    }

    var selectedKeys by remember(currentGoal) {
        mutableStateOf(parseHealthGoalKeys(currentGoal))
    }
    var showSavedDialog by remember { mutableStateOf(false) }

    val activeGoalKeys = remember(selectedKeys) {
        selectedKeys.filter { it != "No Preference" }
    }
    val activeGoalCount = activeGoalKeys.size
    val serializedGoal = if (activeGoalCount == 0) {
        "No Preference"
    } else {
        activeGoalKeys.joinToString(", ")
    }

    val localizedSelectedGoal = remember(selectedKeys, language, goalOptions) {
        if (activeGoalCount == 0) {
            goalOptions.first { it.key == "No Preference" }.title[language] ?: "No Preference"
        } else {
            activeGoalKeys.joinToString(", ") { key ->
                goalOptions.firstOrNull { it.key.equals(key, ignoreCase = true) }?.title?.get(language) ?: key
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
    ) {
        CookMateTopBar(
            title = LocalizationHelper.getString("health_profile", language),
            onBack = onBack,
            currentLanguage = language,
            onLanguageSelected = onLanguageSelected
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = PrimaryOrange),
                        shape = RoundedCornerShape(20.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = when (language) {
                                        AppLanguage.TELUGU -> "ఆరోగ్య లక్ష్యాలు"
                                        AppLanguage.HINDI -> "स्वास्थ्य लक्ष्य"
                                        else -> "Health & Nutrition Goals"
                                    },
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 19.sp
                                )
                                Surface(
                                    color = Color.White.copy(alpha = 0.22f),
                                    shape = RoundedCornerShape(99.dp)
                                ) {
                                    Text(
                                        text = if (activeGoalCount == 0) {
                                            when (language) {
                                                AppLanguage.TELUGU -> "సాధారణం"
                                                AppLanguage.HINDI -> "सामान्य"
                                                else -> "Standard"
                                            }
                                        } else {
                                            when (language) {
                                                AppLanguage.TELUGU -> "$activeGoalCount ఎంచుకున్నారు"
                                                AppLanguage.HINDI -> "$activeGoalCount चुने गए"
                                                else -> "$activeGoalCount Active"
                                            }
                                        },
                                        color = Color.White,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                                    )
                                }
                            }
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = when (language) {
                                    AppLanguage.TELUGU -> "మీరు ఒకటి కంటే ఎక్కువ లక్ష్యాలను ఎంచుకోవచ్చు. 'ప్రత్యేక ప్రాధాన్యత లేదు' ఎంచుకుంటే మిగిలినవి రద్దవుతాయి."
                                    AppLanguage.HINDI -> "आप एक से अधिक विकल्प चुन सकते हैं। 'कोई विशेष प्राथमिकता नहीं' चुनने पर अन्य विकल्प हट जाएंगे।"
                                    else -> "Select multiple goals to combine dietary filters. Choosing 'No Preference' resets to standard mode."
                                },
                                color = Color.White.copy(alpha = 0.92f),
                                fontSize = 12.sp,
                                lineHeight = 17.sp
                            )

                            if (activeGoalCount > 0) {
                                Spacer(Modifier.height(12.dp))
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    activeGoalKeys.forEach { key ->
                                        val label = goalOptions.firstOrNull { it.key == key }?.title?.get(language) ?: key
                                        Surface(
                                            color = CardWhite,
                                            shape = RoundedCornerShape(99.dp),
                                            modifier = Modifier.clickable {
                                                haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                                selectedKeys = toggleHealthGoalSelection(selectedKeys, key)
                                            }
                                        ) {
                                            Text(
                                                text = "${healthGoalEmoji(key)} $label  ✕",
                                                color = PrimaryOrange,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                items(goalOptions, key = { it.key }) { option ->
                    val isSelected = option.key in selectedKeys
                    val isDefaultOption = option.key == "No Preference"
                    val accentColor = if (isDefaultOption) RoboBlue else PrimaryOrange
                    val cardBg = if (isSelected) accentColor.copy(alpha = 0.10f) else CardWhite
                    val borderColor = if (isSelected) accentColor else Color.LightGray.copy(alpha = 0.5f)
                    val badgeBg = if (isSelected) accentColor else Color.LightGray.copy(alpha = 0.25f)

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                selectedKeys = toggleHealthGoalSelection(selectedKeys, option.key)
                            },
                        colors = CardDefaults.cardColors(containerColor = cardBg),
                        border = androidx.compose.foundation.BorderStroke(
                            width = if (isSelected) 2.dp else 1.dp,
                            color = borderColor
                        ),
                        shape = RoundedCornerShape(16.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 4.dp else 1.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 12.dp)
                        ) {
                            Surface(
                                color = if (isSelected) accentColor.copy(alpha = 0.16f) else CreamBackground,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.size(44.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(text = healthGoalEmoji(option.key), fontSize = 20.sp)
                                }
                            }

                            Spacer(Modifier.width(12.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = option.title[language] ?: option.key,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) accentColor else DarkText
                                )
                                Spacer(Modifier.height(2.dp))
                                Text(
                                    text = option.description[language].orEmpty(),
                                    fontSize = 12.sp,
                                    color = DarkText.copy(alpha = 0.72f),
                                    lineHeight = 16.sp
                                )
                            }

                            Spacer(Modifier.width(10.dp))

                            Surface(
                                color = badgeBg,
                                shape = RoundedCornerShape(99.dp),
                                modifier = Modifier.size(28.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = if (isSelected) "✓" else "",
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))
            Button(
                onClick = { showSavedDialog = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange),
                shape = RoundedCornerShape(14.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Text(
                    text = if (activeGoalCount == 0) {
                        LocalizationHelper.getString("save", language)
                    } else {
                        "${LocalizationHelper.getString("save", language)} ($activeGoalCount)"
                    },
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }

    if (showSavedDialog) {
        AlertDialog(
            onDismissRequest = { onSaveGoal(serializedGoal) },
            containerColor = CardWhite,
            icon = { Text("🤖", fontSize = 36.sp) },
            text = {
                Text(
                    when (language) {
                        AppLanguage.TELUGU -> "💬 బాగుంది! భవిష్యత్తు వంటకాల కోసం మీ ఆరోగ్య లక్ష్యాన్ని ($localizedSelectedGoal) గుర్తుంచుకుంటాను."
                        AppLanguage.HINDI -> "💬 बढ़िया! मैं भविष्य की रेसिपी के लिए आपके स्वास्थ्य लक्ष्य ($localizedSelectedGoal) को याद रखूंगा।"
                        else -> "💬 Great! I'll remember your health goals ($localizedSelectedGoal) for future recommendations."
                    }
                )
            },
            confirmButton = {
                Button(
                    onClick = { onSaveGoal(serializedGoal) },
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange)
                ) {
                    Text("OK")
                }
            }
        )
    }
}

@Composable
fun ChatbotScreen(
    language: AppLanguage,
    onBack: () -> Unit,
    session: UserSessionState = UserSessionState(language = language),
    recipes: List<Recipe> = emptyList(),
    onLanguageSelected: ((AppLanguage) -> Unit)? = null
) {
    val context = LocalContext.current
    val haptics = LocalHapticFeedback.current
    val voiceAssistant = remember { VoiceAssistant(context) }
    DisposableEffect(Unit) { onDispose { voiceAssistant.shutdown() } }

    val allRecipes = remember(recipes) {
        recipes.ifEmpty {
            AssetRecipeLoader.cachedRecipes.ifEmpty {
                AssetRecipeLoader.loadAllRecipes(context)
            }
        }.ifEmpty { SampleRecipes.list }
    }

    val currentLanguage by rememberUpdatedState(language)
    var inputText by remember { mutableStateOf("") }
    var isSwapMode by remember { mutableStateOf(false) }
    var voiceRepliesEnabled by remember { mutableStateOf(true) }
    var lastDiscussedRecipe by remember { mutableStateOf<Recipe?>(null) }

    fun speakReply(text: String) {
        if (!voiceRepliesEnabled) return
        val spokenText = sanitizeSpeechText(text)
        if (spokenText.isNotBlank()) {
            voiceAssistant.speak(spokenText, currentLanguage)
        }
    }

    val speechTag = when (language) {
        AppLanguage.TELUGU -> "te-IN"
        AppLanguage.HINDI -> "hi-IN"
        else -> "en-IN"
    }

    fun buildSpeechIntent(): Intent {
        return Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, speechTag)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, speechTag)
            putExtra(RecognizerIntent.EXTRA_ONLY_RETURN_LANGUAGE_PREFERENCE, false)
            putExtra(
                RecognizerIntent.EXTRA_PROMPT,
                when (language) {
                    AppLanguage.TELUGU -> "వంటకం లేదా పదార్థం పేరు చెప్పండి..."
                    AppLanguage.HINDI -> "रेसिपी या सामग्री का नाम बोलें..."
                    else -> "Speak a dish or ingredient..."
                }
            )
        }
    }

    val speechLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val spoken = result.data
                ?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
                ?.firstOrNull()
                ?.trim()
            if (!spoken.isNullOrEmpty()) {
                inputText = spoken
            }
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            speechLauncher.launch(buildSpeechIntent())
        }
    }

    fun launchVoiceInput() {
        val hasPermission = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED

        if (hasPermission) {
            speechLauncher.launch(buildSpeechIntent())
        } else {
            permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    val messages = remember(language) {
        mutableStateListOf(
            ChatBubbleMessage(
                sender = "👨‍🍳",
                text = generateConversationalChefReply(
                    query = "hi",
                    language = language,
                    recipes = allRecipes,
                    lastDiscussedRecipe = null,
                    isSwapMode = false,
                    session = session.copy(language = language),
                    context = context
                ).text
            )
        )
    }
    val listState = rememberLazyListState()

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

    val quickPrompts = if (isSwapMode) {
        when (language) {
            AppLanguage.TELUGU -> listOf("గోంగూర", "పెరుగు", "పనీర్", "చింతపండు", "నెయ్యి")
            AppLanguage.HINDI -> listOf("पालक", "दही", "पनीर", "इमली", "घी")
            else -> listOf("Gongura", "Curd", "Paneer", "Tamarind", "Butter")
        }
    } else {
        when (language) {
            AppLanguage.TELUGU -> listOf("తెలుగు వంటకాలు", "చైనీస్ వంటకాలు", "ఉదయం టిఫిన్", "డయాబెటిస్ వంటకాలు", "బిర్యానీ")
            AppLanguage.HINDI -> listOf("तेलुगु रेसिपी", "चीनी रेसिपी", "सुबह का नाश्ता", "डायबिटीज रेसिपी", "बिरयानी")
            else -> listOf("Recommend telugu dishes", "Recommend chinese dishes", "Morning breakfasts", "I have diabetes recommend food", "biriyani")
        }
    }

    fun sendUserQuery(rawText: String) {
        val query = rawText.trim()
        if (query.isBlank()) return
        val activeLang = currentLanguage
        messages.add(ChatBubbleMessage(sender = "User", text = query))
        val result = generateConversationalChefReply(
            query = query,
            language = activeLang,
            recipes = allRecipes,
            lastDiscussedRecipe = lastDiscussedRecipe,
            isSwapMode = isSwapMode,
            session = session.copy(language = activeLang),
            context = context
        )
        lastDiscussedRecipe = result.activeRecipe
        messages.add(
            ChatBubbleMessage(
                sender = "👨‍🍳",
                text = result.text,
                youtubeSearchQuery = result.youtubeSearchQuery,
                candidateRecipes = result.candidateRecipes
            )
        )
        speakReply(result.text)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
    ) {
        CookMateTopBar(
            title = when (language) {
                AppLanguage.TELUGU -> "👨‍🍳 CookMate AI చెఫ్"
                AppLanguage.HINDI -> "👨‍🍳 CookMate AI शेफ"
                else -> "👨‍🍳 CookMate AI Chef"
            },
            onBack = onBack,
            currentLanguage = language,
            onLanguageSelected = onLanguageSelected
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = !isSwapMode,
                onClick = {
                    if (isSwapMode) {
                        isSwapMode = false
                        val modeText = when (currentLanguage) {
                            AppLanguage.TELUGU -> "🍲 వంటకాల & చాట్ మోడ్ ఆన్."
                            AppLanguage.HINDI -> "🍲 रेसिपी और चैट मोड चालू।"
                            else -> "🍲 Switched to Recipe & Chef Chat Mode."
                        }
                        messages.add(ChatBubbleMessage(sender = "👨‍🍳", text = modeText))
                        speakReply(modeText)
                    }
                },
                label = {
                    Text(
                        text = when (language) {
                            AppLanguage.TELUGU -> "🍲 వంటకాలు"
                            AppLanguage.HINDI -> "🍲 रेसिपी"
                            else -> "🍲 Recipes"
                        },
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.sp
                    )
                },
                modifier = Modifier.weight(1f)
            )
            FilterChip(
                selected = isSwapMode,
                onClick = {
                    if (!isSwapMode) {
                        isSwapMode = true
                        val modeText = when (currentLanguage) {
                            AppLanguage.TELUGU -> "🔄 ప్రత్యామ్నాయ పదార్థాల మోడ్ ఆన్. పదార్థం పేరు టైప్ చేయండి."
                            AppLanguage.HINDI -> "🔄 सामग्री विकल्प मोड चालू। सामग्री का नाम लिखें।"
                            else -> "🔄 Swap Mode Active. Type an ingredient name to see substitutes."
                        }
                        messages.add(ChatBubbleMessage(sender = "👨‍🍳", text = modeText))
                        speakReply(modeText)
                    }
                },
                label = {
                    Text(
                        text = when (language) {
                            AppLanguage.TELUGU -> "🔄 మార్పులు"
                            AppLanguage.HINDI -> "🔄 विकल्प"
                            else -> "🔄 Swaps"
                        },
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.sp
                    )
                },
                modifier = Modifier.weight(1f)
            )
            FilterChip(
                selected = voiceRepliesEnabled,
                onClick = {
                    haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    val next = !voiceRepliesEnabled
                    voiceRepliesEnabled = next
                    if (next) {
                        val onText = when (currentLanguage) {
                            AppLanguage.TELUGU -> "🔊 వాయిస్ సమాధానాలు ఆన్."
                            AppLanguage.HINDI -> "🔊 वॉइस रिप्लाई चालू।"
                            else -> "🔊 Voice replies ON."
                        }
                        messages.add(ChatBubbleMessage(sender = "👨‍🍳", text = onText))
                        voiceAssistant.speak(sanitizeSpeechText(onText), currentLanguage)
                    }
                },
                label = {
                    Text(
                        text = if (voiceRepliesEnabled) {
                            when (language) {
                                AppLanguage.TELUGU -> "🔊 వాయిస్ ఆన్"
                                AppLanguage.HINDI -> "🔊 वॉइस ऑन"
                                else -> "🔊 Voice ON"
                            }
                        } else {
                            when (language) {
                                AppLanguage.TELUGU -> "🔇 వాయిస్ ఆఫ్"
                                AppLanguage.HINDI -> "🔇 वॉइस ऑफ"
                                else -> "🔇 Voice OFF"
                            }
                        },
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.sp
                    )
                },
                modifier = Modifier.weight(1.1f)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(messages) { message ->
                    val isUser = message.sender == "User"
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
                    ) {
                        Card(
                            modifier = Modifier.widthIn(max = 320.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isUser) PrimaryOrange else CardWhite
                            ),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = if (isUser) message.text else "👨‍🍳 ${message.text}",
                                    color = if (isUser) Color.White else DarkText,
                                    fontSize = 14.sp
                                )

                                if (!isUser) {
                                    Spacer(Modifier.height(4.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.End
                                    ) {
                                        TextButton(
                                            onClick = {
                                                voiceAssistant.speak(
                                                    sanitizeSpeechText(message.text),
                                                    currentLanguage
                                                )
                                            },
                                            contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp)
                                        ) {
                                            Text(
                                                text = when (language) {
                                                    AppLanguage.TELUGU -> "🔊 వినండి"
                                                    AppLanguage.HINDI -> "🔊 सुनें"
                                                    else -> "🔊 Speak"
                                                },
                                                fontSize = 12.sp,
                                                color = RoboBlue
                                            )
                                        }
                                    }
                                }

                                if (!isUser && message.candidateRecipes.isNotEmpty()) {
                                    Spacer(Modifier.height(6.dp))
                                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        message.candidateRecipes.forEach { option ->
                                            val optionTitle = option.title[language]
                                                ?.takeIf { it.isNotBlank() }
                                                ?: option.title[AppLanguage.ENGLISH].orEmpty()
                                            OutlinedButton(
                                                onClick = {
                                                    lastDiscussedRecipe = option
                                                    val howToText = formatDatabaseHowToMake(option, currentLanguage)
                                                    messages.add(
                                                        ChatBubbleMessage(
                                                            sender = "👨‍🍳",
                                                            text = howToText
                                                        )
                                                    )
                                                    speakReply(howToText)
                                                },
                                                modifier = Modifier.fillMaxWidth(),
                                                shape = RoundedCornerShape(10.dp)
                                            ) {
                                                Text(
                                                    text = "🍲 $optionTitle (${option.rating}★ • ${option.prepTimeMins}m)",
                                                    color = DarkText,
                                                    fontSize = 13.sp,
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            }
                                        }
                                    }
                                }

                                if (!isUser && message.youtubeSearchQuery != null) {
                                    var ytQuery by remember(message.youtubeSearchQuery) {
                                        mutableStateOf(message.youtubeSearchQuery)
                                    }
                                    Spacer(Modifier.height(10.dp))
                                    OutlinedTextField(
                                        value = ytQuery,
                                        onValueChange = { ytQuery = it },
                                        singleLine = true,
                                        label = {
                                            Text(
                                                when (language) {
                                                    AppLanguage.TELUGU -> "YouTube లో వెతకండి"
                                                    AppLanguage.HINDI -> "YouTube पर खोजें"
                                                    else -> "Search on YouTube"
                                                },
                                                fontSize = 12.sp
                                            )
                                        },
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(10.dp)
                                    )
                                    Spacer(Modifier.height(6.dp))
                                    Button(
                                        onClick = {
                                            val encoded = Uri.encode(ytQuery.trim())
                                            val intent = Intent(
                                                Intent.ACTION_VIEW,
                                                Uri.parse("https://www.youtube.com/results?search_query=$encoded")
                                            )
                                            context.startActivity(intent)
                                        },
                                        modifier = Modifier.fillMaxWidth(),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Color(0xFFD32F2F)
                                        ),
                                        shape = RoundedCornerShape(10.dp)
                                    ) {
                                        Text(
                                            text = when (language) {
                                                AppLanguage.TELUGU -> "▶ YouTube లో వీడియో చూడండి"
                                                AppLanguage.HINDI -> "▶ YouTube पर वीडियो देखें"
                                                else -> "▶ Search Recipe on YouTube"
                                            },
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(6.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(quickPrompts) { prompt ->
                    AssistChip(
                        onClick = { sendUserQuery(prompt) },
                        label = { Text(prompt, fontSize = 12.sp) }
                    )
                }
            }

            Spacer(Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    placeholder = {
                        Text(
                            if (isSwapMode) {
                                when (language) {
                                    AppLanguage.TELUGU -> "పదార్థం పేరు టైప్ చేయండి..."
                                    AppLanguage.HINDI -> "सामग्री का नाम लिखें..."
                                    else -> "Enter missing ingredient..."
                                }
                            } else {
                                when (language) {
                                    AppLanguage.TELUGU -> "వంటకం పేరు లేదా రకం టైప్ చేయండి..."
                                    AppLanguage.HINDI -> "रेसिपी या प्रकार लिखें..."
                                    else -> "Type or speak a dish or category..."
                                }
                            }
                        )
                    },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                )
                Spacer(Modifier.width(4.dp))
                IconButton(
                    onClick = { launchVoiceInput() }
                ) {
                    Text("🎤", fontSize = 20.sp)
                }
                Spacer(Modifier.width(4.dp))
                Button(
                    onClick = {
                        sendUserQuery(inputText)
                        inputText = ""
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange)
                ) {
                    Text(
                        when (language) {
                            AppLanguage.TELUGU -> "పంపు"
                            AppLanguage.HINDI -> "भेजें"
                            else -> "Send"
                        }
                    )
                }
            }
        }
    }
}