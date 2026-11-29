package com.cookmate.utils

import com.cookmate.model.AppLanguage
import java.util.Calendar

object LocalizationHelper {
    fun getTimeGreeting(lang: AppLanguage): String {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        return when (lang) {
            AppLanguage.ENGLISH -> when (hour) {
                in 5..11 -> "Good Morning!"
                in 12..16 -> "Good Afternoon!"
                else -> "Good Evening!"
            }
            AppLanguage.TELUGU -> when (hour) {
                in 5..11 -> "శుభోదయం!"
                in 12..16 -> "శుభ మధ్యాహ్నం!"
                else -> "శుభ సాయంత్రం!"
            }
            AppLanguage.HINDI -> when (hour) {
                in 5..11 -> "सुप्रभात!"
                in 12..16 -> "नमस्कार!"
                else -> "शुभ संध्या!"
            }
        }
    }

    fun getWelcomeMessage(lang: AppLanguage): String = when (lang) {
        AppLanguage.ENGLISH -> "💬 Great choice! Your cooking journey is about to begin. Let's find the perfect recipe for you!"
        AppLanguage.TELUGU -> "💬 🌐 భాష ఎంపికైంది. మీ వంట ప్రయాణం ప్రారంభమవుతోంది! మీకు సరిపోయే వంటకాన్ని వెతుకుదాం..."
        AppLanguage.HINDI -> "💬 बहुत बढ़िया! आपकी कुकिंग यात्रा शुरू होने वाली है!"
    }

    fun getString(key: String, lang: AppLanguage): String {
        val strings = mapOf(
            "subtitle" to mapOf(
                AppLanguage.ENGLISH to "What would you like to cook today?",
                AppLanguage.TELUGU to "ఈ రోజు ఏం వండుదాం?",
                AppLanguage.HINDI to "आज आप क्या बनाना चाहेंगे?"
            ),
            "explore_cuisines" to mapOf(
                AppLanguage.ENGLISH to "🍛 Explore Cuisines",
                AppLanguage.TELUGU to "🍛 వంటకాలను అన్వేషించండి",
                AppLanguage.HINDI to "🍛 व्यंजन देखें"
            ),
            "health_profile" to mapOf(
                AppLanguage.ENGLISH to "❤️ Health Profile",
                AppLanguage.TELUGU to "❤️ ఆరోగ్య వివరాలు",
                AppLanguage.HINDI to "❤️ स्वास्थ्य प्रोफ़ाइल"
            ),
            "ask_ai" to mapOf(
                AppLanguage.ENGLISH to "🤖 Ask CookMate AI",
                AppLanguage.TELUGU to "🤖 కుక్‌మేట్ AI ని అడగండి",
                AppLanguage.HINDI to "🤖 कुकमेट AI से पूछें"
            ),
            "voice_assistant" to mapOf(
                AppLanguage.ENGLISH to "🎤 Voice Assistant",
                AppLanguage.TELUGU to "🎤 వాయిస్ అసిస్టెంట్",
                AppLanguage.HINDI to "🎤 वॉयस असिस्टेंट"
            ),
            "browse_recipes" to mapOf(
                AppLanguage.ENGLISH to "📜 Browse Recipes",
                AppLanguage.TELUGU to "📜 వంటకాలు చూడండి",
                AppLanguage.HINDI to "📜 रेसिपी देखें"
            ),
            "recent_recipes" to mapOf(
                AppLanguage.ENGLISH to "🕒 Recent Recipes",
                AppLanguage.TELUGU to "🕒 ఇటీవలి వంటకాలు",
                AppLanguage.HINDI to "🕒 हाल की रेसिपी"
            ),
            "continue" to mapOf(
                AppLanguage.ENGLISH to "Continue",
                AppLanguage.TELUGU to "కొనసాగించండి",
                AppLanguage.HINDI to "आगे बढ़ें"
            ),
            "next" to mapOf(
                AppLanguage.ENGLISH to "Next",
                AppLanguage.TELUGU to "తరువాత",
                AppLanguage.HINDI to "अगला"
            ),
            "previous" to mapOf(
                AppLanguage.ENGLISH to "Previous",
                AppLanguage.TELUGU to "వెనుకకు",
                AppLanguage.HINDI to "पिछला"
            ),
            "repeat" to mapOf(
                AppLanguage.ENGLISH to "Repeat 🔊",
                AppLanguage.TELUGU to "మళ్ళీ వినండి 🔊",
                AppLanguage.HINDI to "दोहराएं 🔊"
            ),
            "next_step" to mapOf(
                AppLanguage.ENGLISH to "Next Step",
                AppLanguage.TELUGU to "తదుపరి దశ",
                AppLanguage.HINDI to "अगला चरण"
            ),
            "step" to mapOf(
                AppLanguage.ENGLISH to "Step",
                AppLanguage.TELUGU to "దశ",
                AppLanguage.HINDI to "चरण"
            ),
            "start_voice" to mapOf(
                AppLanguage.ENGLISH to "🎤 Start Voice Guide",
                AppLanguage.TELUGU to "🎤 వాయిస్ గైడ్ ప్రారంభించండి",
                AppLanguage.HINDI to "🎤 वॉयस गाइड शुरू करें"
            ),
            "exit_voice" to mapOf(
                AppLanguage.ENGLISH to "Exit Voice Mode",
                AppLanguage.TELUGU to "వాయిస్ మోడ్ ఆపండి",
                AppLanguage.HINDI to "वॉयस मोड बंद करें"
            ),
            "skip" to mapOf(
                AppLanguage.ENGLISH to "Skip",
                AppLanguage.TELUGU to "దాటవేయి",
                AppLanguage.HINDI to "छोड़ें"
            ),
            "save" to mapOf(
                AppLanguage.ENGLISH to "Save",
                AppLanguage.TELUGU to "సేవ్ చేయండి",
                AppLanguage.HINDI to "सहेजें"
            ),
            "lets_cook" to mapOf(
                AppLanguage.ENGLISH to "Let's Cook!",
                AppLanguage.TELUGU to "వంట మొదలుపెడదాం!",
                AppLanguage.HINDI to "चलो खाना बनाएं!"
            ),
            "select_cuisine" to mapOf(
                AppLanguage.ENGLISH to "Select Cuisine",
                AppLanguage.TELUGU to "వంటల శైలిని ఎంచుకోండి",
                AppLanguage.HINDI to "व्यंजन चुनें"
            ),
            "choose_region" to mapOf(
                AppLanguage.ENGLISH to "Choose Region",
                AppLanguage.TELUGU to "ప్రాంతాన్ని ఎంచుకోండి",
                AppLanguage.HINDI to "क्षेत्र चुनें"
            ),
            "when_cooking" to mapOf(
                AppLanguage.ENGLISH to "When are you cooking?",
                AppLanguage.TELUGU to "మీరు ఎప్పుడు వండుతున్నారు?",
                AppLanguage.HINDI to "आप कब खाना बना रहे हैं?"
            ),
            "how_hungry" to mapOf(
                AppLanguage.ENGLISH to "How hungry are you?",
                AppLanguage.TELUGU to "మీకు ఎంత ఆకలిగా ఉంది?",
                AppLanguage.HINDI to "आपको कितनी भूख लगी है?"
            ),
            "pick_category" to mapOf(
                AppLanguage.ENGLISH to "Pick a Category",
                AppLanguage.TELUGU to "వర్గాన్ని ఎంచుకోండి",
                AppLanguage.HINDI to "श्रेणी चुनें"
            ),
            "what_ingredients" to mapOf(
                AppLanguage.ENGLISH to "What do you have?",
                AppLanguage.TELUGU to "మీ దగ్గర ఏ పదార్థాలు ఉన్నాయి?",
                AppLanguage.HINDI to "आपके पास क्या सामग्री है?"
            ),
            "find_recipes" to mapOf(
                AppLanguage.ENGLISH to "Find Recipes",
                AppLanguage.TELUGU to "వంటకాలను వెతకండి",
                AppLanguage.HINDI to "रेसिपी खोजें"
            ),
            "allergy_title" to mapOf(
                AppLanguage.ENGLISH to "Are you allergic to any food / ingredients?",
                AppLanguage.TELUGU to "మీకు ఏదైనా ఆహారం / పదార్థం పడదా?",
                AppLanguage.HINDI to "क्या आपको किसी भोजन या सामग्री से एलर्जी है?"
            ),
            "allergy_robo_msg" to mapOf(
                AppLanguage.ENGLISH to "🤖 Before I suggest recipes, tell me - so I can keep you safe!",
                AppLanguage.TELUGU to "🤖 నేను వంటకాలు సూచించే ముందు చెప్పండి - మిమ్మల్ని సురక్షితంగా ఉంచడానికి!",
                AppLanguage.HINDI to "🤖 रेसिपी सुझाने से पहले बताएं - ताकि मैं आपको सुरक्षित रख सकूं!"
            ),
            "health_pref_title" to mapOf(
                AppLanguage.ENGLISH to "Any Health Preference?",
                AppLanguage.TELUGU to "ఏదైనా ఆరోగ్య ప్రాధాన్యత ఉందా?",
                AppLanguage.HINDI to "क्या कोई स्वास्थ्य प्राथमिकता है?"
            ),
            "best_matches" to mapOf(
                AppLanguage.ENGLISH to "Best matches for you",
                AppLanguage.TELUGU to "మీకు సరిపోయే ఉత్తమ వంటకాలు",
                AppLanguage.HINDI to "आपके लिए सबसे उपयुक्त रेसिपी"
            )
        )
        return strings[key]?.get(lang) ?: key
    }
    fun getWatchVideoLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.TELUGU -> "📺 YouTube వీడియో చూడండి"
        AppLanguage.HINDI -> "📺 YouTube वीडियो देखें"
        else -> "📺 Watch Video Tutorial"
    }
}