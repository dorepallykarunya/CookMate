# CookMate – AI-Powered Smart Cooking Assistant

CookMate is a multilingual Android application built in Android Studio using Kotlin and Jetpack Compose to help users discover recipes based on available pantry ingredients, expiring items, dietary/health preferences, and cuisine choices. It provides ingredient matching with main-element filtering, localized step-by-step cooking instructions with hands-free voice guidance, ingredient substitution suggestions with ratios and notes, and an interactive AI Cooking Chef assistant across English, Telugu, and Hindi.

**Project Source Code (GitHub):**

[https://github.com/dorepallykarunya/CookMate](https://github.com/dorepallykarunya/CookMate)

---

### Key Features

* **Ingredient Matcher & Main-Element Filter (`IngredientMatcherScreen`):**
* Match recipes against selected pantry items or custom ingredients and inspect available vs. missing ingredients.
* Choose a **Main Element** to filter out recipes that do not include that ingredient.
* Prioritize expiring ingredients for zero-waste cooking and apply time, budget, diet, and allergen filters with animated match progress bars.


* **Multilingual Support (`English`, `Telugu`, `Hindi`):**
* Localizes recipe titles, ingredients, cooking steps, substitution guidance, and UI labels using JSON assets (`Recipes/recipes_localized.json` and `Substitutions/cookmate_ingredient_substitutions_en_te_hi.json`) with built-in fallbacks.


* **Step-by-Step Cooking & Hands-Free Voice Mode (`RecipeDetailAndVoiceScreen`):**
* Presents health-adjusted cooking steps alongside ingredient status and substitution tips.
* Supports voice narration, sequential full-recipe playback, voice command navigation, saving favorites, sharing recipes, and watching video tutorials on YouTube.


* **AI Cooking Chef & Swap Assistant (`ChatbotScreen`):**
* Supports conversational dish and category queries, health/cuisine/meal recommendations, kitchen rescue tips, voice input/output, and ingredient substitution lookup in dedicated Swap Mode or inline swap requests.



---

### Project Structure

```text
app/src/main/
├── assets/
│   ├── Recipes/recipes_localized.json
│   └── Substitutions/cookmate_ingredient_substitutions_en_te_hi.json
└── java/com/cookmate/
    ├── ai/
    ├── database/
    ├── model/
    ├── ui/
    └── utils/

```

---

### Getting Started

1. Clone or download the repository from [https://github.com/dorepallykarunya/CookMate](https://github.com/dorepallykarunya/CookMate).
2. Open the project in **Android Studio**.
3. Ensure `recipes_localized.json` and `cookmate_ingredient_substitutions_en_te_hi.json` are present under `app/src/main/assets/`.
4. Run **Build > Clean Project** and **Build > Rebuild Project**, then run the app on an emulator or Android device.
