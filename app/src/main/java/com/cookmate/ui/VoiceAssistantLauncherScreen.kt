package com.cookmate.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cookmate.ai.VoiceAssistant
import com.cookmate.model.AppLanguage
import com.cookmate.model.Recipe
import com.cookmate.ui.theme.*

@Composable
fun VoiceAssistantLauncherScreen(
    language: AppLanguage,
    recipes: List<Recipe>,
    lastViewedRecipe: Recipe?,
    onStartVoiceCooking: (Recipe) -> Unit,
    onBack: () -> Unit,
    onLanguageSelected: ((AppLanguage) -> Unit)? = null
) {
    val context = LocalContext.current
    val voiceAssistant = remember { VoiceAssistant(context) }
    DisposableEffect(Unit) { onDispose { voiceAssistant.shutdown() } }

    val promptQuestion = when (language) {
        AppLanguage.TELUGU -> "ఈరోజు మీరు ఏ వంటకం చేయబోతున్నారు?"
        AppLanguage.HINDI -> "आज आप कौन सा व्यंजन बनाने जा रहे हैं?"
        else -> "Which dish are you going to make today?"
    }

    // Speak the greeting automatically when opening Voice Assistant or changing language
    LaunchedEffect(language) {
        voiceAssistant.speak(promptQuestion, language)
    }

    var query by remember { mutableStateOf("") }
    val filtered = remember(query, recipes) {
        if (query.isBlank()) recipes.take(30)
        else recipes.filter { r ->
            r.title.values.any { it.contains(query, ignoreCase = true) } ||
                    r.cuisine.contains(query, ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
    ) {
        CookMateTopBar(
            title = when (language) {
                AppLanguage.TELUGU -> "🎤 వాయిస్ అసిస్టెంట్"
                AppLanguage.HINDI -> "🎤 वॉयस असिस्टेंट"
                else -> "🎤 Voice Assistant"
            },
            onBack = onBack,
            currentLanguage = language,
            onLanguageSelected = onLanguageSelected
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            // Robo Greeting Banner asking which dish to cook
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("🤖", fontSize = 36.sp)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(
                            text = promptQuestion,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkText
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = when (language) {
                                AppLanguage.TELUGU -> "దిగువ జాబితా నుండి మీ వంటకాన్ని ఎంచుకోండి"
                                AppLanguage.HINDI -> "नीचे दी गई सूची में से अपनी पसंद चुनें"
                                else -> "Search or tap a dish below to start step-by-step voice guidance"
                            },
                            fontSize = 13.sp,
                            color = DarkText.copy(alpha = 0.7f)
                        )
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            // Optional Resume Card if user already opened a dish earlier
            if (lastViewedRecipe != null) {
                val lastTitle = lastViewedRecipe.title[language]
                    ?: lastViewedRecipe.title[AppLanguage.ENGLISH].orEmpty()
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onStartVoiceCooking(lastViewedRecipe) },
                    colors = CardDefaults.cardColors(containerColor = RoboBlue),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = when (language) {
                                    AppLanguage.TELUGU -> "▶ చివరి వంటకాన్ని కొనసాగించండి"
                                    AppLanguage.HINDI -> "▶ पिछली रेसिपी जारी रखें"
                                    else -> "▶ Continue Last Dish"
                                },
                                color = Color.White.copy(alpha = 0.85f),
                                fontSize = 12.sp
                            )
                            Text(
                                text = lastTitle,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                        }
                        Text("🎤", fontSize = 24.sp)
                    }
                }
                Spacer(Modifier.height(12.dp))
            }

            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = {
                    Text(
                        when (language) {
                            AppLanguage.TELUGU -> "వంటకం పేరు వెతకండి..."
                            AppLanguage.HINDI -> "व्यंजन का नाम खोजें..."
                            else -> "Search dish (e.g., Biryani, Pongal, Poha)..."
                        }
                    )
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(Modifier.height(10.dp))

            val minLabel = when (language) {
                AppLanguage.TELUGU -> "నిమిషాలు"
                AppLanguage.HINDI -> "मिनट"
                else -> "mins"
            }

            val cookButtonLabel = when (language) {
                AppLanguage.TELUGU -> "🎤 వండండి"
                AppLanguage.HINDI -> "🎤 बनाएं"
                else -> "🎤 Cook"
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                items(filtered) { recipe ->
                    val title = recipe.title[language] ?: recipe.title[AppLanguage.ENGLISH].orEmpty()
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onStartVoiceCooking(recipe) },
                        colors = CardDefaults.cardColors(containerColor = CardWhite),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(title, fontWeight = FontWeight.Bold, color = DarkText)
                                Text(
                                    text = "${recipe.cuisine} • ${recipe.mealType} • ${recipe.prepTimeMins} $minLabel",
                                    fontSize = 12.sp,
                                    color = DarkText.copy(alpha = 0.65f)
                                )
                            }
                            Text(
                                text = cookButtonLabel,
                                color = PrimaryOrange,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}