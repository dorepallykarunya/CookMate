package com.cookmate.ui

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.LifecycleResumeEffect
import com.cookmate.ai.RecommendationEngine
import com.cookmate.database.AssetRecipeLoader
import com.cookmate.database.FavoritesStorage
import com.cookmate.model.AppLanguage
import com.cookmate.model.Recipe
import com.cookmate.model.UserSessionState
import com.cookmate.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun RecipeExploreScreen(
    session: UserSessionState,
    recipes: List<Recipe>,
    onUpdateSession: (UserSessionState) -> Unit,
    onSelectRecipe: (Recipe) -> Unit,
    onOpenChatbot: () -> Unit,
    onBack: () -> Unit,
    onLanguageSelected: ((AppLanguage) -> Unit)? = null
) {
    val context = LocalContext.current
    val lang = session.language
    var searchQuery by remember { mutableStateOf("") }
    var showFilterSheet by remember { mutableStateOf(false) }

    val effectiveRecipes = remember(recipes) {
        recipes.ifEmpty {
            AssetRecipeLoader.cachedRecipes.ifEmpty {
                AssetRecipeLoader.loadAllRecipes(context)
            }
        }
    }

    // Favorites state
    var favoriteIds by remember { mutableStateOf<Set<String>>(FavoritesStorage.getFavoriteIds(context)) }
    var showSavedOnly by remember { mutableStateOf(false) }

    // Refresh favorites whenever returning to this screen
    LifecycleResumeEffect(Unit) {
        favoriteIds = FavoritesStorage.getFavoriteIds(context)
        onPauseOrDispose { }
    }

    val filteredRecipes = remember(session, effectiveRecipes, searchQuery, favoriteIds, showSavedOnly) {
        val baseList = RecommendationEngine.filterAndScoreRecipes(effectiveRecipes, session, searchQuery)
        if (showSavedOnly) {
            baseList.filter { (recipe, _) -> recipe.id in favoriteIds }
        } else {
            baseList
        }
    }

    val activeHealthGoal = when {
        session.healthCondition.isNotBlank() &&
                session.healthCondition != "None" &&
                session.healthCondition != "No Preference" -> session.healthCondition
        session.longTermHealthGoal.isNotBlank() &&
                session.longTermHealthGoal != "None" &&
                session.longTermHealthGoal != "No Preference" -> session.longTermHealthGoal
        else -> null
    }

    val activeFilterCount = listOfNotNull(
        session.dietFilter.takeIf { it != "All" },
        session.mealType.takeIf { it != "All" },
        session.spiceLevel.takeIf { it != "All" },
        activeHealthGoal,
        session.selectedCuisine.takeIf { it != "All" },
        "Saved".takeIf { showSavedOnly }
    ).size + session.allergies.size

    Scaffold(
        containerColor = CreamBackground,
        topBar = {
            CookMateTopBar(
                title = when (lang) {
                    AppLanguage.TELUGU -> "వంటకాలను అన్వేషించండి"
                    AppLanguage.HINDI -> "व्यंजन खोजें"
                    else -> "Explore Recipes"
                },
                onBack = onBack,
                currentLanguage = lang,
                onLanguageSelected = onLanguageSelected ?: { newLang ->
                    onUpdateSession(session.copy(language = newLang))
                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onOpenChatbot,
                containerColor = RoboBlue,
                contentColor = Color.White
            ) {
                Text("🤖 Ask CookMate AI")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // 1. Sticky Top Search & Filter Header
            Surface(
                color = CardWhite,
                shadowElevation = 4.dp
            ) {
                Column(modifier = Modifier.padding(top = 12.dp, bottom = 10.dp)) {
                    // Search Bar
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = {
                            Text(
                                when (lang) {
                                    AppLanguage.TELUGU -> "వంటకాలు లేదా పదార్థాలు వెతకండి..."
                                    AppLanguage.HINDI -> "रेसिपी या सामग्री खोजें..."
                                    else -> "Search recipes or ingredients (e.g., Chicken, Rice)..."
                                }
                            )
                        },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(Modifier.height(10.dp))

                    // Row 1: Primary Quick Filters + Saved Tab
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        item {
                            FilterChip(
                                selected = showSavedOnly,
                                onClick = {
                                    favoriteIds = FavoritesStorage.getFavoriteIds(context)
                                    showSavedOnly = !showSavedOnly
                                },
                                label = {
                                    Text(
                                        when (lang) {
                                            AppLanguage.TELUGU -> "❤️ సేవ్ (${favoriteIds.size})"
                                            AppLanguage.HINDI -> "❤️ सेव (${favoriteIds.size})"
                                            else -> "❤️ Saved (${favoriteIds.size})"
                                        },
                                        fontWeight = if (showSavedOnly) FontWeight.Bold else FontWeight.Normal
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color(0xFFD32F2F),
                                    selectedLabelColor = Color.White
                                )
                            )
                        }

                        item {
                            FilterChip(
                                selected = activeFilterCount > 0,
                                onClick = { showFilterSheet = true },
                                label = {
                                    Text(
                                        if (activeFilterCount > 0) "🎛️ Filters ($activeFilterCount)"
                                        else "🎛️ Filters"
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = PrimaryOrange,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }

                        item {
                            val isVeg = session.dietFilter == "Veg"
                            FilterChip(
                                selected = isVeg,
                                onClick = {
                                    onUpdateSession(session.copy(dietFilter = if (isVeg) "All" else "Veg"))
                                },
                                label = { Text("🟢 Veg") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color(0xFF2E7D32),
                                    selectedLabelColor = Color.White
                                )
                            )
                        }

                        item {
                            val isNonVeg = session.dietFilter == "Non-Veg"
                            FilterChip(
                                selected = isNonVeg,
                                onClick = {
                                    onUpdateSession(session.copy(dietFilter = if (isNonVeg) "All" else "Non-Veg"))
                                },
                                label = { Text("🔴 Non-Veg") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color(0xFFC62828),
                                    selectedLabelColor = Color.White
                                )
                            )
                        }

                        val meals = listOf("Breakfast", "Lunch", "Dinner", "Snacks")
                        items(meals) { meal ->
                            val selected = session.mealType == meal
                            FilterChip(
                                selected = selected,
                                onClick = {
                                    onUpdateSession(session.copy(mealType = if (selected) "All" else meal))
                                },
                                label = { Text(meal) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = PrimaryOrange,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }

                        val spices = listOf("Spicy", "Less Spicy")
                        items(spices) { spice ->
                            val selected = session.spiceLevel == spice
                            FilterChip(
                                selected = selected,
                                onClick = {
                                    onUpdateSession(session.copy(spiceLevel = if (selected) "All" else spice))
                                },
                                label = { Text(if (spice == "Spicy") "🌶️ Spicy" else "🌿 Less Spicy") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = PrimaryOrange,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }

                        item {
                            FilterChip(
                                selected = session.allergies.isNotEmpty(),
                                onClick = { showFilterSheet = true },
                                label = {
                                    Text(
                                        if (session.allergies.isEmpty()) "⚠️ Allergy"
                                        else "⚠️ No ${session.allergies.joinToString()}"
                                    )
                                }
                            )
                        }
                        item {
                            FilterChip(
                                selected = activeHealthGoal != null,
                                onClick = { showFilterSheet = true },
                                label = {
                                    Text(
                                        if (activeHealthGoal == null) "❤️ Health"
                                        else "❤️ $activeHealthGoal"
                                    )
                                }
                            )
                        }
                    }

                    // Row 2: Cuisine Chips (Including SampleRecipes Cuisines)
                    val cuisines = listOf(
                        "All",
                        "Telugu",
                        "Tamil Nadu",
                        "Maharashtra",
                        "North Indian",
                        "Chinese",
                        "Continental",
                        "International",
                        "Street Food",
                        "World Street Food"
                    )
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(cuisines) { cuisine ->
                            val selected = session.selectedCuisine == cuisine
                            AssistChip(
                                onClick = {
                                    onUpdateSession(
                                        session.copy(
                                            selectedCuisine = cuisine,
                                            selectedRegion = "All"
                                        )
                                    )
                                },
                                label = {
                                    Text(
                                        text = if (cuisine == "All") "All Cuisines" else cuisine,
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                                        color = if (selected) PrimaryOrange else DarkText
                                    )
                                },
                                border = BorderStroke(
                                    width = 1.dp,
                                    color = if (selected) PrimaryOrange else Color.LightGray
                                )
                            )
                        }
                    }

                    // Row 3 (Conditional): Telugu Regions
                    if (session.selectedCuisine == "Telugu") {
                        val regions = listOf("All", "Telangana", "Andhra", "Godavari", "Rayalaseema")
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(regions) { region ->
                                val selected = session.selectedRegion == region
                                FilterChip(
                                    selected = selected,
                                    onClick = { onUpdateSession(session.copy(selectedRegion = region)) },
                                    label = { Text(if (region == "All") "All Telugu Regions" else region) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = RoboBlue,
                                        selectedLabelColor = Color.White
                                    )
                                )
                            }
                        }
                    }
                }
            }

            // 2. Results Count & Clear All
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (showSavedOnly) {
                        when (lang) {
                            AppLanguage.TELUGU -> "❤️ సేవ్ చేసిన వంటకాలు (${filteredRecipes.size})"
                            AppLanguage.HINDI -> "❤️ सेव की गई रेसिपी (${filteredRecipes.size})"
                            else -> "❤️ Saved Recipes (${filteredRecipes.size})"
                        }
                    } else {
                        "${filteredRecipes.size} Recipes Found"
                    },
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )
                if (activeFilterCount > 0) {
                    Text(
                        text = "Clear All",
                        color = PrimaryOrange,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable {
                            showSavedOnly = false
                            onUpdateSession(
                                session.copy(
                                    selectedCuisine = "All",
                                    selectedRegion = "All",
                                    dietFilter = "All",
                                    mealType = "All",
                                    spiceLevel = "All",
                                    healthCondition = "None",
                                    longTermHealthGoal = "No Preference",
                                    allergies = emptySet(),
                                    availableIngredients = emptySet()
                                )
                            )
                        }
                    )
                }
            }

            // 3. Recipe Feed Cards
            if (filteredRecipes.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(if (showSavedOnly) "🤍" else "🤖", fontSize = 48.sp)
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = if (showSavedOnly) {
                                when (lang) {
                                    AppLanguage.TELUGU -> "ఇంకా ఏ వంటకాలు సేవ్ చేయబడలేదు."
                                    AppLanguage.HINDI -> "अभी तक कोई रेसिपी सेव नहीं की गई है।"
                                    else -> "No saved recipes yet."
                                }
                            } else {
                                "No recipes match your exact filters."
                            },
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Text(
                            text = if (showSavedOnly) {
                                when (lang) {
                                    AppLanguage.TELUGU -> "ఏదైనా వంటకంపై 🤍 నొక్కండి లేదా వంటకం పూర్తి చేసి సేవ్ చేయండి!"
                                    AppLanguage.HINDI -> "किसी भी रेसिपी पर 🤍 टैप करें या रेसिपी पूरी करके सेव करें!"
                                    else -> "Tap 🤍 on any recipe card or complete a recipe to save it!"
                                }
                            } else {
                                "Try clearing some filters or ask CookMate AI!"
                            },
                            color = DarkText.copy(alpha = 0.7f)
                        )
                    }
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 80.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredRecipes, key = { it.first.id }) { (recipe, matchPercent) ->
                        val isSaved = recipe.id in favoriteIds
                        RecipeFeedCard(
                            recipe = recipe,
                            matchPercent = matchPercent,
                            session = session,
                            activeHealthGoal = activeHealthGoal,
                            isSaved = isSaved,
                            onToggleSave = {
                                favoriteIds = FavoritesStorage.toggleFavorite(context, recipe.id)
                            },
                            onClick = { onSelectRecipe(recipe) }
                        )
                    }
                }
            }
        }
    }

    // 4. Bottom Sheet for Allergies, Health Conditions & Pantry Ingredients
    if (showFilterSheet) {
        ModalBottomSheet(
            onDismissRequest = { showFilterSheet = false },
            containerColor = CardWhite
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp)
            ) {
                Text("Customize Safety & Health Filters", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(14.dp))

                Text("⚠️ Exclude Allergies", fontWeight = FontWeight.Bold, color = PrimaryOrange)
                val allergens = listOf("Peanuts", "Milk", "Egg", "Soy", "Gluten", "Nuts")
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    allergens.forEach { item ->
                        val selected = item in session.allergies
                        FilterChip(
                            selected = selected,
                            onClick = {
                                val updated = if (selected) session.allergies - item else session.allergies + item
                                onUpdateSession(session.copy(allergies = updated))
                            },
                            label = { Text(item) }
                        )
                    }
                }

                Spacer(Modifier.height(14.dp))

                Text("❤️ Health Condition (Auto-adjusts steps)", fontWeight = FontWeight.Bold, color = PrimaryOrange)
                val conditions = listOf("None", "Diabetic", "BP High-Low", "Heart", "Cholesterol")
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    conditions.forEach { cond ->
                        FilterChip(
                            selected = session.healthCondition == cond,
                            onClick = {
                                onUpdateSession(
                                    session.copy(
                                        healthCondition = cond,
                                        longTermHealthGoal = if (cond == "None") "No Preference" else cond
                                    )
                                )
                            },
                            label = { Text(cond) }
                        )
                    }
                }

                Spacer(Modifier.height(14.dp))

                Text("🧺 Ingredients You Have", fontWeight = FontWeight.Bold, color = PrimaryOrange)
                val ingredients = listOf("Chicken", "Egg", "Rice", "Onion", "Tomato", "Gongura", "Peanuts", "Garlic")
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ingredients.forEach { ing ->
                        val selected = ing in session.availableIngredients
                        FilterChip(
                            selected = selected,
                            onClick = {
                                val updated = if (selected) session.availableIngredients - ing else session.availableIngredients + ing
                                onUpdateSession(session.copy(availableIngredients = updated))
                            },
                            label = { Text(ing) }
                        )
                    }
                }

                Spacer(Modifier.height(20.dp))
                Button(
                    onClick = { showFilterSheet = false },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Apply Filters (${filteredRecipes.size} Recipes)")
                }
                Spacer(Modifier.height(20.dp))
            }
        }
    }
}

@Composable
private fun RecipeFeedCard(
    recipe: Recipe,
    matchPercent: Int,
    session: UserSessionState,
    activeHealthGoal: String?,
    isSaved: Boolean,
    onToggleSave: () -> Unit,
    onClick: () -> Unit
) {
    val lang = session.language
    val dotColor = if (recipe.isVeg) Color(0xFF2E7D32) else Color(0xFFC62828)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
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
                    Text(
                        text = recipe.title[lang].orEmpty().ifBlank { recipe.title[AppLanguage.ENGLISH].orEmpty() },
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkText
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        color = Color(0xFF2E7D32),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "${recipe.rating} ★",
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    Spacer(Modifier.width(6.dp))
                    IconButton(
                        onClick = onToggleSave,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Text(
                            text = if (isSaved) "❤️" else "🤍",
                            fontSize = 18.sp
                        )
                    }
                }
            }

            Spacer(Modifier.height(6.dp))
            Text(
                text = "${recipe.cuisine}${recipe.region?.let { " • $it" } ?: ""} • ${recipe.mealType} • ${recipe.prepTimeMins} mins • ${recipe.baseSpice}",
                fontSize = 13.sp,
                color = DarkText.copy(alpha = 0.7f)
            )

            Spacer(Modifier.height(8.dp))
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = when (lang) {
                        AppLanguage.TELUGU -> "🤖 రోబో: $matchPercent% సరిపోతుంది"
                        AppLanguage.HINDI -> "🤖 रोबो: $matchPercent% मैच"
                        else -> "🤖 Robo: $matchPercent% match"
                    },
                    color = RoboBlue,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp
                )
                if (activeHealthGoal != null) {
                    Text(
                        text = "✓ $activeHealthGoal Adjusted",
                        color = PrimaryOrange,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}