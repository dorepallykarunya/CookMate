package com.cookmate.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cookmate.database.SessionStorage
import com.cookmate.model.AppLanguage
import com.cookmate.model.UserSessionState
import com.cookmate.ui.theme.*
import com.cookmate.utils.LocalizationHelper
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onNavigateToLanguage: () -> Unit) {
    val infiniteTransition = rememberInfiniteTransition(label = "chef_bounce")
    val offsetY by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = -18f,
        animationSpec = infiniteRepeatable(
            animation = tween(550, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bounce"
    )

    LaunchedEffect(Unit) {
        delay(2000)
        onNavigateToLanguage()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .offset(y = offsetY.dp)
                .size(140.dp)
                .clip(CircleShape)
                .background(PrimaryOrange.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
        ) {
            Text("👨‍🍳🤖", fontSize = 56.sp)
        }
        Spacer(Modifier.height(20.dp))
        Text("CookMate", fontSize = 34.sp, fontWeight = FontWeight.Bold, color = PrimaryOrange)
        Text("AI-Powered Smart Cooking Assistant", fontSize = 15.sp, color = DarkText)
    }
}

@Composable
fun LanguageScreen(
    selectedLang: AppLanguage,
    onSelectLang: (AppLanguage) -> Unit,
    onContinue: () -> Unit
) {
    val context = LocalContext.current
    var showRoboWelcome by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Choose Your Language /\nమీ భాష ఎంచుకోండి",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = DarkText
        )
        Spacer(Modifier.height(24.dp))

        AppLanguage.entries.forEach { lang ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .clickable {
                        SessionStorage.saveLanguage(context, lang)
                        onSelectLang(lang)
                    },
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                shape = RoundedCornerShape(14.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = selectedLang == lang,
                        onClick = {
                            SessionStorage.saveLanguage(context, lang)
                            onSelectLang(lang)
                        },
                        colors = RadioButtonDefaults.colors(selectedColor = PrimaryOrange)
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(lang.displayName, fontSize = 18.sp, fontWeight = FontWeight.Medium)
                }
            }
        }

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = {
                SessionStorage.saveLanguage(context, selectedLang)
                showRoboWelcome = true
            },
            modifier = Modifier.fillMaxWidth().height(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(LocalizationHelper.getString("continue", selectedLang), fontSize = 16.sp)
        }
    }

    if (showRoboWelcome) {
        AlertDialog(
            onDismissRequest = { onContinue() },
            containerColor = CardWhite,
            icon = { Text("🤖", fontSize = 40.sp) },
            title = { Text("CookMate Robo", color = RoboBlue, fontWeight = FontWeight.Bold) },
            text = {
                Text(
                    text = LocalizationHelper.getWelcomeMessage(selectedLang),
                    fontSize = 16.sp,
                    color = DarkText
                )
            },
            confirmButton = {
                Button(
                    onClick = onContinue,
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange)
                ) {
                    Text(LocalizationHelper.getString("lets_cook", selectedLang))
                }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    session: UserSessionState,
    onNavigate: (String) -> Unit,
    onLanguageChange: (AppLanguage) -> Unit = {}
) {
    val context = LocalContext.current
    val lang = session.language

    val ingredientMatchLabel = when (lang) {
        AppLanguage.TELUGU -> "🧺 పదార్థాలతో వంట"
        AppLanguage.HINDI -> "🧺 सामग्री से रेसिपी"
        else -> "🧺 Cook by Ingredients"
    }

    val addRecipesLabel = when (lang) {
        AppLanguage.TELUGU -> "➕ మీ వంటకాలు"
        AppLanguage.HINDI -> "➕ आपकी रेसिपी"
        else -> "➕ Add Your Recipes"
    }

    val menuItems = listOf(
        ingredientMatchLabel to "ingredient_matcher",
        LocalizationHelper.getString("explore_cuisines", lang) to "cuisine",
        LocalizationHelper.getString("health_profile", lang) to "health_profile",
        LocalizationHelper.getString("ask_ai", lang) to "chatbot",
        LocalizationHelper.getString("voice_assistant", lang) to "voice_mode",
        LocalizationHelper.getString("browse_recipes", lang) to "recommendations",
        addRecipesLabel to "my_recipes"
    )

    Scaffold(
        containerColor = CreamBackground,
        topBar = {
            TopAppBar(
                title = { Text("👨‍🍳🤖 CookMate", fontWeight = FontWeight.Bold, color = PrimaryOrange) },
                actions = {
                    LanguageSwitcherButton(
                        currentLanguage = lang,
                        onLanguageSelected = { newLang ->
                            SessionStorage.saveLanguage(context, newLang)
                            onLanguageChange(newLang)
                        }
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = CreamBackground)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(horizontal = 20.dp)
        ) {
            Text(
                text = LocalizationHelper.getTimeGreeting(lang),
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText
            )
            Text(
                text = LocalizationHelper.getString("subtitle", lang),
                fontSize = 16.sp,
                color = DarkText.copy(alpha = 0.7f)
            )
            Spacer(Modifier.height(16.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 20.dp)
            ) {
                items(menuItems) { (label, route) ->
                    Card(
                        modifier = Modifier
                            .height(104.dp)
                            .clickable { onNavigate(route) },
                        colors = CardDefaults.cardColors(containerColor = CardWhite),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize().padding(14.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = label,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center,
                                color = DarkText
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CuisineScreen(
    language: AppLanguage = AppLanguage.ENGLISH,
    onCuisineConfirmed: (cuisine: String, region: String) -> Unit
) {
    val cuisines = listOf(
        "Telugu" to when (language) {
            AppLanguage.TELUGU -> "తెలుగు"
            AppLanguage.HINDI -> "तेलुगु"
            else -> "Telugu"
        },
        "Tamil Nadu" to when (language) {
            AppLanguage.TELUGU -> "తమిళనాడు"
            AppLanguage.HINDI -> "तमिलनाडु"
            else -> "Tamil Nadu"
        },
        "Maharashtra" to when (language) {
            AppLanguage.TELUGU -> "మహారాష్ట్ర"
            AppLanguage.HINDI -> "महाराष्ट्र"
            else -> "Maharashtra"
        },
        "North Indian" to when (language) {
            AppLanguage.TELUGU -> "ఉత్తర భారత"
            AppLanguage.HINDI -> "उत्तर भारतीय"
            else -> "North Indian"
        },
        "Chinese" to when (language) {
            AppLanguage.TELUGU -> "చైనీస్"
            AppLanguage.HINDI -> "चाइनीज़"
            else -> "Chinese"
        },
        "Continental" to when (language) {
            AppLanguage.TELUGU -> "కాంటినెంటల్"
            AppLanguage.HINDI -> "कॉन्टिनेंटल"
            else -> "Continental"
        }
    )

    val teluguRegions = listOf(
        "Telangana" to when (language) {
            AppLanguage.TELUGU -> "తెలంగాణ"
            AppLanguage.HINDI -> "तेलंगाना"
            else -> "Telangana"
        },
        "Andhra" to when (language) {
            AppLanguage.TELUGU -> "ఆంధ్ర"
            AppLanguage.HINDI -> "आंध्र"
            else -> "Andhra"
        },
        "Godavari" to when (language) {
            AppLanguage.TELUGU -> "గోదావరి"
            AppLanguage.HINDI -> "गोदावरी"
            else -> "Godavari"
        },
        "Rayalaseema" to when (language) {
            AppLanguage.TELUGU -> "రాయలసీమ"
            AppLanguage.HINDI -> "रायलसीमा"
            else -> "Rayalaseema"
        }
    )

    var selectedCuisine by remember { mutableStateOf("") }
    var selectedRegion by remember { mutableStateOf("Telangana") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
            .padding(20.dp)
    ) {
        Text(
            text = LocalizationHelper.getString("select_cuisine", language),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = DarkText
        )
        Spacer(Modifier.height(16.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(cuisines) { (cuisineKey, displayLabel) ->
                val isSelected = selectedCuisine == cuisineKey
                Card(
                    modifier = Modifier
                        .height(72.dp)
                        .clickable {
                            selectedCuisine = cuisineKey
                            if (cuisineKey != "Telugu") onCuisineConfirmed(cuisineKey, "")
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) PrimaryOrange else CardWhite
                    )
                ) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            text = displayLabel,
                            color = if (isSelected) Color.White else DarkText,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        if (selectedCuisine == "Telugu") {
            Spacer(Modifier.height(24.dp))
            Text(
                text = LocalizationHelper.getString("choose_region", language),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = RoboBlue
            )
            teluguRegions.forEach { (regionKey, regionLabel) ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { selectedRegion = regionKey }
                        .padding(vertical = 4.dp)
                ) {
                    RadioButton(
                        selected = selectedRegion == regionKey,
                        onClick = { selectedRegion = regionKey },
                        colors = RadioButtonDefaults.colors(selectedColor = PrimaryOrange)
                    )
                    Text(regionLabel, fontSize = 16.sp)
                }
            }
            Spacer(Modifier.height(12.dp))
            Button(
                onClick = { onCuisineConfirmed("Telugu", selectedRegion) },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange)
            ) {
                Text(LocalizationHelper.getString("continue", language))
            }
        }
    }
}