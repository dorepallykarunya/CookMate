package com.cookmate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cookmate.database.AssetRecipeLoader
import com.cookmate.database.SessionStorage
import com.cookmate.database.UserRecipeStorage
import com.cookmate.model.AppLanguage
import com.cookmate.model.Recipe
import com.cookmate.ui.*
import com.cookmate.ui.theme.CookMateTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CookMateTheme {
                CookMateApp()
            }
        }
    }
}

@Composable
fun CookMateApp() {
    val context = LocalContext.current
    val navController = rememberNavController()
    val allRecipes = remember { AssetRecipeLoader.loadAllRecipes(context, forceReload = true) }

    val userRecipes = remember {
        mutableStateListOf<Recipe>().apply {
            addAll(UserRecipeStorage.loadRecipes(context))
        }
    }
    val combinedRecipes = userRecipes + allRecipes

    var session by remember { mutableStateOf(SessionStorage.loadSession(context)) }
    var selectedRecipe by remember { mutableStateOf(combinedRecipes.first()) }
    var missingForSelectedRecipe by remember { mutableStateOf<List<String>>(emptyList()) }
    val recentRecipes = remember { mutableStateListOf<Recipe>() }

    fun updateLanguage(newLang: AppLanguage) {
        SessionStorage.saveLanguage(context, newLang)
        session = session.copy(language = newLang)
    }

    fun openRecipe(recipe: Recipe, missing: List<String> = emptyList()) {
        selectedRecipe = recipe
        missingForSelectedRecipe = missing
        recentRecipes.removeAll { it.id == recipe.id }
        recentRecipes.add(0, recipe)
        navController.navigate("recipe_detail")
    }

    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen {
                val nextRoute = if (SessionStorage.hasSelectedLanguage(context)) {
                    "home"
                } else {
                    "language"
                }
                navController.navigate(nextRoute) {
                    popUpTo("splash") { inclusive = true }
                }
            }
        }
        composable("language") {
            LanguageScreen(
                selectedLang = session.language,
                onSelectLang = { updateLanguage(it) },
                onContinue = {
                    SessionStorage.saveLanguage(context, session.language)
                    navController.navigate("home") {
                        popUpTo("language") { inclusive = true }
                    }
                }
            )
        }
        composable("home") {
            HomeScreen(
                session = session,
                onNavigate = { route ->
                    if (route == "recommendations") {
                        session = session.copy(selectedCuisine = "All", selectedRegion = "All")
                    }
                    navController.navigate(route)
                },
                onLanguageChange = { updateLanguage(it) }
            )
        }
        composable("health_profile") {
            HealthProfileScreen(
                language = session.language,
                currentGoal = if (session.healthCondition != "None") {
                    session.healthCondition
                } else {
                    session.longTermHealthGoal
                },
                onSaveGoal = { goal ->
                    SessionStorage.saveHealthGoal(context, goal)
                    val normalizedCondition = if (goal == "No Preference") "None" else goal
                    session = session.copy(
                        longTermHealthGoal = goal,
                        healthCondition = normalizedCondition
                    )
                    navController.navigateUp()
                },
                onBack = { navController.navigateUp() },
                onLanguageSelected = { updateLanguage(it) }
            )
        }
        // 1. Explore Cuisines -> Regional & Cuisine Grid Hub
        composable("cuisine") {
            CuisineHubScreen(
                language = session.language,
                onSelectCuisineAndRegion = { cuisine, region ->
                    session = session.copy(selectedCuisine = cuisine, selectedRegion = region)
                    navController.navigate("recommendations")
                },
                onBack = { navController.navigateUp() }
            )
        }
        // 2. Browse Recipes -> Full Search & Filter Feed
        composable("recommendations") {
            RecipeExploreScreen(
                session = session,
                recipes = combinedRecipes,
                onUpdateSession = { updated ->
                    if (updated.language != session.language) {
                        SessionStorage.saveLanguage(context, updated.language)
                    }
                    if (updated.longTermHealthGoal != session.longTermHealthGoal) {
                        SessionStorage.saveHealthGoal(context, updated.longTermHealthGoal)
                    }
                    session = updated
                },
                onSelectRecipe = { openRecipe(it) },
                onOpenChatbot = { navController.navigate("chatbot") },
                onBack = { navController.navigateUp() }
            )
        }
        // 3. Cook With Your Ingredients -> Ingredient Matcher + Missing Items + Expiry Priority
        composable("ingredient_matcher") {
            IngredientMatcherScreen(
                session = session,
                recipes = combinedRecipes,
                onUpdateSession = { updated ->
                    if (updated.language != session.language) {
                        SessionStorage.saveLanguage(context, updated.language)
                    }
                    session = updated
                },
                onSelectRecipe = { recipe, missing ->
                    openRecipe(recipe, missing)
                },
                onBack = { navController.navigateUp() }
            )
        }
        // 4. Add Your Recipes (Created & Saved)
        composable("my_recipes") {
            AddYourRecipesScreen(
                language = session.language,
                userRecipes = userRecipes,
                recipes = combinedRecipes,
                onAddRecipe = { newRecipe ->
                    userRecipes.add(0, newRecipe)
                    UserRecipeStorage.saveRecipes(context, userRecipes)
                },
                onSelectRecipe = { openRecipe(it) },
                onDeleteRecipe = { target ->
                    userRecipes.remove(target)
                    UserRecipeStorage.saveRecipes(context, userRecipes)
                },
                onBack = { navController.navigateUp() },
                onLanguageSelected = { updateLanguage(it) }
            )
        }
        composable("recent_recipes") {
            AddYourRecipesScreen(
                language = session.language,
                userRecipes = userRecipes,
                recipes = combinedRecipes,
                onAddRecipe = { newRecipe ->
                    userRecipes.add(0, newRecipe)
                    UserRecipeStorage.saveRecipes(context, userRecipes)
                },
                onSelectRecipe = { openRecipe(it) },
                onDeleteRecipe = { target ->
                    userRecipes.remove(target)
                    UserRecipeStorage.saveRecipes(context, userRecipes)
                },
                onBack = { navController.navigateUp() },
                onLanguageSelected = { updateLanguage(it) }
            )
        }
        composable("recipe_detail") {
            RecipeDetailAndVoiceScreen(
                recipe = selectedRecipe,
                session = session,
                onOpenChatbot = { navController.navigate("chatbot") },
                onBack = { navController.navigateUp() },
                missingIngredients = missingForSelectedRecipe,
                onLanguageSelected = { updateLanguage(it) }
            )
        }
        composable("voice_mode") {
            VoiceAssistantLauncherScreen(
                language = session.language,
                recipes = combinedRecipes,
                lastViewedRecipe = recentRecipes.firstOrNull(),
                onStartVoiceCooking = { recipe ->
                    selectedRecipe = recipe
                    recentRecipes.removeAll { it.id == recipe.id }
                    recentRecipes.add(0, recipe)
                    navController.navigate("voice_cooking")
                },
                onBack = { navController.navigateUp() },
                onLanguageSelected = { updateLanguage(it) }
            )
        }
        composable("voice_cooking") {
            RecipeDetailAndVoiceScreen(
                recipe = selectedRecipe,
                session = session,
                onOpenChatbot = { navController.navigate("chatbot") },
                onBack = { navController.navigateUp() },
                startInVoiceMode = true,
                onLanguageSelected = { updateLanguage(it) }
            )
        }
        composable("chatbot") {
            ChatbotScreen(
                language = session.language,
                recipes = combinedRecipes,
                onBack = { navController.navigateUp() },
                session = session,
                onLanguageSelected = { updateLanguage(it) }
            )
        }
    }
}