package com.cookmate.ui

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cookmate.model.AppLanguage
import com.cookmate.model.Recipe
import com.cookmate.ui.theme.*
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddYourRecipesScreen(
    language: AppLanguage,
    userRecipes: List<Recipe>,
    onAddRecipe: (Recipe) -> Unit,
    onSelectRecipe: (Recipe) -> Unit,
    onDeleteRecipe: (Recipe) -> Unit,
    onBack: () -> Unit
) {
    var showAddSheet by remember { mutableStateOf(userRecipes.isEmpty()) }

    // Form states
    var title by remember { mutableStateOf("") }
    var isVeg by remember { mutableStateOf(true) }
    var selectedCuisine by remember { mutableStateOf("Telugu") }
    var selectedMealType by remember { mutableStateOf("Lunch") }
    var selectedSpice by remember { mutableStateOf("Medium") }
    var prepTimeText by remember { mutableStateOf("25") }
    var ingredientsText by remember { mutableStateOf("") }
    var stepsText by remember { mutableStateOf("") }

    Scaffold(
        containerColor = CreamBackground,
        topBar = {
            CookMateTopBar(
                title = when (language) {
                    AppLanguage.TELUGU -> "➕ మీ వంటకాలు"
                    AppLanguage.HINDI -> "➕ आपकी रेसिपी"
                    else -> "➕ Add Your Recipes"
                },
                onBack = onBack
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { showAddSheet = true },
                containerColor = PrimaryOrange,
                contentColor = Color.White
            ) {
                Text("➕ New Recipe", fontWeight = FontWeight.Bold)
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            if (userRecipes.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("👨‍🍳", fontSize = 54.sp)
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = "No Custom Recipes Added Yet",
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkText
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Tap '+ New Recipe' below to save your own family recipes and cook them with Voice Mode!",
                            color = DarkText.copy(alpha = 0.7f),
                            fontSize = 14.sp
                        )
                    }
                }
            } else {
                Text(
                    text = "${userRecipes.size} Custom Recipe(s) Saved",
                    fontWeight = FontWeight.Bold,
                    color = DarkText,
                    modifier = Modifier.padding(vertical = 8.dp)
                )

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    items(userRecipes) { recipe ->
                        val dotColor = if (recipe.isVeg) Color(0xFF2E7D32) else Color(0xFFC62828)
                        val displayTitle = recipe.title[language]
                            ?: recipe.title[AppLanguage.ENGLISH].orEmpty()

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
                                            text = "${recipe.cuisine} • ${recipe.mealType} • ${recipe.prepTimeMins} mins",
                                            fontSize = 13.sp,
                                            color = DarkText.copy(alpha = 0.7f)
                                        )
                                    }
                                }
                                TextButton(onClick = { onDeleteRecipe(recipe) }) {
                                    Text("Delete", color = Color(0xFFC62828))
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
                        text = "Create Your Custom Recipe",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkText
                    )
                }

                item {
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text("Dish Name (e.g., Mom's Special Upma)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                }

                // Veg / Non-Veg Toggle
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        FilterChip(
                            selected = isVeg,
                            onClick = { isVeg = true },
                            label = { Text("🟢 Veg") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color(0xFF2E7D32),
                                selectedLabelColor = Color.White
                            )
                        )
                        FilterChip(
                            selected = !isVeg,
                            onClick = { isVeg = false },
                            label = { Text("🔴 Non-Veg") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color(0xFFC62828),
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }

                // Cuisine Selector
                item {
                    Text("Cuisine", fontWeight = FontWeight.Bold, color = PrimaryOrange)
                    val cuisines = listOf("Telugu", "Tamil Nadu", "Maharashtra", "North Indian", "Chinese", "Continental")
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(cuisines) { c ->
                            FilterChip(
                                selected = selectedCuisine == c,
                                onClick = { selectedCuisine = c },
                                label = { Text(c) }
                            )
                        }
                    }
                }

                // Meal Type & Spice
                item {
                    Text("Meal Type", fontWeight = FontWeight.Bold, color = PrimaryOrange)
                    val meals = listOf("Breakfast", "Lunch", "Dinner", "Snacks")
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(meals) { m ->
                            FilterChip(
                                selected = selectedMealType == m,
                                onClick = { selectedMealType = m },
                                label = { Text(m) }
                            )
                        }
                    }
                }

                item {
                    OutlinedTextField(
                        value = prepTimeText,
                        onValueChange = { prepTimeText = it.filter { ch -> ch.isDigit() } },
                        label = { Text("Prep Time (minutes)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                }

                item {
                    OutlinedTextField(
                        value = ingredientsText,
                        onValueChange = { ingredientsText = it },
                        label = { Text("Ingredients (comma separated, e.g., Rice, Onion, Garlic)") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                }

                item {
                    OutlinedTextField(
                        value = stepsText,
                        onValueChange = { stepsText = it },
                        label = { Text("Cooking Steps (one step per line)") },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                }

                item {
                    Button(
                        enabled = title.isNotBlank(),
                        onClick = {
                            val parsedIngredients = ingredientsText
                                .split(",")
                                .map { it.trim() }
                                .filter { it.isNotBlank() }
                                .ifEmpty { listOf("Fresh Ingredients") }

                            val parsedSteps = stepsText
                                .lines()
                                .map { it.trim() }
                                .filter { it.isNotBlank() }
                                .ifEmpty {
                                    listOf(
                                        "Prepare ${parsedIngredients.joinToString()} and heat 2 tbsp oil in a pan.",
                                        "Cook on medium flame with salt to taste until done."
                                    )
                                }

                            val newRecipe = Recipe(
                                id = "user_${UUID.randomUUID()}",
                                title = mapOf(
                                    AppLanguage.ENGLISH to title.trim(),
                                    AppLanguage.TELUGU to title.trim(),
                                    AppLanguage.HINDI to title.trim()
                                ),
                                cuisine = selectedCuisine,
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
                        Text("Save Recipe", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }
                }
            }
        }
    }
}