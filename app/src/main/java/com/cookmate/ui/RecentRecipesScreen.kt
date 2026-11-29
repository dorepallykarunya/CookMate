package com.cookmate.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cookmate.model.AppLanguage
import com.cookmate.model.Recipe
import com.cookmate.ui.theme.*

@Composable
fun RecentRecipesScreen(
    language: AppLanguage,
    recentRecipes: List<Recipe>,
    onSelectRecipe: (Recipe) -> Unit,
    onClearHistory: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
    ) {
        CookMateTopBar(
            title = when (language) {
                AppLanguage.TELUGU -> "🕒 ఇటీవలి వంటకాలు"
                AppLanguage.HINDI -> "🕒 हाल ही में देखे गए व्यंजन"
                else -> "🕒 Recent Recipes"
            },
            onBack = onBack
        )

        if (recentRecipes.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🕒", fontSize = 52.sp)
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = when (language) {
                            AppLanguage.TELUGU -> "ఇంకా ఏ వంటకాలు చూడలేదు"
                            AppLanguage.HINDI -> "अभी तक कोई रेसिपी नहीं देखी गई"
                            else -> "No Recent Recipes Yet"
                        },
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkText
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = when (language) {
                            AppLanguage.TELUGU -> "మీరు చూసిన వంటకాలు ఇక్కడ కనిపిస్తాయి."
                            AppLanguage.HINDI -> "आपके द्वारा देखी गई रेसिपी यहाँ दिखाई देंगी।"
                            else -> "Open any dish from Browse Recipes or Explore Cuisines and it will appear here."
                        },
                        color = DarkText.copy(alpha = 0.7f),
                        fontSize = 14.sp
                    )
                }
            }
        } else {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${recentRecipes.size} Recently Viewed",
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )
                Text(
                    text = "Clear History",
                    color = PrimaryOrange,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onClearHistory() }
                )
            }

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(recentRecipes) { recipe ->
                    val dotColor = if (recipe.isVeg) Color(0xFF2E7D32) else Color(0xFFC62828)
                    val title = recipe.title[language] ?: recipe.title[AppLanguage.ENGLISH].orEmpty()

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
                                        text = title,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 17.sp,
                                        color = DarkText
                                    )
                                    Spacer(Modifier.height(3.dp))
                                    Text(
                                        text = "${recipe.cuisine} • ${recipe.mealType} • ${recipe.prepTimeMins} mins",
                                        fontSize = 13.sp,
                                        color = DarkText.copy(alpha = 0.7f)
                                    )
                                }
                            }
                            Text(
                                text = "Open →",
                                color = PrimaryOrange,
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