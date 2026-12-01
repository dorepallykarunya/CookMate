package com.cookmate.ui

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LifecycleResumeEffect
import com.cookmate.database.AssetRecipeLoader
import com.cookmate.database.FavoritesStorage
import com.cookmate.database.SampleRecipes
import com.cookmate.model.AppLanguage
import com.cookmate.model.Recipe
import com.cookmate.ui.theme.*
import java.util.UUID

private enum class CustomRecipeVoiceField {
    TITLE,
    REGION,
    INGREDIENTS,
    STEPS
}

private fun localizeCustomCuisine(key: String, lang: AppLanguage): String = when (key) {
    "Telugu" -> when (lang) {
        AppLanguage.TELUGU -> "తెలుగు"
        AppLanguage.HINDI -> "तेलुगु"
        else -> "Telugu"
    }
    "Tamil Nadu" -> when (lang) {
        AppLanguage.TELUGU -> "తమిళనాడు"
        AppLanguage.HINDI -> "तमिलनाडु"
        else -> "Tamil Nadu"
    }
    "Maharashtra" -> when (lang) {
        AppLanguage.TELUGU -> "మహారాష్ట్ర"
        AppLanguage.HINDI -> "महाराष्ट्र"
        else -> "Maharashtra"
    }
    "North Indian" -> when (lang) {
        AppLanguage.TELUGU -> "ఉత్తర భారతీయ"
        AppLanguage.HINDI -> "उत्तर भारतीय"
        else -> "North Indian"
    }
    "Chinese" -> when (lang) {
        AppLanguage.TELUGU -> "చైనీస్"
        AppLanguage.HINDI -> "चाइनीज"
        else -> "Chinese"
    }
    "Continental" -> when (lang) {
        AppLanguage.TELUGU -> "కాంటినెంటల్"
        AppLanguage.HINDI -> "कॉन्टिनेंटल"
        else -> "Continental"
    }
    else -> key
}

private fun localizeCustomRegion(key: String, lang: AppLanguage): String = when (key) {
    "Andhra" -> when (lang) {
        AppLanguage.TELUGU -> "ఆంధ్ర"
        AppLanguage.HINDI -> "आंध्र"
        else -> "Andhra"
    }
    "Telangana" -> when (lang) {
        AppLanguage.TELUGU -> "తెలంగాణ"
        AppLanguage.HINDI -> "तेलंगाना"
        else -> "Telangana"
    }
    "Godavari" -> when (lang) {
        AppLanguage.TELUGU -> "గోదావరి"
        AppLanguage.HINDI -> "गोदावरी"
        else -> "Godavari"
    }
    "Rayalaseema" -> when (lang) {
        AppLanguage.TELUGU -> "రాయలసీమ"
        AppLanguage.HINDI -> "रायलसीमा"
        else -> "Rayalaseema"
    }
    else -> key
}

private fun localizeCustomMeal(key: String, lang: AppLanguage): String = when (key) {
    "Breakfast" -> when (lang) {
        AppLanguage.TELUGU -> "టిఫిన్"
        AppLanguage.HINDI -> "नाश्ता"
        else -> "Breakfast"
    }
    "Lunch" -> when (lang) {
        AppLanguage.TELUGU -> "భోజనం"
        AppLanguage.HINDI -> "दोपहर का भोजन"
        else -> "Lunch"
    }
    "Dinner" -> when (lang) {
        AppLanguage.TELUGU -> "రాత్రి భోజనం"
        AppLanguage.HINDI -> "रात का खाना"
        else -> "Dinner"
    }
    "Snacks" -> when (lang) {
        AppLanguage.TELUGU -> "స్నాక్స్"
        AppLanguage.HINDI -> "स्नैक्स"
        else -> "Snacks"
    }
    else -> key
}

private fun localizeCustomSpice(key: String, lang: AppLanguage): String = when (key) {
    "Less Spicy" -> when (lang) {
        AppLanguage.TELUGU -> "🌿 తక్కువ కారం"
        AppLanguage.HINDI -> "🌿 कम तीखा"
        else -> "🌿 Less Spicy"
    }
    "Medium" -> when (lang) {
        AppLanguage.TELUGU -> "🌶️ మధ్యస్థం"
        AppLanguage.HINDI -> "🌶️ मध्यम"
        else -> "🌶️ Medium"
    }
    "Spicy" -> when (lang) {
        AppLanguage.TELUGU -> "🔥 కారం"
        AppLanguage.HINDI -> "🔥 तीखा"
        else -> "🔥 Spicy"
    }
    else -> key
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddYourRecipesScreen(
    language: AppLanguage,
    userRecipes: List<Recipe>,
    onAddRecipe: (Recipe) -> Unit,
    onSelectRecipe: (Recipe) -> Unit,
    onDeleteRecipe: (Recipe) -> Unit,
    onBack: () -> Unit,
    recipes: List<Recipe> = emptyList(),
    onLanguageSelected: ((AppLanguage) -> Unit)? = null
) {
    val context = LocalContext.current

    // 0 = Created Recipes, 1 = Saved Recipes
    var selectedTab by remember { mutableIntStateOf(0) }
    var showAddSheet by remember { mutableStateOf(false) }

    var favoriteIds by remember {
        mutableStateOf<Set<String>>(FavoritesStorage.getFavoriteIds(context))
    }

    LifecycleResumeEffect(Unit) {
        favoriteIds = FavoritesStorage.getFavoriteIds(context)
        onPauseOrDispose { }
    }

    val searchableCatalog = remember(recipes, userRecipes) {
        val base = recipes.ifEmpty {
            AssetRecipeLoader.cachedRecipes.ifEmpty {
                AssetRecipeLoader.loadAllRecipes(context)
            }.ifEmpty { SampleRecipes.list }
        }
        (userRecipes + base).distinctBy { it.id }
    }

    val savedRecipes = remember(searchableCatalog, favoriteIds) {
        searchableCatalog.filter { it.id in favoriteIds }
    }

    // Form states
    var title by remember { mutableStateOf("") }
    var isVeg by remember { mutableStateOf(true) }
    var selectedCuisine by remember { mutableStateOf("Telugu") }
    var regionName by remember { mutableStateOf("") }
    var selectedMealType by remember { mutableStateOf("Lunch") }
    var selectedSpice by remember { mutableStateOf("Medium") }
    var prepTimeText by remember { mutableStateOf("25") }
    var ingredientsText by remember { mutableStateOf("") }
    var stepsText by remember { mutableStateOf("") }

    var activeVoiceField by remember { mutableStateOf<CustomRecipeVoiceField?>(null) }

    val speechLocaleTag = when (language) {
        AppLanguage.TELUGU -> "te-IN"
        AppLanguage.HINDI -> "hi-IN"
        else -> "en-IN"
    }

    fun buildSpeechIntent(field: CustomRecipeVoiceField): Intent {
        val prompt = when (field) {
            CustomRecipeVoiceField.TITLE -> when (language) {
                AppLanguage.TELUGU -> "వంటకం పేరు చెప్పండి..."
                AppLanguage.HINDI -> "डिश का नाम बोलें..."
                else -> "Speak dish name..."
            }
            CustomRecipeVoiceField.REGION -> when (language) {
                AppLanguage.TELUGU -> "ప్రాంతం పేరు చెప్పండి (ఉదా. గోదావరి, తెలంగాణ)..."
                AppLanguage.HINDI -> "क्षेत्र का नाम बोलें (जैसे: गोदावरी, तेलंगाना)..."
                else -> "Speak region name (e.g., Godavari, Telangana)..."
            }
            CustomRecipeVoiceField.INGREDIENTS -> when (language) {
                AppLanguage.TELUGU -> "పదార్థాల పేర్లు చెప్పండి..."
                AppLanguage.HINDI -> "सामग्री के नाम बोलें..."
                else -> "Speak ingredients..."
            }
            CustomRecipeVoiceField.STEPS -> when (language) {
                AppLanguage.TELUGU -> "తయారీ దశలు చెప్పండి..."
                AppLanguage.HINDI -> "बनाने के चरण बोलें..."
                else -> "Speak cooking steps..."
            }
        }

        return Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, speechLocaleTag)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, speechLocaleTag)
            putExtra(RecognizerIntent.EXTRA_ONLY_RETURN_LANGUAGE_PREFERENCE, false)
            putExtra(RecognizerIntent.EXTRA_PROMPT, prompt)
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
                .orEmpty()

            if (spoken.isNotEmpty()) {
                when (activeVoiceField) {
                    CustomRecipeVoiceField.TITLE -> {
                        title = spoken.replaceFirstChar { it.uppercase() }
                    }
                    CustomRecipeVoiceField.REGION -> {
                        regionName = spoken.replaceFirstChar { it.uppercase() }
                    }
                    CustomRecipeVoiceField.INGREDIENTS -> {
                        ingredientsText = if (ingredientsText.isBlank()) {
                            spoken
                        } else {
                            "${ingredientsText.trim().removeSuffix(",")}, $spoken"
                        }
                    }
                    CustomRecipeVoiceField.STEPS -> {
                        stepsText = if (stepsText.isBlank()) {
                            spoken
                        } else {
                            "${stepsText.trim()}\n$spoken"
                        }
                    }
                    null -> Unit
                }
            }
        }
        activeVoiceField = null
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        val field = activeVoiceField
        if (granted && field != null) {
            speechLauncher.launch(buildSpeechIntent(field))
        }
    }

    fun launchVoiceFor(field: CustomRecipeVoiceField) {
        activeVoiceField = field
        val hasPermission = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED

        if (hasPermission) {
            speechLauncher.launch(buildSpeechIntent(field))
        } else {
            permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    Scaffold(
        containerColor = CreamBackground,
        topBar = {
            CookMateTopBar(
                title = when (language) {
                    AppLanguage.TELUGU -> "📚 నా వంటకాలు & సేవ్"
                    AppLanguage.HINDI -> "📚 मेरी रेसिपी और सेव"
                    else -> "📚 My Created & Saved Recipes"
                },
                onBack = onBack,
                currentLanguage = language,
                onLanguageSelected = onLanguageSelected
            )
        },
        floatingActionButton = {
            if (selectedTab == 0) {
                ExtendedFloatingActionButton(
                    onClick = { showAddSheet = true },
                    containerColor = PrimaryOrange,
                    contentColor = Color.White
                ) {
                    Text(
                        text = when (language) {
                            AppLanguage.TELUGU -> "➕ కొత్త వంటకం"
                            AppLanguage.HINDI -> "➕ नई रेसिपी"
                            else -> "➕ New Recipe"
                        },
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(10.dp))

            // Switch between Created Recipes and Saved Recipes
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FilterChip(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    label = {
                        Text(
                            text = when (language) {
                                AppLanguage.TELUGU -> "✍️ రూపొందించినవి (${userRecipes.size})"
                                AppLanguage.HINDI -> "✍️ बनाई गई (${userRecipes.size})"
                                else -> "✍️ Created (${userRecipes.size})"
                            },
                            fontWeight = FontWeight.Bold
                        )
                    },
                    modifier = Modifier.weight(1f),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = PrimaryOrange,
                        selectedLabelColor = Color.White
                    )
                )
                FilterChip(
                    selected = selectedTab == 1,
                    onClick = {
                        favoriteIds = FavoritesStorage.getFavoriteIds(context)
                        selectedTab = 1
                    },
                    label = {
                        Text(
                            text = when (language) {
                                AppLanguage.TELUGU -> "❤️ సేవ్ చేసినవి (${savedRecipes.size})"
                                AppLanguage.HINDI -> "❤️ सेव की गई (${savedRecipes.size})"
                                else -> "❤️ Saved (${savedRecipes.size})"
                            },
                            fontWeight = FontWeight.Bold
                        )
                    },
                    modifier = Modifier.weight(1f),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Color(0xFFD32F2F),
                        selectedLabelColor = Color.White
                    )
                )
            }

            Spacer(Modifier.height(8.dp))

            if (selectedTab == 0) {
                // ================= CREATED RECIPES TAB =================
                if (userRecipes.isEmpty()) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("👨‍🍳", fontSize = 54.sp)
                            Spacer(Modifier.height(10.dp))
                            Text(
                                text = when (language) {
                                    AppLanguage.TELUGU -> "ఇంకా మీ వంటకాలు ఏవీ జోడించబడలేదు"
                                    AppLanguage.HINDI -> "अभी तक कोई कस्टम रेसिपी नहीं जोड़ी गई है"
                                    else -> "No Created Recipes Yet"
                                },
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold,
                                color = DarkText
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = when (language) {
                                    AppLanguage.TELUGU -> "మీ ఇంటి వంటకాలను సేవ్ చేయడానికి క్రింది '➕ కొత్త వంటకం' నొక్కండి!"
                                    AppLanguage.HINDI -> "अपनी रेसिपी सेव करने के लिए नीचे '➕ नई रेसिपी' पर टैप करें!"
                                    else -> "Tap '+ New Recipe' below to create your own recipes and cook them with Voice Mode!"
                                },
                                color = DarkText.copy(alpha = 0.7f),
                                fontSize = 14.sp
                            )
                        }
                    }
                } else {
                    Text(
                        text = when (language) {
                            AppLanguage.TELUGU -> "${userRecipes.size} మీ వంటకాలు సేవ్ చేయబడ్డాయి"
                            AppLanguage.HINDI -> "${userRecipes.size} कस्टम रेसिपी सेव की गईं"
                            else -> "${userRecipes.size} Created Recipe(s)"
                        },
                        fontWeight = FontWeight.Bold,
                        color = DarkText,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )

                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(top = 4.dp, bottom = 84.dp)
                    ) {
                        items(userRecipes, key = { it.id }) { recipe ->
                            val dotColor = if (recipe.isVeg) Color(0xFF2E7D32) else Color(0xFFC62828)
                            val displayTitle = recipe.title[language]
                                ?.takeIf { it.isNotBlank() }
                                ?: recipe.title[AppLanguage.ENGLISH].orEmpty()
                            val localizedCuisine = localizeCustomCuisine(recipe.cuisine, language)
                            val regionPart = recipe.region?.takeIf { it.isNotBlank() }?.let { " • $it" }.orEmpty()
                            val localizedMeal = localizeCustomMeal(recipe.mealType, language)
                            val minsLabel = when (language) {
                                AppLanguage.TELUGU -> "${recipe.prepTimeMins} నిమి"
                                AppLanguage.HINDI -> "${recipe.prepTimeMins} मि"
                                else -> "${recipe.prepTimeMins} mins"
                            }

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onSelectRecipe(recipe) },
                                colors = CardDefaults.cardColors(containerColor = CardWhite),
                                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.weight(1f)
                                    ) {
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
                                        Spacer(Modifier.width(10.dp))
                                        Column {
                                            Text(
                                                text = displayTitle,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 17.sp,
                                                color = DarkText
                                            )
                                            Text(
                                                text = "$localizedCuisine$regionPart • $localizedMeal • $minsLabel",
                                                fontSize = 13.sp,
                                                color = DarkText.copy(alpha = 0.7f)
                                            )
                                        }
                                    }
                                    TextButton(onClick = { onDeleteRecipe(recipe) }) {
                                        Text(
                                            text = when (language) {
                                                AppLanguage.TELUGU -> "తొలగించు"
                                                AppLanguage.HINDI -> "हटाएं"
                                                else -> "Delete"
                                            },
                                            color = Color(0xFFC62828)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                // ================= SAVED RECIPES TAB =================
                if (savedRecipes.isEmpty()) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("🤍", fontSize = 54.sp)
                            Spacer(Modifier.height(10.dp))
                            Text(
                                text = when (language) {
                                    AppLanguage.TELUGU -> "ఇంకా ఏ వంటకాలు సేవ్ చేయబడలేదు"
                                    AppLanguage.HINDI -> "अभी तक कोई रेसिपी सेव नहीं की गई है"
                                    else -> "No Saved Recipes Yet"
                                },
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold,
                                color = DarkText
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = when (language) {
                                    AppLanguage.TELUGU -> "వంటకాలను అన్వేషించండి లేదా రెసిపీ పేజీలో ❤️ నొక్కి వంటకాలను సేవ్ చేయండి."
                                    AppLanguage.HINDI -> "रेसिपी ब्राउज़ करते समय या रेसिपी पेज पर ❤️ दबाकर रेसिपी सेव करें।"
                                    else -> "Tap ❤️ on any recipe card while browsing or on a recipe detail screen to save it here."
                                },
                                color = DarkText.copy(alpha = 0.7f),
                                fontSize = 14.sp
                            )
                        }
                    }
                } else {
                    Text(
                        text = when (language) {
                            AppLanguage.TELUGU -> "${savedRecipes.size} సేవ్ చేసిన వంటకాలు"
                            AppLanguage.HINDI -> "${savedRecipes.size} सेव की गई रेसिपी"
                            else -> "${savedRecipes.size} Saved Recipe(s)"
                        },
                        fontWeight = FontWeight.Bold,
                        color = DarkText,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )

                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(top = 4.dp, bottom = 24.dp)
                    ) {
                        items(savedRecipes, key = { it.id }) { recipe ->
                            val dotColor = if (recipe.isVeg) Color(0xFF2E7D32) else Color(0xFFC62828)
                            val displayTitle = recipe.title[language]
                                ?.takeIf { it.isNotBlank() }
                                ?: recipe.title[AppLanguage.ENGLISH].orEmpty()
                            val localizedCuisine = localizeCustomCuisine(recipe.cuisine, language)
                            val regionPart = recipe.region?.takeIf { it.isNotBlank() }?.let { " • $it" }.orEmpty()
                            val localizedMeal = localizeCustomMeal(recipe.mealType, language)
                            val minsLabel = when (language) {
                                AppLanguage.TELUGU -> "${recipe.prepTimeMins} నిమి"
                                AppLanguage.HINDI -> "${recipe.prepTimeMins} मि"
                                else -> "${recipe.prepTimeMins} mins"
                            }

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onSelectRecipe(recipe) },
                                colors = CardDefaults.cardColors(containerColor = CardWhite),
                                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.weight(1f)
                                    ) {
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
                                        Spacer(Modifier.width(10.dp))
                                        Column {
                                            Text(
                                                text = displayTitle,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 17.sp,
                                                color = DarkText
                                            )
                                            Text(
                                                text = "$localizedCuisine$regionPart • $localizedMeal • $minsLabel",
                                                fontSize = 13.sp,
                                                color = DarkText.copy(alpha = 0.7f)
                                            )
                                        }
                                    }
                                    IconButton(
                                        onClick = {
                                            favoriteIds = FavoritesStorage.toggleFavorite(context, recipe.id)
                                        }
                                    ) {
                                        Text("❤️", fontSize = 20.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Add Recipe Modal Sheet
    if (showAddSheet) {
        ModalBottomSheet(
            onDismissRequest = { showAddSheet = false },
            containerColor = CardWhite
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 28.dp)
            ) {
                item {
                    Text(
                        text = when (language) {
                            AppLanguage.TELUGU -> "మీ స్వంత వంటకాన్ని రూపొందించండి"
                            AppLanguage.HINDI -> "अपनी कस्टम रेसिपी बनाएं"
                            else -> "Create Your Custom Recipe"
                        },
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkText
                    )
                }

                // Dish Name + Voice Input
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OutlinedTextField(
                            value = title,
                            onValueChange = { title = it },
                            label = {
                                Text(
                                    when (language) {
                                        AppLanguage.TELUGU -> "వంటకం పేరు (ఉదా. అమ్మ ప్రత్యేక ఉప్మా)"
                                        AppLanguage.HINDI -> "डिश का नाम (जैसे: माँ का स्पेशल उपमा)"
                                        else -> "Dish Name (e.g., Mom's Special Upma)"
                                    }
                                )
                            },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        FilledTonalIconButton(
                            onClick = { launchVoiceFor(CustomRecipeVoiceField.TITLE) }
                        ) {
                            Text("🎤", fontSize = 18.sp)
                        }
                    }
                }

                // Veg / Non-Veg Toggle
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        FilterChip(
                            selected = isVeg,
                            onClick = { isVeg = true },
                            label = {
                                Text(
                                    when (language) {
                                        AppLanguage.TELUGU -> "🟢 వెజ్"
                                        AppLanguage.HINDI -> "🟢 शाकाहारी (वेज)"
                                        else -> "🟢 Veg"
                                    }
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color(0xFF2E7D32),
                                selectedLabelColor = Color.White
                            )
                        )
                        FilterChip(
                            selected = !isVeg,
                            onClick = { isVeg = false },
                            label = {
                                Text(
                                    when (language) {
                                        AppLanguage.TELUGU -> "🔴 నాన్-వెజ్"
                                        AppLanguage.HINDI -> "🔴 मांसाहारी (नॉन-वेज)"
                                        else -> "🔴 Non-Veg"
                                    }
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color(0xFFC62828),
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }

                // Cuisine Selector
                item {
                    Text(
                        text = when (language) {
                            AppLanguage.TELUGU -> "వంటశైలి"
                            AppLanguage.HINDI -> "व्यंजन शैली"
                            else -> "Cuisine"
                        },
                        fontWeight = FontWeight.Bold,
                        color = PrimaryOrange
                    )
                    val cuisines = listOf("Telugu", "Tamil Nadu", "Maharashtra", "North Indian", "Chinese", "Continental")
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(cuisines) { c ->
                            FilterChip(
                                selected = selectedCuisine == c,
                                onClick = { selectedCuisine = c },
                                label = { Text(localizeCustomCuisine(c, language)) }
                            )
                        }
                    }
                }

                // Free-Hand Region Name + Voice Input + Quick Suggestions
                item {
                    Text(
                        text = when (language) {
                            AppLanguage.TELUGU -> "ప్రాంతం (మీకు నచ్చిన పేరు టైప్ చేయండి లేదా 🎤 చెప్పండి)"
                            AppLanguage.HINDI -> "क्षेत्र (अपनी पसंद का नाम लिखें या 🎤 बोलें)"
                            else -> "Region (Type any region freely or tap 🎤 to speak)"
                        },
                        fontWeight = FontWeight.Bold,
                        color = PrimaryOrange
                    )
                    Spacer(Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OutlinedTextField(
                            value = regionName,
                            onValueChange = { regionName = it },
                            label = {
                                Text(
                                    when (language) {
                                        AppLanguage.TELUGU -> "ఉదా: కోనసీమ, తెలంగాణ, ఆంధ్ర, మల్నాడ్..."
                                        AppLanguage.HINDI -> "जैसे: गोदावरी, तेलंगाना, मालवा, अवध..."
                                        else -> "e.g., Konaseema, Telangana, Chettinad..."
                                    }
                                )
                            },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        FilledTonalIconButton(
                            onClick = { launchVoiceFor(CustomRecipeVoiceField.REGION) }
                        ) {
                            Text("🎤", fontSize = 18.sp)
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    val regionSuggestions = listOf("Andhra", "Telangana", "Godavari", "Rayalaseema")
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(regionSuggestions) { reg ->
                            val localizedReg = localizeCustomRegion(reg, language)
                            val isSelected = regionName.equals(reg, ignoreCase = true) ||
                                    regionName.equals(localizedReg, ignoreCase = true)
                            AssistChip(
                                onClick = {
                                    regionName = if (language == AppLanguage.ENGLISH) reg else localizedReg
                                },
                                label = {
                                    Text(
                                        text = localizedReg,
                                        color = if (isSelected) RoboBlue else DarkText,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                    )
                                },
                                border = BorderStroke(
                                    width = 1.dp,
                                    color = if (isSelected) RoboBlue else Color.LightGray
                                )
                            )
                        }
                    }
                }

                // Meal Type
                item {
                    Text(
                        text = when (language) {
                            AppLanguage.TELUGU -> "భోజన సమయం"
                            AppLanguage.HINDI -> "भोजन का प्रकार"
                            else -> "Meal Type"
                        },
                        fontWeight = FontWeight.Bold,
                        color = PrimaryOrange
                    )
                    val meals = listOf("Breakfast", "Lunch", "Dinner", "Snacks")
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(meals) { m ->
                            FilterChip(
                                selected = selectedMealType == m,
                                onClick = { selectedMealType = m },
                                label = { Text(localizeCustomMeal(m, language)) }
                            )
                        }
                    }
                }

                // Spice Level
                item {
                    Text(
                        text = when (language) {
                            AppLanguage.TELUGU -> "కారం స్థాయి"
                            AppLanguage.HINDI -> "मसाले का स्तर"
                            else -> "Spice Level"
                        },
                        fontWeight = FontWeight.Bold,
                        color = PrimaryOrange
                    )
                    val spices = listOf("Less Spicy", "Medium", "Spicy")
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(spices) { sp ->
                            FilterChip(
                                selected = selectedSpice == sp,
                                onClick = { selectedSpice = sp },
                                label = { Text(localizeCustomSpice(sp, language)) }
                            )
                        }
                    }
                }

                // Prep Time
                item {
                    OutlinedTextField(
                        value = prepTimeText,
                        onValueChange = { prepTimeText = it.filter { ch -> ch.isDigit() } },
                        label = {
                            Text(
                                when (language) {
                                    AppLanguage.TELUGU -> "తయారీ సమయం (నిమిషాలలో)"
                                    AppLanguage.HINDI -> "तैयारी का समय (मिनटों में)"
                                    else -> "Prep Time (minutes)"
                                }
                            )
                        },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                }

                // Ingredients + Voice Input
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OutlinedTextField(
                            value = ingredientsText,
                            onValueChange = { ingredientsText = it },
                            label = {
                                Text(
                                    when (language) {
                                        AppLanguage.TELUGU -> "పదార్థాలు (కామాతో వేరు చేయండి, ఉదా: బియ్యం, ఉల్లిపాయ)"
                                        AppLanguage.HINDI -> "सामग्री (कॉमा से अलग करें, जैसे: चावल, प्याज)"
                                        else -> "Ingredients (comma separated, e.g., Rice, Onion, Garlic)"
                                    }
                                )
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        FilledTonalIconButton(
                            onClick = { launchVoiceFor(CustomRecipeVoiceField.INGREDIENTS) }
                        ) {
                            Text("🎤", fontSize = 18.sp)
                        }
                    }
                }

                // Cooking Steps + Voice Input
                item {
                    Row(verticalAlignment = Alignment.Top) {
                        OutlinedTextField(
                            value = stepsText,
                            onValueChange = { stepsText = it },
                            label = {
                                Text(
                                    when (language) {
                                        AppLanguage.TELUGU -> "తయారీ దశలు (ప్రతి దశ కొత్త లైన్‌లో)"
                                        AppLanguage.HINDI -> "बनाने के चरण (हर चरण नई लाइन में)"
                                        else -> "Cooking Steps (one step per line)"
                                    }
                                )
                            },
                            minLines = 3,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        FilledTonalIconButton(
                            onClick = { launchVoiceFor(CustomRecipeVoiceField.STEPS) },
                            modifier = Modifier.padding(top = 8.dp)
                        ) {
                            Text("🎤", fontSize = 18.sp)
                        }
                    }
                }

                // Save Button
                item {
                    Button(
                        enabled = title.isNotBlank(),
                        onClick = {
                            val cleanTitle = title.trim()
                            val cleanRegion = regionName.trim().takeIf { it.isNotEmpty() }
                            val parsedIngredients = ingredientsText
                                .split(",")
                                .map { it.trim() }
                                .filter { it.isNotBlank() }
                                .ifEmpty {
                                    listOf(
                                        when (language) {
                                            AppLanguage.TELUGU -> "తాజా పదార్థాలు"
                                            AppLanguage.HINDI -> "ताज़ी सामग्री"
                                            else -> "Fresh Ingredients"
                                        }
                                    )
                                }

                            val parsedSteps = stepsText
                                .lines()
                                .map { it.trim() }
                                .filter { it.isNotBlank() }
                                .ifEmpty {
                                    when (language) {
                                        AppLanguage.TELUGU -> listOf(
                                            "${parsedIngredients.joinToString()} సిద్ధం చేసి పాన్‌లో 2 టేబుల్ స్పూన్ల నూనె వేడి చేయండి.",
                                            "రుచికి సరిపడా ఉప్పు వేసి మధ్యస్థ మంటపై ఉడికించండి."
                                        )
                                        AppLanguage.HINDI -> listOf(
                                            "${parsedIngredients.joinToString()} तैयार करें और पैन में 2 बड़े चम्मच तेल गरम करें।",
                                            "स्वादानुसार नमक डालकर मध्यम आंच पर पकाएं।"
                                        )
                                        else -> listOf(
                                            "Prepare ${parsedIngredients.joinToString()} and heat 2 tbsp oil in a pan.",
                                            "Cook on medium flame with salt to taste until done."
                                        )
                                    }
                                }

                            val newRecipe = Recipe(
                                id = "user_${UUID.randomUUID()}",
                                title = mapOf(
                                    AppLanguage.ENGLISH to cleanTitle,
                                    AppLanguage.TELUGU to cleanTitle,
                                    AppLanguage.HINDI to cleanTitle
                                ),
                                cuisine = selectedCuisine,
                                region = cleanRegion,
                                isVeg = isVeg,
                                mealType = selectedMealType,
                                prepTimeMins = prepTimeText.toIntOrNull() ?: 25,
                                rating = 5.0,
                                baseSpice = selectedSpice,
                                ingredients = parsedIngredients,
                                allergens = emptyList(),
                                baseSteps = mapOf(
                                    AppLanguage.ENGLISH to parsedSteps,
                                    AppLanguage.TELUGU to parsedSteps,
                                    AppLanguage.HINDI to parsedSteps
                                )
                            )

                            onAddRecipe(newRecipe)
                            title = ""
                            regionName = ""
                            ingredientsText = ""
                            stepsText = ""
                            showAddSheet = false
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = when (language) {
                                AppLanguage.TELUGU -> "వంటకం సేవ్ చేయి"
                                AppLanguage.HINDI -> "रेसिपी सेव करें"
                                else -> "Save Recipe"
                            },
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}