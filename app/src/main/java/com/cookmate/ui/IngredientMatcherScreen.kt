package com.cookmate.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cookmate.database.AssetRecipeLoader
import com.cookmate.model.AppLanguage
import com.cookmate.model.Recipe
import com.cookmate.model.UserSessionState
import com.cookmate.ui.theme.*

data class IngredientMatchResult(
    val recipe: Recipe,
    val matchedIngredients: List<String>,
    val missingIngredients: List<String>,
    val usesExpiringItem: Boolean,
    val matchPercent: Int,
    val estimatedCostRs: Int
)

private fun localizeIngredient(item: String, lang: AppLanguage): String {
    if (lang == AppLanguage.ENGLISH) return item
    return when (item.lowercase()) {
        "peanuts" -> if (lang == AppLanguage.TELUGU) "పల్లీలు" else "मूंगफली"
        "dal" -> if (lang == AppLanguage.TELUGU) "పప్పు" else "दाल"
        else -> AssetRecipeLoader.localizeIngredients(listOf(item), lang).firstOrNull() ?: item
    }
}

private fun recipeHasMainElement(
    recipe: Recipe,
    mainElement: String?,
    lang: AppLanguage
): Boolean {
    val target = mainElement?.trim()?.lowercase().orEmpty()
    if (target.isEmpty()) return true

    val localizedTarget = localizeIngredient(mainElement.orEmpty(), lang).trim().lowercase()
    val candidates = recipe.ingredients +
            AssetRecipeLoader.getLocalizedIngredients(recipe, lang) +
            recipe.title.values

    return candidates.any { candidate ->
        val c = candidate.lowercase()
        c.contains(target) ||
                target.contains(c) ||
                (localizedTarget.isNotEmpty() && (c.contains(localizedTarget) || localizedTarget.contains(c)))
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun IngredientMatcherScreen(
    session: UserSessionState,
    recipes: List<Recipe>,
    onUpdateSession: (UserSessionState) -> Unit,
    onSelectRecipe: (Recipe, List<String>) -> Unit,
    onBack: () -> Unit
) {
    val lang = session.language
    val haptics = LocalHapticFeedback.current
    var customIngredient by remember { mutableStateOf("") }
    var expiringIngredients by remember { mutableStateOf(setOf<String>()) }
    var mainElement by remember { mutableStateOf<String?>(null) }
    var showMainElementPicker by remember { mutableStateOf(false) }
    var maxTimeMins by remember { mutableIntStateOf(60) }
    var budgetOnly by remember { mutableStateOf(false) }

    val pantryStaples = remember {
        mutableStateListOf(
            "Chicken", "Egg", "Rice", "Onion", "Tomato", "Potato",
            "Paneer", "Spinach", "Gongura", "Peanuts", "Garlic", "Ginger", "Curd", "Dal"
        )
    }

    val mainElementCandidates = remember(session.availableIngredients, pantryStaples.size) {
        if (session.availableIngredients.isNotEmpty()) {
            session.availableIngredients.distinct()
        } else {
            pantryStaples.distinct()
        }
    }

    val recommendations = remember(
        session.availableIngredients,
        session.allergies,
        session.dietFilter,
        expiringIngredients,
        mainElement,
        maxTimeMins,
        budgetOnly,
        recipes,
        lang
    ) {
        val haveLower = session.availableIngredients.map { it.lowercase() }.toSet()
        val expiringLower = expiringIngredients.map { it.lowercase() }.toSet()
        val heroKeywords = setOf(
            "chicken", "mutton", "fish", "prawn", "egg", "paneer",
            "mushroom", "gongura", "sorrel", "spinach", "palak", "potato", "dal"
        )

        recipes
            .filter { recipe ->
                val dietOk = when (session.dietFilter) {
                    "Veg" -> recipe.isVeg
                    "Non-Veg" -> !recipe.isVeg
                    else -> true
                }
                val allergyOk = recipe.allergens.none { it in session.allergies }
                val mainElementOk = recipeHasMainElement(recipe, mainElement, lang)
                val timeOk = recipe.prepTimeMins <= maxTimeMins
                val estCost = if (recipe.isVeg) 60 + (recipe.ingredients.size * 10) else 140 + (recipe.ingredients.size * 15)
                val budgetOk = !budgetOnly || estCost <= 120
                dietOk && allergyOk && mainElementOk && timeOk && budgetOk
            }
            .map { recipe ->
                val recipeIngs = recipe.ingredients.ifEmpty { listOf("Onion", "Tomato") }
                val matched = recipeIngs.filter { ing ->
                    haveLower.any { h -> ing.lowercase().contains(h) || h.contains(ing.lowercase()) }
                }
                val missing = recipeIngs - matched.toSet()
                val usesExpiring = recipeIngs.any { ing ->
                    expiringLower.any { e -> ing.lowercase().contains(e) }
                }

                val totalWeight = recipeIngs.sumOf { ing ->
                    if (heroKeywords.any { k -> ing.lowercase().contains(k) }) 3 else 1
                }.coerceAtLeast(1)

                val matchedWeight = matched.sumOf { ing ->
                    if (heroKeywords.any { k -> ing.lowercase().contains(k) }) 3 else 1
                }

                val enTitleLower = recipe.title[AppLanguage.ENGLISH].orEmpty().lowercase()
                val matchesSelectedHeroInTitle = haveLower.any { h ->
                    h in heroKeywords && enTitleLower.contains(h)
                }

                val basePct = if (haveLower.isEmpty()) 50
                else ((matchedWeight.toFloat() / totalWeight) * 100).toInt()

                val bonus = (if (usesExpiring) 20 else 0) + (if (matchesSelectedHeroInTitle) 25 else 0)
                val finalPct = (basePct + bonus).coerceIn(10, 100)
                val estCost = if (recipe.isVeg) 60 + (recipeIngs.size * 10) else 140 + (recipeIngs.size * 15)

                IngredientMatchResult(
                    recipe = recipe,
                    matchedIngredients = matched,
                    missingIngredients = missing,
                    usesExpiringItem = usesExpiring,
                    matchPercent = finalPct,
                    estimatedCostRs = estCost
                )
            }
            .sortedWith(
                compareByDescending<IngredientMatchResult> { it.matchPercent }
                    .thenByDescending { it.usesExpiringItem }
                    .thenByDescending { it.matchedIngredients.size }
                    .thenBy { it.missingIngredients.size }
            )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
    ) {
        CookMateTopBar(
            title = when (lang) {
                AppLanguage.TELUGU -> "🧺 పదార్థాల ద్వారా వంటకాలు"
                AppLanguage.HINDI -> "🧺 सामग्री से रेसिपी खोजें"
                else -> "🧺 Cook With Your Ingredients"
            },
            onBack = onBack
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 1. Pantry Selection + Food Waste Expiry Tagging
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = when (lang) {
                                    AppLanguage.TELUGU -> "1. మీ దగ్గర ఉన్న పదార్థాలను ఎంచుకోండి (${session.availableIngredients.size} ఎంచుకున్నారు)"
                                    AppLanguage.HINDI -> "1. उपलब्ध सामग्री चुनें (${session.availableIngredients.size} चुने गए)"
                                    else -> "1. Select Ingredients You Have (${session.availableIngredients.size} selected)"
                                },
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = DarkText,
                                modifier = Modifier.weight(1f)
                            )

                            if (session.availableIngredients.isNotEmpty() || mainElement != null) {
                                TextButton(
                                    onClick = {
                                        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        expiringIngredients = emptySet<String>()
                                        mainElement = null
                                        onUpdateSession(session.copy(availableIngredients = emptySet<String>()))
                                    }
                                ) {
                                    Text(
                                        text = when (lang) {
                                            AppLanguage.TELUGU -> "క్లియర్"
                                            AppLanguage.HINDI -> "साफ़ करें"
                                            else -> "Clear"
                                        },
                                        color = PrimaryOrange,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }
                        Spacer(Modifier.height(8.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            OutlinedTextField(
                                value = customIngredient,
                                onValueChange = { customIngredient = it },
                                placeholder = {
                                    Text(
                                        when (lang) {
                                            AppLanguage.TELUGU -> "పదార్థం జోడించండి (ఉదా. Mushroom)..."
                                            AppLanguage.HINDI -> "सामग्री जोड़ें (जैसे Mushroom)..."
                                            else -> "Add item (e.g., Mushroom, Bread)..."
                                        }
                                    )
                                },
                                singleLine = true,
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(10.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Button(
                                onClick = {
                                    val clean = customIngredient.trim().replaceFirstChar { it.uppercase() }
                                    if (clean.isNotBlank()) {
                                        if (clean !in pantryStaples) pantryStaples.add(0, clean)
                                        onUpdateSession(
                                            session.copy(availableIngredients = session.availableIngredients + clean)
                                        )
                                        customIngredient = ""
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange)
                            ) {
                                Text(
                                    when (lang) {
                                        AppLanguage.TELUGU -> "జోడించు"
                                        AppLanguage.HINDI -> "जोड़ें"
                                        else -> "Add"
                                    }
                                )
                            }
                        }

                        Spacer(Modifier.height(10.dp))

                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            pantryStaples.forEach { item ->
                                val selected = item in session.availableIngredients
                                val displayLabel = localizeIngredient(item, lang)
                                FilterChip(
                                    selected = selected,
                                    onClick = {
                                        val updated = if (selected) {
                                            expiringIngredients = expiringIngredients - item
                                            if (mainElement.equals(item, ignoreCase = true)) {
                                                mainElement = null
                                            }
                                            session.availableIngredients - item
                                        } else {
                                            session.availableIngredients + item
                                        }
                                        onUpdateSession(session.copy(availableIngredients = updated))
                                    },
                                    label = { Text(if (selected) "✓ $displayLabel" else displayLabel) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = PrimaryOrange,
                                        selectedLabelColor = Color.White
                                    )
                                )
                            }
                        }

                        if (showMainElementPicker || mainElement != null) {
                            Spacer(Modifier.height(12.dp))
                            Text(
                                text = when (lang) {
                                    AppLanguage.TELUGU -> "⭐ ప్రధాన పదార్థం ఎంచుకోండి (మిగిలిన వంటకాలను తొలగిస్తుంది):"
                                    AppLanguage.HINDI -> "⭐ मुख्य सामग्री चुनें (बाकी रेसिपी हटा दी जाएंगी):"
                                    else -> "⭐ Choose Main Element (Removes recipes without it):"
                                },
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = PrimaryOrange
                            )
                            Spacer(Modifier.height(6.dp))
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                item {
                                    FilterChip(
                                        selected = mainElement == null,
                                        onClick = {
                                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                            mainElement = null
                                        },
                                        label = {
                                            Text(
                                                when (lang) {
                                                    AppLanguage.TELUGU -> "అన్నీ"
                                                    AppLanguage.HINDI -> "सभी"
                                                    else -> "All"
                                                }
                                            )
                                        },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = PrimaryOrange,
                                            selectedLabelColor = Color.White
                                        )
                                    )
                                }
                                items(mainElementCandidates) { candidate ->
                                    val isChosenMain = mainElement?.equals(candidate, ignoreCase = true) == true
                                    val displayCandidate = localizeIngredient(candidate, lang)
                                    FilterChip(
                                        selected = isChosenMain,
                                        onClick = {
                                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                            mainElement = if (isChosenMain) null else candidate
                                        },
                                        label = {
                                            Text(if (isChosenMain) "⭐ $displayCandidate" else displayCandidate)
                                        },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = PrimaryOrange,
                                            selectedLabelColor = Color.White
                                        )
                                    )
                                }
                            }
                        }

                        // 2. Expiry-Based Food Waste Management
                        if (session.availableIngredients.isNotEmpty()) {
                            Spacer(Modifier.height(12.dp))
                            Text(
                                text = when (lang) {
                                    AppLanguage.TELUGU -> "♻️ త్వరగా పాడయ్యే పదార్థాలను నొక్కండి (ముందుగా వండే వంటకాలు చూపిస్తుంది):"
                                    AppLanguage.HINDI -> "♻️ जल्दी खराब होने वाली सामग्री चुनें (जीरो-वेस्ट रेसिपी पहले दिखेंगी):"
                                    else -> "♻️ Tap ingredients expiring soon (Prioritizes zero-waste recipes):"
                                },
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF2E7D32)
                            )
                            Spacer(Modifier.height(6.dp))
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(session.availableIngredients.toList()) { ing ->
                                    val isExpiring = ing in expiringIngredients
                                    val displayIng = localizeIngredient(ing, lang)
                                    FilterChip(
                                        selected = isExpiring,
                                        onClick = {
                                            expiringIngredients = if (isExpiring) expiringIngredients - ing
                                            else expiringIngredients + ing
                                        },
                                        label = {
                                            Text(
                                                when (lang) {
                                                    AppLanguage.TELUGU -> if (isExpiring) "⏳ $displayIng (త్వరలో పాడవుతుంది)" else "$displayIng గుర్తించు"
                                                    AppLanguage.HINDI -> if (isExpiring) "⏳ $displayIng (जल्द खराब)" else "$displayIng चुनें"
                                                    else -> if (isExpiring) "⏳ $displayIng (Expiring)" else "Mark $displayIng Expiring"
                                                }
                                            )
                                        },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = Color(0xFF2E7D32),
                                            selectedLabelColor = Color.White
                                        )
                                    )
                                }
                            }
                        }

                        // 3. Main Element Button, Cooking Time & Budget Controls
                        Spacer(Modifier.height(12.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            FilterChip(
                                selected = mainElement != null || showMainElementPicker,
                                onClick = {
                                    haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    if (mainElement != null) {
                                        mainElement = null
                                        showMainElementPicker = false
                                    } else {
                                        showMainElementPicker = !showMainElementPicker
                                    }
                                },
                                label = {
                                    val activeMainLabel = mainElement?.let { localizeIngredient(it, lang) }
                                    Text(
                                        when {
                                            activeMainLabel != null -> "⭐ $activeMainLabel ✕"
                                            lang == AppLanguage.TELUGU -> "⭐ ప్రధాన పదార్థం"
                                            lang == AppLanguage.HINDI -> "⭐ मुख्य तत्व"
                                            else -> "⭐ Main Element"
                                        }
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = PrimaryOrange,
                                    selectedLabelColor = Color.White
                                )
                            )
                            val timeOptions = listOf(
                                15 to when (lang) {
                                    AppLanguage.TELUGU -> "≤15 నిమి"
                                    AppLanguage.HINDI -> "≤15 मि"
                                    else -> "≤15m"
                                },
                                30 to when (lang) {
                                    AppLanguage.TELUGU -> "≤30 నిమి"
                                    AppLanguage.HINDI -> "≤30 मि"
                                    else -> "≤30m"
                                },
                                60 to when (lang) {
                                    AppLanguage.TELUGU -> "ఏ సమయమైనా"
                                    AppLanguage.HINDI -> "कोई भी समय"
                                    else -> "Any Time"
                                }
                            )
                            timeOptions.forEach { (mins, label) ->
                                FilterChip(
                                    selected = maxTimeMins == mins,
                                    onClick = { maxTimeMins = mins },
                                    label = { Text("⏱️ $label") }
                                )
                            }
                            FilterChip(
                                selected = budgetOnly,
                                onClick = { budgetOnly = !budgetOnly },
                                label = {
                                    Text(
                                        when (lang) {
                                            AppLanguage.TELUGU -> "💰 బడ్జెట్"
                                            AppLanguage.HINDI -> "💰 बजट"
                                            else -> "💰 Budget"
                                        }
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = RoboBlue,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }
                }
            }

            // Results Header
            item {
                Text(
                    text = when (lang) {
                        AppLanguage.TELUGU -> "సిఫార్సు చేసిన వంటకాలు (${recommendations.size} సరిపోలాయి)"
                        AppLanguage.HINDI -> "अनुशंसित व्यंजन (${recommendations.size} मैच)"
                        else -> "Recommended Dishes (${recommendations.size} Matches)"
                    },
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp,
                    color = DarkText
                )
            }

            // Matched Recipe Cards with Animated Match Bar
            items(recommendations.take(40)) { item ->
                val recipe = item.recipe
                val dotColor = if (recipe.isVeg) Color(0xFF2E7D32) else Color(0xFFC62828)
                val title = recipe.title[lang] ?: recipe.title[AppLanguage.ENGLISH].orEmpty()
                val animatedProgress by animateFloatAsState(
                    targetValue = (item.matchPercent / 100f).coerceIn(0f, 1f),
                    label = "matchProgress"
                )
                val matchBarColor = when {
                    item.matchPercent >= 75 -> Color(0xFF2E7D32)
                    item.matchPercent >= 45 -> PrimaryOrange
                    else -> RoboBlue
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelectRecipe(recipe, item.missingIngredients) },
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                Box(
                                    modifier = Modifier
                                        .size(18.dp)
                                        .border(1.5.dp, dotColor, RoundedCornerShape(3.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(9.dp)
                                            .clip(CircleShape)
                                            .background(dotColor)
                                    )
                                }
                                Spacer(Modifier.width(8.dp))
                                Text(title, fontWeight = FontWeight.Bold, fontSize = 17.sp, color = DarkText)
                            }
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = when (lang) {
                                    AppLanguage.TELUGU -> "${item.matchPercent}%"
                                    AppLanguage.HINDI -> "${item.matchPercent}%"
                                    else -> "${item.matchPercent}%"
                                },
                                color = matchBarColor,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }

                        Spacer(Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = { animatedProgress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(99.dp)),
                            color = matchBarColor,
                            trackColor = matchBarColor.copy(alpha = 0.16f)
                        )

                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = when (lang) {
                                AppLanguage.TELUGU -> "${recipe.cuisine} • ${recipe.prepTimeMins} నిమిషాలు • సుమారు ₹${item.estimatedCostRs}"
                                AppLanguage.HINDI -> "${recipe.cuisine} • ${recipe.prepTimeMins} मिनट • लगभग ₹${item.estimatedCostRs}"
                                else -> "${recipe.cuisine} • ${recipe.prepTimeMins} mins • Est. ₹${item.estimatedCostRs}"
                            },
                            fontSize = 12.sp,
                            color = DarkText.copy(alpha = 0.7f)
                        )

                        if (item.usesExpiringItem) {
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = when (lang) {
                                    AppLanguage.TELUGU -> "♻️ జీరో-వేస్ట్ ఎంపిక: త్వరగా పాడయ్యే పదార్థాలను ఉపయోగిస్తుంది!"
                                    AppLanguage.HINDI -> "♻️ जीरो-वेस्ट पसंद: जल्द खराब होने वाली सामग्री का उपयोग करता है!"
                                    else -> "♻️ Zero-Waste Pick: Uses your expiring ingredients!"
                                },
                                color = Color(0xFF2E7D32),
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }

                        Spacer(Modifier.height(8.dp))
                        val haveText = item.matchedIngredients.joinToString { localizeIngredient(it, lang) }
                            .ifEmpty {
                                when (lang) {
                                    AppLanguage.TELUGU -> "ఏదీ ఎంచుకోలేదు"
                                    AppLanguage.HINDI -> "कुछ नहीं चुना"
                                    else -> "None selected"
                                }
                            }
                        Text(
                            text = when (lang) {
                                AppLanguage.TELUGU -> "✅ ఉన్నవి (${item.matchedIngredients.size}): $haveText"
                                AppLanguage.HINDI -> "✅ उपलब्ध (${item.matchedIngredients.size}): $haveText"
                                else -> "✅ Have (${item.matchedIngredients.size}): $haveText"
                            },
                            fontSize = 13.sp,
                            color = Color(0xFF2E7D32)
                        )

                        val missingText = item.missingIngredients.joinToString { localizeIngredient(it, lang) }
                        Text(
                            text = if (item.missingIngredients.isEmpty()) {
                                when (lang) {
                                    AppLanguage.TELUGU -> "🎉 అన్ని పదార్థాలు అందుబాటులో ఉన్నాయి!"
                                    AppLanguage.HINDI -> "🎉 सभी सामग्री उपलब्ध हैं!"
                                    else -> "🎉 All ingredients available!"
                                }
                            } else {
                                when (lang) {
                                    AppLanguage.TELUGU -> "🛒 లేనివి (${item.missingIngredients.size}): $missingText"
                                    AppLanguage.HINDI -> "🛒 कम सामग्री (${item.missingIngredients.size}): $missingText"
                                    else -> "🛒 Missing (${item.missingIngredients.size}): $missingText"
                                }
                            },
                            fontSize = 13.sp,
                            color = if (item.missingIngredients.isEmpty()) Color(0xFF2E7D32) else Color(0xFFC62828),
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}