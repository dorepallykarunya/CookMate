package com.cookmate.database

import com.cookmate.model.AppLanguage
import com.cookmate.model.Recipe

object SampleRecipes {
    val list = listOf(
        // ================= 1. TELUGU CUISINE (All 4 Regions + Breakfast/Lunch/Dinner/Snacks) =================
        Recipe(
            id = "1",
            title = mapOf(
                AppLanguage.ENGLISH to "Andhra Chicken Curry",
                AppLanguage.TELUGU to "ఆంధ్రా కోడి కూర",
                AppLanguage.HINDI to "आंध्रा चिकन करी"
            ),
            cuisine = "Telugu",
            region = "Andhra",
            isVeg = false,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Curries",
            prepTimeMins = 45,
            rating = 4.8,
            baseSpice = "Spicy",
            ingredients = listOf("Chicken", "Onion", "Tomato", "Ginger", "Garlic"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Heat 3 tbsp oil in a pan and add 4 green chillies and chopped onions.",
                    "Add ginger-garlic paste, tomatoes, and salt to taste.",
                    "Add chicken pieces, spices, and simmer for 25 minutes."
                ),
                AppLanguage.TELUGU to listOf(
                    "పాన్‌లో 3 టేబుల్ స్పూన్ల నూనె వేడి చేసి, 4 పచ్చిమిర్చి మరియు తరిగిన ఉల్లిపాయలు వేయండి.",
                    "అల్లం-వెల్లుల్లి పేస్ట్, టమాటాలు మరియు రుచికి సరిపడా ఉప్పు వేయండి.",
                    "చికెన్ ముక్కలు, మసాలాలు వేసి 25 నిమిషాలు చిన్న మంటపై ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "पैन में 3 बड़े चम्मच तेल गरम करें और 4 हरी मिर्च व कटे प्याज डालें।",
                    "अदरक-लहसुन का पेस्ट, टमाटर और स्वादानुसार नमक डालें।",
                    "चिकन के टुकड़े और मसाले डालकर 25 मिनट तक धीमी आंच पर पकाएं।"
                )
            )
        ),
        Recipe(
            id = "2",
            title = mapOf(
                AppLanguage.ENGLISH to "Gongura Chicken",
                AppLanguage.TELUGU to "గోంగూర చికెన్",
                AppLanguage.HINDI to "गोंगुरा चिकन"
            ),
            cuisine = "Telugu",
            region = "Godavari",
            isVeg = false,
            mealType = "Dinner",
            foodType = "Heavy Food",
            category = "Curries",
            prepTimeMins = 50,
            rating = 4.9,
            baseSpice = "Spicy",
            ingredients = listOf("Chicken", "Gongura", "Onion", "Garlic"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Boil Gongura leaves with 3 green chillies and mash into a paste.",
                    "Heat 2 tbsp oil, fry onions and chicken with salt.",
                    "Mix Gongura paste and cook on low flame for 15 minutes."
                ),
                AppLanguage.TELUGU to listOf(
                    "గోంగూర ఆకులను 3 పచ్చిమిర్చితో ఉడికించి మెత్తగా పేస్ట్ చేయండి.",
                    "2 టేబుల్ స్పూన్ల నూనె వేడి చేసి, ఉల్లిపాయలు మరియు చికెన్‌ను ఉప్పుతో వేయించండి.",
                    "గోంగూర పేస్ట్ కలిపి 15 నిమిషాలు తక్కువ మంటపై ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "गोंगुरा के पत्तों को 3 हरी मिर्च के साथ उबालकर पेस्ट बना लें।",
                    "2 बड़े चम्मच तेल गरम करें, प्याज और चिकन को नमक के साथ भूनें।",
                    "गोंगुरा पेस्ट मिलाएं और धीमी आंच पर 15 मिनट पकाएं।"
                )
            )
        ),
        Recipe(
            id = "3",
            title = mapOf(
                AppLanguage.ENGLISH to "Telangana Sarvapindi",
                AppLanguage.TELUGU to "తెలంగాణ సర్వపిండి",
                AppLanguage.HINDI to "तेलंगाना सर्वपिंडी"
            ),
            cuisine = "Telugu",
            region = "Telangana",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Light Food",
            category = "Snacks",
            prepTimeMins = 25,
            rating = 4.7,
            baseSpice = "Medium",
            ingredients = listOf("Rice", "Onion", "Peanuts", "Ginger", "Garlic"),
            allergens = listOf("Peanuts"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Mix rice flour, crushed peanuts, chopped onions, 2 green chillies, and salt into a soft dough.",
                    "Press dough flat onto a greased pan with 2 tbsp oil.",
                    "Cover and roast on medium flame for 10 minutes until crispy."
                ),
                AppLanguage.TELUGU to listOf(
                    "బియ్యప్పిండి, వేయించిన పల్లీలు, ఉల్లిపాయలు, 2 పచ్చిమిర్చి మరియు ఉప్పు కలిపి మెత్తగా పిండి కలపండి.",
                    "2 టేబుల్ స్పూన్ల నూనె రాసిన పాన్‌లో పిండిని పలుచగా ఒత్తండి.",
                    "మూత పెట్టి 10 నిమిషాలు క్రిస్పీగా కాల్చండి."
                ),
                AppLanguage.HINDI to listOf(
                    "चावल के आटे, कुटी मूंगफली, प्याज, 2 हरी मिर्च और नमक को मिलाकर नरम आटा गूंथ लें।",
                    "2 बड़े चम्मच तेल लगे पैन में आटे को पतला फैलाएं।",
                    "ढककर 10 मिनट तक कुरकुरा होने तक सेकें।"
                )
            )
        ),
        Recipe(
            id = "4",
            title = mapOf(
                AppLanguage.ENGLISH to "Rayalaseema Uggani",
                AppLanguage.TELUGU to "రాయలసీమ ఉగ్గాని",
                AppLanguage.HINDI to "रायलसीमा उग्गानी"
            ),
            cuisine = "Telugu",
            region = "Rayalaseema",
            isVeg = true,
            mealType = "Breakfast",
            foodType = "Light Food",
            category = "Tiffins",
            prepTimeMins = 15,
            rating = 4.6,
            baseSpice = "Medium",
            ingredients = listOf("Rice", "Onion", "Tomato"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Soak puffed rice in water for 3 minutes and squeeze dry.",
                    "Heat 2 tbsp oil, temper mustard seeds, 2 green chillies, onions, and tomatoes with salt.",
                    "Toss in puffed rice and roasted gram powder, mix well."
                ),
                AppLanguage.TELUGU to listOf(
                    "బొరుగులను 3 నిమిషాలు నీటిలో నానబెట్టి గట్టిగా పిండండి.",
                    "2 టేబుల్ స్పూన్ల నూనె వేడి చేసి ఆవాలు, 2 పచ్చిమిర్చి, ఉల్లిపాయలు, టమాటాలు మరియు ఉప్పు వేయించండి.",
                    "నానబెట్టిన బొరుగులు మరియు పుట్నాల పొడి వేసి బాగా కలపండి."
                ),
                AppLanguage.HINDI to listOf(
                    "मुरमुरे को 3 मिनट पानी में भिगोकर निचोड़ लें।",
                    "2 बड़े चम्मच तेल गरम करें, राई, 2 हरी मिर्च, प्याज, टमाटर और नमक भूनें।",
                    "मुरमुरे और भुने चने का पाउडर डालकर अच्छी तरह मिलाएं।"
                )
            )
        ),
        Recipe(
            id = "5",
            title = mapOf(
                AppLanguage.ENGLISH to "Pesarattu (Green Gram Dosa)",
                AppLanguage.TELUGU to "పెసరట్టు",
                AppLanguage.HINDI to "पेसरट्टू (मूंग दाल डोसा)"
            ),
            cuisine = "Telugu",
            region = "Andhra",
            isVeg = true,
            mealType = "Breakfast",
            foodType = "Light Food",
            category = "Tiffins",
            prepTimeMins = 20,
            rating = 4.8,
            baseSpice = "Less Spicy",
            ingredients = listOf("Rice", "Onion", "Ginger"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Grind soaked whole green gram with ginger, 2 green chillies, and salt into a smooth batter.",
                    "Pour batter onto a hot tawa, top with chopped onions, and drizzle 2 tbsp oil.",
                    "Roast until crisp and serve hot with ginger chutney."
                ),
                AppLanguage.TELUGU to listOf(
                    "నానబెట్టిన పెసలు, అల్లం, 2 పచ్చిమిర్చి మరియు ఉప్పు వేసి మెత్తగా రుబ్బండి.",
                    "వేడి పెనంపై పిండి పోసి, ఉల్లిపాయ ముక్కలు వేసి 2 టేబుల్ స్పూన్ల నూనె వేయండి.",
                    "దోరగా కాల్చి అల్లం చట్నీతో వేడిగా వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "भीगी साबुत मूंग दाल को अदरक, 2 हरी मिर्च और नमक के साथ पीस लें।",
                    "गरम तवे पर घोल फैलाएं, कटे प्याज डालें और 2 बड़े चम्मच तेल डालें।",
                    "कुरकुरा होने तक सेकें और अदरक की चटनी के साथ परोसें।"
                )
            )
        ),
        Recipe(
            id = "6",
            title = mapOf(
                AppLanguage.ENGLISH to "Gutti Vankaya Curry",
                AppLanguage.TELUGU to "గుత్తి వంకాయ కూర",
                AppLanguage.HINDI to "गुत्ती वंकाया (भरवां बैंगन)"
            ),
            cuisine = "Telugu",
            region = "Telangana",
            isVeg = true,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Curries",
            prepTimeMins = 35,
            rating = 4.9,
            baseSpice = "Spicy",
            ingredients = listOf("Onion", "Tomato", "Peanuts", "Garlic"),
            allergens = listOf("Peanuts"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Roast peanuts, sesame, and spices; grind with onions, garlic, and salt.",
                    "Stuff the masala paste into slit baby brinjals.",
                    "Heat 3 tbsp oil and slow-cook stuffed brinjals with tamarind juice for 20 minutes."
                ),
                AppLanguage.TELUGU to listOf(
                    "పల్లీలు, నువ్వులు, మసాలాలు వేయించి ఉల్లిపాయలు, వెల్లుల్లి, ఉప్పుతో పేస్ట్ చేయండి.",
                    "గాట్లు పెట్టిన గుత్తి వంకాయలలో ఈ మసాలా నింపండి.",
                    "3 టేబుల్ స్పూన్ల నూనె వేడి చేసి చింతపండు రసంతో 20 నిమిషాలు ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "मूंगफली, तिल और मसाले भूनकर प्याज, लहसुन और नमक के साथ पीस लें।",
                    "कटे हुए छोटे बैंगन में यह मसाला भरें।",
                    "3 बड़े चम्मच तेल गरम करें और इमली के रस के साथ 20 मिनट धीमी आंच पर पकाएं।"
                )
            )
        ),

        // ================= 2. TAMIL NADU CUISINE =================
        Recipe(
            id = "7",
            title = mapOf(
                AppLanguage.ENGLISH to "Chettinad Egg Masala",
                AppLanguage.TELUGU to "చెట్టినాడ్ ఎగ్ మసాలా",
                AppLanguage.HINDI to "चेट्टीनाड एग मसाला"
            ),
            cuisine = "Tamil Nadu",
            isVeg = false,
            mealType = "Dinner",
            foodType = "Heavy Food",
            category = "Curries",
            prepTimeMins = 30,
            rating = 4.7,
            baseSpice = "Spicy",
            ingredients = listOf("Egg", "Onion", "Tomato", "Ginger", "Garlic"),
            allergens = listOf("Egg"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Heat 2 tbsp oil and roast fennel, black pepper, and 3 green chillies.",
                    "Sauté chopped onions, tomatoes, ginger-garlic paste, and salt.",
                    "Add halved boiled eggs and simmer in the Chettinad gravy for 8 minutes."
                ),
                AppLanguage.TELUGU to listOf(
                    "2 టేబుల్ స్పూన్ల నూనె వేడి చేసి సోంపు, మిరియాలు మరియు 3 పచ్చిమిర్చి వేయించండి.",
                    "తరిగిన ఉల్లిపాయలు, టమాటాలు, అల్లం-వెల్లుల్లి పేస్ట్ మరియు ఉప్పు వేసి వేయించండి.",
                    "ఉడికించిన కోడిగుడ్లు వేసి 8 నిమిషాలు మసాలా గ్రేవీలో ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "2 बड़े चम्मच तेल गरम करें और सौंफ, काली मिर्च व 3 हरी मिर्च भूनें।",
                    "कटे प्याज, टमाटर, अदरक-लहसुन पेस्ट और नमक डालकर भूनें।",
                    "उबले अंडे डालें और 8 मिनट तक ग्रेवी में पकाएं।"
                )
            )
        ),
        Recipe(
            id = "8",
            title = mapOf(
                AppLanguage.ENGLISH to "Ven Pongal",
                AppLanguage.TELUGU to "వెన్ పొంగల్",
                AppLanguage.HINDI to "वेन पोंगल"
            ),
            cuisine = "Tamil Nadu",
            isVeg = true,
            mealType = "Breakfast",
            foodType = "Light Food",
            category = "Tiffins",
            prepTimeMins = 25,
            rating = 4.8,
            baseSpice = "Less Spicy",
            ingredients = listOf("Rice", "Ginger"),
            allergens = listOf("Milk", "Nuts"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Pressure cook rice and yellow moong dal with salt until soft.",
                    "Heat 2 tbsp ghee/oil, temper black pepper, cumin, ginger, and cashews.",
                    "Pour tempering over cooked pongal and serve hot."
                ),
                AppLanguage.TELUGU to listOf(
                    "బియ్యం మరియు పెసరపప్పును ఉప్పు వేసి మెత్తగా ఉడికించండి.",
                    "2 టేబుల్ స్పూన్ల నెయ్యి/నూనె వేడి చేసి మిరియాలు, జీలకర్ర, అల్లం మరియు జీడిపప్పు వేయించండి.",
                    "ఈ తాలింపును పొంగల్‌లో కలిపి వేడిగా వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "चावल और मूंग दाल को नमक के साथ नरम होने तक पकाएं।",
                    "2 बड़े चम्मच घी/तेल गरम करें, काली मिर्च, जीरा, अदरक और काजू भूनें।",
                    "तड़के को पोंगल में मिलाएं और गरमागरम परोसें।"
                )
            )
        ),
        Recipe(
            id = "9",
            title = mapOf(
                AppLanguage.ENGLISH to "Madurai Chicken Curry",
                AppLanguage.TELUGU to "మధురై చికెన్ కర్రీ",
                AppLanguage.HINDI to "मदुरै चिकन करी"
            ),
            cuisine = "Tamil Nadu",
            isVeg = false,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Curries",
            prepTimeMins = 40,
            rating = 4.8,
            baseSpice = "Spicy",
            ingredients = listOf("Chicken", "Onion", "Tomato", "Ginger", "Garlic"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Heat 3 tbsp oil and sauté shallots, curry leaves, and 3 green chillies.",
                    "Add ginger-garlic paste, tomatoes, roasted coconut masala, and salt.",
                    "Add chicken and simmer for 20 minutes until tender."
                ),
                AppLanguage.TELUGU to listOf(
                    "3 టేబుల్ స్పూన్ల నూనె వేడి చేసి చిన్న ఉల్లిపాయలు, కరివేపాకు, 3 పచ్చిమిర్చి వేయించండి.",
                    "అల్లం-వెల్లుల్లి పేస్ట్, టమాటాలు, కొబ్బరి మసాలా మరియు ఉప్పు వేయండి.",
                    "చికెన్ వేసి 20 నిమిషాలు మెత్తగా ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "3 बड़े चम्मच तेल गरम करें और छोटे प्याज, करी पत्ता व 3 हरी मिर्च भूनें।",
                    "अदरक-लहसुन पेस्ट, टमाटर, भुना नारियल मसाला और नमक डालें।",
                    "चिकन डालें और 20 मिनट तक नरम होने तक पकाएं।"
                )
            )
        ),
        Recipe(
            id = "10",
            title = mapOf(
                AppLanguage.ENGLISH to "Curd Rice (Thayir Sadam)",
                AppLanguage.TELUGU to "పెరుగు అన్నం",
                AppLanguage.HINDI to "दही चावल"
            ),
            cuisine = "Tamil Nadu",
            isVeg = true,
            mealType = "Lunch",
            foodType = "Light Food",
            category = "Rice",
            prepTimeMins = 15,
            rating = 4.7,
            baseSpice = "Less Spicy",
            ingredients = listOf("Rice", "Ginger"),
            allergens = listOf("Milk"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Mash warm cooked rice with fresh curd, milk, and salt.",
                    "Heat 1 tbsp oil and temper mustard seeds, 1 green chilli, ginger, and curry leaves.",
                    "Mix tempering into the curd rice and garnish with pomegranate."
                ),
                AppLanguage.TELUGU to listOf(
                    "వేడి అన్నాన్ని మెత్తగా చేసి పెరుగు, పాలు మరియు ఉప్పు కలపండి.",
                    "1 టేబుల్ స్పూన్ నూనె వేడి చేసి ఆవాలు, 1 పచ్చిమిర్చి, అల్లం మరియు కరివేపాకు వేయించండి.",
                    "ఈ తాలింపును పెరుగు అన్నంలో కలిపి దానిమ్మ గింజలతో వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "गरम पके चावल को ताजा दही, दूध और नमक के साथ मैश करें।",
                    "1 बड़ा चम्मच तेल गरम करें और राई, 1 हरी मिर्च, अदरक व करी पत्ता चटकाएं।",
                    "तड़के को दही चावल में मिलाएं और अनार के दानों से सजाएं।"
                )
            )
        ),

        // ================= 3. MAHARASHTRA CUISINE =================
        Recipe(
            id = "11",
            title = mapOf(
                AppLanguage.ENGLISH to "Kanda Poha",
                AppLanguage.TELUGU to "కాందా పోహా (అటుకులు)",
                AppLanguage.HINDI to "कांदा पोहा"
            ),
            cuisine = "Maharashtra",
            isVeg = true,
            mealType = "Breakfast",
            foodType = "Light Food",
            category = "Tiffins",
            prepTimeMins = 15,
            rating = 4.6,
            baseSpice = "Less Spicy",
            ingredients = listOf("Onion", "Peanuts"),
            allergens = listOf("Peanuts"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Rinse flattened rice (poha) gently and drain water.",
                    "Heat 2 tbsp oil, roast peanuts, mustard seeds, 2 green chillies, and sliced onions.",
                    "Add turmeric, salt, and soaked poha; steam covered for 3 minutes."
                ),
                AppLanguage.TELUGU to listOf(
                    "అటుకులను నీటితో శుభ్రంగా కడిగి నీరు వడకట్టండి.",
                    "2 టేబుల్ స్పూన్ల నూనె వేడి చేసి పల్లీలు, ఆవాలు, 2 పచ్చిమిర్చి మరియు ఉల్లిపాయలు వేయించండి.",
                    "పసుపు, ఉప్పు మరియు అటుకులు వేసి 3 నిమిషాలు ఆవిరిపై ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "पोहे को हल्के हाथों से धोकर पानी निकाल दें।",
                    "2 बड़े चम्मच तेल गरम करें, मूंगफली, राई, 2 हरी मिर्च और प्याज भूनें।",
                    "हल्दी, नमक और भीगा पोहा डालें; 3 मिनट ढककर पकाएं।"
                )
            )
        ),
        Recipe(
            id = "12",
            title = mapOf(
                AppLanguage.ENGLISH to "Masala Bhaat",
                AppLanguage.TELUGU to "మహారాష్ట్ర మసాలా బాత్",
                AppLanguage.HINDI to "मसाला भात"
            ),
            cuisine = "Maharashtra",
            isVeg = true,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Rice",
            prepTimeMins = 30,
            rating = 4.7,
            baseSpice = "Medium",
            ingredients = listOf("Rice", "Onion", "Tomato", "Ginger", "Garlic"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Heat 2 tbsp oil and sauté onions, ginger-garlic paste, and tomatoes.",
                    "Add goda masala, 2 green chillies, salt, and soaked rice.",
                    "Add water and cook until rice grains are fluffy."
                ),
                AppLanguage.TELUGU to listOf(
                    "2 టేబుల్ స్పూన్ల నూనె వేడి చేసి ఉల్లిపాయలు, అల్లం-వెల్లుల్లి పేస్ట్ మరియు టమాటాలు వేయించండి.",
                    "గోడా మసాలా, 2 పచ్చిమిర్చి, ఉప్పు మరియు నానబెట్టిన బియ్యం వేయండి.",
                    "తగినన్ని నీళ్లు పోసి అన్నం పొడిపొడిగా ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "2 बड़े चम्मच तेल गरम करें और प्याज, अदरक-लहसुन पेस्ट व टमाटर भूनें।",
                    "गोडा मसाला, 2 हरी मिर्च, नमक और भीगे चावल डालें।",
                    "पानी डालें और चावल खिले-खिले होने तक पकाएं।"
                )
            )
        ),
        Recipe(
            id = "13",
            title = mapOf(
                AppLanguage.ENGLISH to "Kolhapuri Chicken",
                AppLanguage.TELUGU to "కొల్హాపురి చికెన్",
                AppLanguage.HINDI to "कोल्हापुरी चिकन"
            ),
            cuisine = "Maharashtra",
            isVeg = false,
            mealType = "Dinner",
            foodType = "Heavy Food",
            category = "Curries",
            prepTimeMins = 45,
            rating = 4.8,
            baseSpice = "Spicy",
            ingredients = listOf("Chicken", "Onion", "Tomato", "Ginger", "Garlic"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Roast dry coconut, sesame, and red chillies; grind into Kolhapuri masala.",
                    "Heat 3 tbsp oil, fry onions, ginger-garlic paste, and chicken with salt.",
                    "Add Kolhapuri masala and water; simmer for 20 minutes."
                ),
                AppLanguage.TELUGU to listOf(
                    "ఎండు కొబ్బరి, నువ్వులు, ఎండుమిర్చి వేయించి కొల్హాపురి మసాలా పొడి చేయండి.",
                    "3 టేబుల్ స్పూన్ల నూనె వేడి చేసి ఉల్లిపాయలు, అల్లం-వెల్లుల్లి పేస్ట్, చికెన్ మరియు ఉప్పు వేయించండి.",
                    "కొల్హాపురి మసాలా మరియు నీళ్లు పోసి 20 నిమిషాలు ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "सूखा नारियल, तिल और लाल मिर्च भूनकर कोल्हापुरी मसाला पीस लें।",
                    "3 बड़े चम्मच तेल गरम करें, प्याज, अदरक-लहसुन पेस्ट, चिकन और नमक भूनें।",
                    "कोल्हापुरी मसाला और पानी डालकर 20 मिनट धीमी आंच पर पकाएं।"
                )
            )
        ),
        Recipe(
            id = "14",
            title = mapOf(
                AppLanguage.ENGLISH to "Batata Vada",
                AppLanguage.TELUGU to "బటాటా వడ",
                AppLanguage.HINDI to "बटाटा वड़ा"
            ),
            cuisine = "Maharashtra",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Light Food",
            category = "Snacks",
            prepTimeMins = 25,
            rating = 4.7,
            baseSpice = "Medium",
            ingredients = listOf("Garlic", "Ginger"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Mash boiled potatoes with crushed garlic, ginger, 2 green chillies, turmeric, and salt.",
                    "Shape into balls and dip in seasoned gram flour (besan) batter.",
                    "Fry in hot oil until golden and serve with green chutney."
                ),
                AppLanguage.TELUGU to listOf(
                    "ఉడికించిన బంగాళాదుంపలను వెల్లుల్లి, అల్లం, 2 పచ్చిమిర్చి, పసుపు మరియు ఉప్పుతో మెదపండి.",
                    "ఉండలుగా చేసి శనగపిండి మిశ్రమంలో ముంచండి.",
                    "వేడి నూనెలో బంగారు రంగు వచ్చేవరకు వేయించి చట్నీతో వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "उबले आलू को कुटे लहसुन, अदरक, 2 हरी मिर्च, हल्दी और नमक के साथ मैश करें।",
                    "गोले बनाएं और बेसन के घोल में डुबोएं।",
                    "गरम तेल में सुनहरा होने तक तलें और हरी चटनी के साथ परोसें।"
                )
            )
        ),

        // ================= 4. NORTH INDIAN CUISINE =================
        Recipe(
            id = "15",
            title = mapOf(
                AppLanguage.ENGLISH to "Butter Chicken",
                AppLanguage.TELUGU to "బటర్ చికెన్",
                AppLanguage.HINDI to "बटर चिकन"
            ),
            cuisine = "North Indian",
            isVeg = false,
            mealType = "Dinner",
            foodType = "Heavy Food",
            category = "Curries",
            prepTimeMins = 45,
            rating = 4.9,
            baseSpice = "Less Spicy",
            ingredients = listOf("Chicken", "Onion", "Tomato", "Ginger", "Garlic"),
            allergens = listOf("Milk", "Nuts"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Marinate chicken with yogurt, ginger-garlic paste, and salt, then pan-sear in 2 tbsp oil.",
                    "Blend cooked tomatoes, onions, and cashews into a smooth puree.",
                    "Simmer chicken in the creamy tomato gravy with butter for 12 minutes."
                ),
                AppLanguage.TELUGU to listOf(
                    "చికెన్‌కు పెరుగు, అల్లం-వెల్లుల్లి పేస్ట్ మరియు ఉప్పు పట్టించి 2 టేబుల్ స్పూన్ల నూనెలో వేయించండి.",
                    "ఉడికించిన టమాటాలు, ఉల్లిపాయలు మరియు జీడిపప్పును మెత్తగా పేస్ట్ చేయండి.",
                    "ఈ టమాటా గ్రేవీలో చికెన్, వెన్న వేసి 12 నిమిషాలు ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "चिकन को दही, अदरक-लहसुन पेस्ट और नमक के साथ मैरीनेट कर 2 बड़े चम्मच तेल में भूनें।",
                    "पके टमाटर, प्याज और काजू को पीसकर चिकनी प्यूरी बना लें।",
                    "मक्खन और टमाटर की ग्रेवी में चिकन डालकर 12 मिनट धीमी आंच पर पकाएं।"
                )
            )
        ),
        Recipe(
            id = "16",
            title = mapOf(
                AppLanguage.ENGLISH to "Jeera Rice",
                AppLanguage.TELUGU to "జీరా రైస్",
                AppLanguage.HINDI to "जीरा राइस"
            ),
            cuisine = "North Indian",
            isVeg = true,
            mealType = "Lunch",
            foodType = "Light Food",
            category = "Rice",
            prepTimeMins = 20,
            rating = 4.6,
            baseSpice = "Less Spicy",
            ingredients = listOf("Rice", "Onion"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Heat 2 tbsp oil in a pot and splutter cumin seeds and 1 green chilli.",
                    "Add soaked basmati rice, salt, and water.",
                    "Cover and simmer for 12 minutes until tender."
                ),
                AppLanguage.TELUGU to listOf(
                    "గిన్నెలో 2 టేబుల్ స్పూన్ల నూనె వేడి చేసి జీలకర్ర మరియు 1 పచ్చిమిర్చి వేయించండి.",
                    "నానబెట్టిన బాస్మతి బియ్యం, ఉప్పు మరియు నీళ్లు పోయండి.",
                    "మూత పెట్టి 12 నిమిషాలు మెత్తగా ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "बर्तन में 2 बड़े चम्मच तेल गरम करें और जीरा व 1 हरी मिर्च चटकाएं।",
                    "भीगे बासमती चावल, नमक और पानी डालें।",
                    "ढककर 12 मिनट तक नरम होने तक पकाएं।"
                )
            )
        ),
        Recipe(
            id = "17",
            title = mapOf(
                AppLanguage.ENGLISH to "Paneer Bhurji",
                AppLanguage.TELUGU to "పనీర్ బుర్జీ",
                AppLanguage.HINDI to "पनीर भुर्जी"
            ),
            cuisine = "North Indian",
            isVeg = true,
            mealType = "Breakfast",
            foodType = "Light Food",
            category = "Curries",
            prepTimeMins = 20,
            rating = 4.7,
            baseSpice = "Medium",
            ingredients = listOf("Onion", "Tomato", "Ginger", "Garlic"),
            allergens = listOf("Milk"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Heat 2 tbsp oil, sauté cumin, onions, ginger-garlic, and 2 green chillies.",
                    "Add chopped tomatoes, turmeric, chilli powder, and salt.",
                    "Fold in crumbled paneer and cook for 4 minutes."
                ),
                AppLanguage.TELUGU to listOf(
                    "2 టేబుల్ స్పూన్ల నూనె వేడి చేసి జీలకర్ర, ఉల్లిపాయలు, అల్లం-వెల్లుల్లి, 2 పచ్చిమిర్చి వేయించండి.",
                    "టమాటాలు, పసుపు, కారం మరియు ఉప్పు వేసి మగ్గనివ్వండి.",
                    "తురిమిన పనీర్ వేసి 4 నిమిషాలు ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "2 बड़े चम्मच तेल गरम करें, जीरा, प्याज, अदरक-लहसुन और 2 हरी मिर्च भूनें।",
                    "कटे टमाटर, हल्दी, मिर्च पाउडर और नमक डालें।",
                    "मसला हुआ पनीर डालकर 4 मिनट पकाएं।"
                )
            )
        ),
        Recipe(
            id = "18",
            title = mapOf(
                AppLanguage.ENGLISH to "Aloo Tikki Chaat",
                AppLanguage.TELUGU to "ఆలూ టిక్కీ చాట్",
                AppLanguage.HINDI to "आलू टिक्की चाट"
            ),
            cuisine = "North Indian",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Light Food",
            category = "Snacks",
            prepTimeMins = 25,
            rating = 4.8,
            baseSpice = "Medium",
            ingredients = listOf("Onion", "Ginger"),
            allergens = listOf("Milk"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Mash boiled potatoes with roasted cumin, ginger, 2 green chillies, and salt; shape into patties.",
                    "Pan-fry patties in 2 tbsp oil until crisp and golden.",
                    "Top with yogurt, tamarind chutney, and chopped onions."
                ),
                AppLanguage.TELUGU to listOf(
                    "ఉడికించిన బంగాళాదుంపలను జీలకర్ర, అల్లం, 2 పచ్చిమిర్చి మరియు ఉప్పుతో కలిపి టిక్కీలుగా చేయండి.",
                    "2 టేబుల్ స్పూన్ల నూనెలో రెండు వైపులా క్రిస్పీగా కాల్చండి.",
                    "పైన పెరుగు, చింతపండు చట్నీ మరియు ఉల్లిపాయలు వేసి వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "उबले आलू में भुना जीरा, अदरक, 2 हरी मिर्च और नमक मिलाकर टिक्की बनाएं।",
                    "2 बड़े चम्मच तेल में टिक्कियों को सुनहरा होने तक सेकें।",
                    "ऊपर से दही, इमली की चटनी और कटे प्याज डालकर परोसें।"
                )
            )
        ),

        // ================= 5. CHINESE CUISINE =================
        Recipe(
            id = "19",
            title = mapOf(
                AppLanguage.ENGLISH to "Chicken Fried Rice",
                AppLanguage.TELUGU to "చికెన్ ఫ్రైడ్ రైస్",
                AppLanguage.HINDI to "चिकन फ्राइड राइस"
            ),
            cuisine = "Chinese",
            isVeg = false,
            mealType = "Dinner",
            foodType = "Heavy Food",
            category = "Rice",
            prepTimeMins = 25,
            rating = 4.7,
            baseSpice = "Medium",
            ingredients = listOf("Rice", "Chicken", "Egg", "Onion", "Garlic"),
            allergens = listOf("Egg", "Soy", "Gluten"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Heat 3 tbsp oil in a wok, scramble eggs, and stir-fry diced chicken and garlic.",
                    "Add chopped onions, 2 green chillies, and cooked cold rice.",
                    "Toss on high flame with soy sauce, pepper, and salt for 3 minutes."
                ),
                AppLanguage.TELUGU to listOf(
                    "కడాయిలో 3 టేబుల్ స్పూన్ల నూనె వేడి చేసి గుడ్లు, చికెన్ ముక్కలు మరియు వెల్లుల్లి వేయించండి.",
                    "తరిగిన ఉల్లిపాయలు, 2 పచ్చిమిర్చి మరియు ఉడికించిన అన్నం వేయండి.",
                    "సోయా సాస్, మిరియాల పొడి మరియు ఉప్పు వేసి 3 నిమిషాలు హై ఫ్లేమ్‌పై కలపండి."
                ),
                AppLanguage.HINDI to listOf(
                    "कड़ाही में 3 बड़े चम्मच तेल गरम करें, अंडे, चिकन के टुकड़े और लहसुन भूनें।",
                    "कटे प्याज, 2 हरी मिर्च और पके हुए चावल डालें।",
                    "सोया सॉस, काली मिर्च और नमक डालकर तेज़ आंच पर 3 मिनट टॉस करें।"
                )
            )
        ),
        Recipe(
            id = "20",
            title = mapOf(
                AppLanguage.ENGLISH to "Veg Hakka Noodles",
                AppLanguage.TELUGU to "వెజ్ హక్కా నూడుల్స్",
                AppLanguage.HINDI to "वेज हक्का नूडल्स"
            ),
            cuisine = "Chinese",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Light Food",
            category = "Snacks",
            prepTimeMins = 20,
            rating = 4.6,
            baseSpice = "Medium",
            ingredients = listOf("Onion", "Garlic", "Ginger"),
            allergens = listOf("Gluten", "Soy"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Boil noodles until al dente, drain, and toss with 1 tbsp oil.",
                    "Stir-fry sliced onions, garlic, ginger, and 2 green chillies in 2 tbsp oil.",
                    "Toss noodles with soy sauce, vinegar, pepper, and salt on high heat."
                ),
                AppLanguage.TELUGU to listOf(
                    "నూడుల్స్ ఉడికించి నీరు వడకట్టి 1 టేబుల్ స్పూన్ నూనె కలపండి.",
                    "2 టేబుల్ స్పూన్ల నూనెలో ఉల్లిపాయలు, వెల్లుల్లి, అల్లం, 2 పచ్చిమిర్చి వేయించండి.",
                    "నూడుల్స్, సోయా సాస్, మిరియాల పొడి మరియు ఉప్పు వేసి హై ఫ్లేమ్‌పై కలపండి."
                ),
                AppLanguage.HINDI to listOf(
                    "नूडल्स उबालकर छान लें और 1 बड़ा चम्मच तेल लगाकर अलग रखें।",
                    "2 बड़े चम्मच तेल में प्याज, लहसुन, अदरक और 2 हरी मिर्च भूनें।",
                    "नूडल्स, सोया सॉस, सिरका, काली मिर्च और नमक डालकर तेज़ आंच पर टॉस करें।"
                )
            )
        ),
        Recipe(
            id = "21",
            title = mapOf(
                AppLanguage.ENGLISH to "Chilli Chicken",
                AppLanguage.TELUGU to "చిల్లీ చికెన్",
                AppLanguage.HINDI to "चिली चिकन"
            ),
            cuisine = "Chinese",
            isVeg = false,
            mealType = "Snacks",
            foodType = "Heavy Food",
            category = "Snacks",
            prepTimeMins = 30,
            rating = 4.8,
            baseSpice = "Spicy",
            ingredients = listOf("Chicken", "Onion", "Garlic", "Ginger"),
            allergens = listOf("Soy", "Gluten", "Egg"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Coat chicken cubes in cornflour, ginger-garlic, and salt; fry until crisp.",
                    "Heat 2 tbsp oil, sauté diced onions, garlic, and 4 green chillies.",
                    "Toss fried chicken with soy sauce and chilli sauce for 2 minutes."
                ),
                AppLanguage.TELUGU to listOf(
                    "చికెన్ ముక్కలకు కార్న్‌ఫ్లోర్, అల్లం-వెల్లుల్లి, ఉప్పు పట్టించి క్రిస్పీగా వేయించండి.",
                    "2 టేబుల్ స్పూన్ల నూనె వేడి చేసి ఉల్లిపాయ ముక్కలు, వెల్లుల్లి, 4 పచ్చిమిర్చి వేయించండి.",
                    "వేయించిన చికెన్, సోయా సాస్ మరియు చిల్లీ సాస్ వేసి 2 నిమిషాలు కలపండి."
                ),
                AppLanguage.HINDI to listOf(
                    "चिकन के टुकड़ों पर कॉर्नफ्लोर, अदरक-लहसुन और नमक लगाकर कुरकुरा तल लें।",
                    "2 बड़े चम्मच तेल गरम करें, प्याज, लहसुन और 4 हरी मिर्च भूनें।",
                    "तले चिकन को सोया सॉस और चिली सॉस के साथ 2 मिनट टॉस करें।"
                )
            )
        ),

        // ================= 6. CONTINENTAL CUISINE =================
        Recipe(
            id = "22",
            title = mapOf(
                AppLanguage.ENGLISH to "Garlic Herb Omelette",
                AppLanguage.TELUGU to "గార్లిక్ హెర్బ్ ఆమ్లెట్",
                AppLanguage.HINDI to "गार्लिक हर्ब ऑमलेट"
            ),
            cuisine = "Continental",
            isVeg = false,
            mealType = "Breakfast",
            foodType = "Light Food",
            category = "Tiffins",
            prepTimeMins = 10,
            rating = 4.6,
            baseSpice = "Less Spicy",
            ingredients = listOf("Egg", "Onion", "Tomato", "Garlic"),
            allergens = listOf("Egg", "Milk"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Whisk 3 eggs with minced garlic, chopped onions, tomatoes, and salt.",
                    "Heat 2 tbsp oil/butter in a non-stick pan and pour the egg mixture.",
                    "Cook on low flame for 3 minutes, fold, and serve warm."
                ),
                AppLanguage.TELUGU to listOf(
                    "3 కోడిగుడ్లను తరిగిన వెల్లుల్లి, ఉల్లిపాయలు, టమాటాలు మరియు ఉప్పుతో బాగా గిలకొట్టండి.",
                    "పాన్‌లో 2 టేబుల్ స్పూన్ల నూనె/వెన్న వేడి చేసి గుడ్డు మిశ్రమాన్ని పోయండి.",
                    "తక్కువ మంటపై 3 నిమిషాలు కాల్చి మడిచి వేడిగా వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "3 अंडों को बारीक कटे लहसुन, प्याज, टमाटर और नमक के साथ फेंट लें।",
                    "पैन में 2 बड़े चम्मच तेल/मक्खन गरम करें और अंडे का मिश्रण डालें।",
                    "धीमी आंच पर 3 मिनट पकाएं, मोड़ें और गरमागरम परोसें।"
                )
            )
        ),
        Recipe(
            id = "23",
            title = mapOf(
                AppLanguage.ENGLISH to "Creamy Tomato Basil Pasta",
                AppLanguage.TELUGU to "టమాటో బేసిల్ పాస్తా",
                AppLanguage.HINDI to "टमाटर बेसिल पास्ता"
            ),
            cuisine = "Continental",
            isVeg = true,
            mealType = "Dinner",
            foodType = "Heavy Food",
            category = "Tiffins",
            prepTimeMins = 25,
            rating = 4.7,
            baseSpice = "Less Spicy",
            ingredients = listOf("Tomato", "Onion", "Garlic"),
            allergens = listOf("Gluten", "Milk"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Boil penne pasta in salted water until tender and drain.",
                    "Heat 2 tbsp oil, sauté garlic and onions, then simmer crushed tomatoes with salt.",
                    "Toss pasta in the tomato-herb sauce and finish with cheese."
                ),
                AppLanguage.TELUGU to listOf(
                    "ఉప్పు నీటిలో పాస్తా ఉడికించి నీరు వడకట్టండి.",
                    "2 టేబుల్ స్పూన్ల నూనె వేడి చేసి వెల్లుల్లి, ఉల్లిపాయలు వేయించి టమాటా గుజ్జు మరియు ఉప్పు వేసి ఉడికించండి.",
                    "ఉడికించిన పాస్తా మరియు చీజ్ వేసి బాగా కలపండి."
                ),
                AppLanguage.HINDI to listOf(
                    "नमक वाले पानी में पास्ता उबालकर छान लें।",
                    "2 बड़े चम्मच तेल गरम करें, लहसुन व प्याज भूनें, फिर टमाटर प्यूरी और नमक डालकर पकाएं।",
                    "पास्ता और चीज़ डालकर अच्छी तरह मिलाएं।"
                )
            )
        ),
        Recipe(
            id = "24",
            title = mapOf(
                AppLanguage.ENGLISH to "Grilled Herb Chicken Breast",
                AppLanguage.TELUGU to "గ్రిల్డ్ హెర్బ్ చికెన్",
                AppLanguage.HINDI to "ग्रिल्ड हर्ब चिकन"
            ),
            cuisine = "Continental",
            isVeg = false,
            mealType = "Lunch",
            foodType = "Light Food",
            category = "Curries",
            prepTimeMins = 25,
            rating = 4.8,
            baseSpice = "Less Spicy",
            ingredients = listOf("Chicken", "Garlic"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Marinate chicken breast with minced garlic, black pepper, herbs, and salt.",
                    "Heat 2 tbsp oil in a grill pan and sear chicken for 6 minutes per side.",
                    "Rest for 3 minutes and serve with steamed vegetables."
                ),
                AppLanguage.TELUGU to listOf(
                    "చికెన్ ముక్కలకు వెల్లుల్లి, మిరియాల పొడి, హెర్బ్స్ మరియు ఉప్పు పట్టించి నానబెట్టండి.",
                    "పాన్‌లో 2 టేబుల్ స్పూన్ల నూనె వేడి చేసి రెండు వైపులా 6 నిమిషాలు కాల్చండి.",
                    "3 నిమిషాలు ఆగి ఉడికించిన కూరగాయలతో వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "चिकन ब्रेस्ट को बारीक लहसुन, काली मिर्च, हर्ब्स और नमक के साथ मैरीनेट करें।",
                    "ग्रिल पैन में 2 बड़े चम्मच तेल गरम करें और दोनों तरफ 6-6 मिनट सेकें।",
                    "3 मिनट बाद उबली सब्जियों के साथ परोसें।"
                )
            )
        ),

        // ================= 7. ADDITIONAL CHINESE CUISINE =================
        Recipe(
            id = "25",
            title = mapOf(
                AppLanguage.ENGLISH to "Veg Manchurian",
                AppLanguage.TELUGU to "వెజ్ మంచూరియన్",
                AppLanguage.HINDI to "वेज मंचूरियन"
            ),
            cuisine = "Chinese",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Light Food",
            category = "Snacks",
            prepTimeMins = 35,
            rating = 4.8,
            baseSpice = "Medium",
            ingredients = listOf("Cabbage", "Carrot", "Onion", "Garlic", "Ginger", "Cornflour"),
            allergens = listOf("Gluten", "Soy"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Mix grated cabbage, carrot, cornflour, salt, and pepper. Shape into small balls.",
                    "Deep-fry the vegetable balls until golden and crispy.",
                    "Stir-fry garlic, ginger, onions, soy sauce, and chilli sauce. Add the balls and toss well."
                ),
                AppLanguage.TELUGU to listOf(
                    "తురిమిన క్యాబేజీ, క్యారెట్, కార్న్‌ఫ్లోర్, ఉప్పు మరియు మిరియాలు కలిపి ఉండలుగా చేయండి.",
                    "ఈ ఉండలను బంగారు రంగు వచ్చేవరకు నూనెలో వేయించండి.",
                    "వెల్లుల్లి, అల్లం, ఉల్లిపాయలు, సోయా సాస్ మరియు చిల్లీ సాస్ వేయించి ఉండలను కలపండి."
                ),
                AppLanguage.HINDI to listOf(
                    "कद्दूकस की हुई पत्तागोभी, गाजर, कॉर्नफ्लोर, नमक और काली मिर्च मिलाकर गोले बनाएं।",
                    "सब्जियों के गोलों को सुनहरा और कुरकुरा होने तक तलें।",
                    "लहसुन, अदरक, प्याज, सोया सॉस और चिली सॉस भूनें। गोले डालकर अच्छी तरह मिलाएं।"
                )
            )
        ),
        Recipe(
            id = "26",
            title = mapOf(
                AppLanguage.ENGLISH to "Schezwan Fried Rice",
                AppLanguage.TELUGU to "షెజ్వాన్ ఫ్రైడ్ రైస్",
                AppLanguage.HINDI to "शेज़वान फ्राइड राइस"
            ),
            cuisine = "Chinese",
            isVeg = true,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Rice",
            prepTimeMins = 25,
            rating = 4.7,
            baseSpice = "Spicy",
            ingredients = listOf("Rice", "Carrot", "Cabbage", "Capsicum", "Onion", "Garlic"),
            allergens = listOf("Soy", "Gluten"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Cook rice and allow it to cool. Chop carrot, cabbage, capsicum, and onions.",
                    "Heat oil in a wok and stir-fry garlic and vegetables on high flame.",
                    "Add cooked rice, Schezwan sauce, soy sauce, and salt. Toss well and serve hot."
                ),
                AppLanguage.TELUGU to listOf(
                    "అన్నం వండి చల్లారనివ్వండి. క్యారెట్, క్యాబేజీ, క్యాప్సికమ్ మరియు ఉల్లిపాయలు తరగండి.",
                    "వోక్‌లో నూనె వేడి చేసి వెల్లుల్లి మరియు కూరగాయలను వేయించండి.",
                    "అన్నం, షెజ్వాన్ సాస్, సోయా సాస్ మరియు ఉప్పు వేసి బాగా కలపండి."
                ),
                AppLanguage.HINDI to listOf(
                    "चावल पकाकर ठंडा करें। गाजर, पत्तागोभी, शिमला मिर्च और प्याज काटें।",
                    "कड़ाही में तेल गरम करके लहसुन और सब्जियों को तेज आंच पर भूनें।",
                    "चावल, शेज़वान सॉस, सोया सॉस और नमक डालकर अच्छी तरह मिलाएं।"
                )
            )
        ),

        // ================= 8. ADDITIONAL CONTINENTAL CUISINE =================
        Recipe(
            id = "27",
            title = mapOf(
                AppLanguage.ENGLISH to "Vegetable Cheese Sandwich",
                AppLanguage.TELUGU to "వెజిటబుల్ చీజ్ శాండ్విచ్",
                AppLanguage.HINDI to "वेजिटेबल चीज़ सैंडविच"
            ),
            cuisine = "Continental",
            isVeg = true,
            mealType = "Breakfast",
            foodType = "Light Food",
            category = "Snacks",
            prepTimeMins = 15,
            rating = 4.6,
            baseSpice = "Less Spicy",
            ingredients = listOf("Bread", "Cheese", "Tomato", "Onion", "Capsicum"),
            allergens = listOf("Gluten", "Milk"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Chop tomato, onion, and capsicum into small pieces.",
                    "Spread butter on bread and add vegetables, grated cheese, and pepper.",
                    "Cover with another bread slice and toast until golden and the cheese melts."
                ),
                AppLanguage.TELUGU to listOf(
                    "టమాటా, ఉల్లిపాయ మరియు క్యాప్సికమ్‌ను చిన్న ముక్కలుగా తరగండి.",
                    "బ్రెడ్‌పై వెన్న రాసి కూరగాయలు, తురిమిన చీజ్ మరియు మిరియాల పొడి వేయండి.",
                    "మరో బ్రెడ్ ముక్కతో కప్పి బంగారు రంగు వచ్చేవరకు టోస్ట్ చేయండి."
                ),
                AppLanguage.HINDI to listOf(
                    "टमाटर, प्याज और शिमला मिर्च को छोटे टुकड़ों में काटें।",
                    "ब्रेड पर मक्खन लगाकर सब्जियां, कद्दूकस किया चीज़ और काली मिर्च डालें।",
                    "दूसरी ब्रेड से ढककर सुनहरा होने और चीज़ पिघलने तक टोस्ट करें।"
                )
            )
        ),
        Recipe(
            id = "28",
            title = mapOf(
                AppLanguage.ENGLISH to "Creamy Mushroom Soup",
                AppLanguage.TELUGU to "క్రీమీ మష్రూమ్ సూప్",
                AppLanguage.HINDI to "क्रीमी मशरूम सूप"
            ),
            cuisine = "Continental",
            isVeg = true,
            mealType = "Dinner",
            foodType = "Light Food",
            category = "Soups",
            prepTimeMins = 25,
            rating = 4.7,
            baseSpice = "Less Spicy",
            ingredients = listOf("Mushroom", "Onion", "Garlic", "Milk", "Butter"),
            allergens = listOf("Milk", "Gluten"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Clean and slice mushrooms. Chop onion and garlic.",
                    "Heat butter in a pan and sauté onion, garlic, and mushrooms until soft.",
                    "Add milk and vegetable stock. Simmer, blend until smooth, and serve warm."
                ),
                AppLanguage.TELUGU to listOf(
                    "మష్రూమ్‌లను శుభ్రం చేసి ముక్కలుగా తరగండి. ఉల్లిపాయ మరియు వెల్లుల్లి కోయండి.",
                    "పాన్‌లో వెన్న వేడి చేసి ఉల్లిపాయ, వెల్లుల్లి మరియు మష్రూమ్‌లను వేయించండి.",
                    "పాలు మరియు వెజిటబుల్ స్టాక్ వేసి ఉడికించి మెత్తగా బ్లెండ్ చేసి వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "मशरूम साफ करके काटें। प्याज और लहसुन भी काट लें।",
                    "पैन में मक्खन गरम करके प्याज, लहसुन और मशरूम भूनें।",
                    "दूध और वेजिटेबल स्टॉक डालकर पकाएं। पीसकर गरमागरम परोसें।"
                )
            )
        ),

        // ================= 9. INTERNATIONAL CUISINE =================
        Recipe(
            id = "29",
            title = mapOf(
                AppLanguage.ENGLISH to "Italian Margherita Pizza",
                AppLanguage.TELUGU to "ఇటాలియన్ మార్గెరిటా పిజ్జా",
                AppLanguage.HINDI to "इटालियन मार्गेरिटा पिज़्ज़ा"
            ),
            cuisine = "International",
            region = "Italy",
            isVeg = true,
            mealType = "Dinner",
            foodType = "Heavy Food",
            category = "Snacks",
            prepTimeMins = 35,
            rating = 4.9,
            baseSpice = "Less Spicy",
            ingredients = listOf("Pizza Dough", "Tomato", "Mozzarella Cheese", "Basil", "Olive Oil"),
            allergens = listOf("Gluten", "Milk"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Roll pizza dough into a round base and spread tomato sauce evenly.",
                    "Add mozzarella cheese, fresh basil leaves, and a drizzle of olive oil.",
                    "Bake in a preheated oven at 220°C until the crust is golden and cheese melts."
                ),
                AppLanguage.TELUGU to listOf(
                    "పిజ్జా పిండిని గుండ్రంగా ఒత్తి టమాటా సాస్‌ను సమానంగా రాయండి.",
                    "మోజరెల్లా చీజ్, తాజా బేసిల్ ఆకులు మరియు ఆలివ్ ఆయిల్ వేయండి.",
                    "220°C ముందుగా వేడి చేసిన ఓవెన్‌లో క్రస్ట్ బంగారు రంగు వచ్చే వరకు బేక్ చేయండి."
                ),
                AppLanguage.HINDI to listOf(
                    "पिज़्ज़ा के आटे को गोल बेलकर टमाटर सॉस फैलाएं।",
                    "मोज़ेरेला चीज़, ताजी बेसिल की पत्तियां और थोड़ा जैतून का तेल डालें।",
                    "पहले से गरम 220°C ओवन में क्रस्ट सुनहरा होने और चीज़ पिघलने तक बेक करें।"
                )
            )
        ),
        Recipe(
            id = "30",
            title = mapOf(
                AppLanguage.ENGLISH to "Mexican Vegetable Quesadilla",
                AppLanguage.TELUGU to "మెక్సికన్ వెజిటబుల్ క్వెసడిల్లా",
                AppLanguage.HINDI to "मैक्सिकन वेजिटेबल केसाडिला"
            ),
            cuisine = "International",
            region = "Mexico",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Light Food",
            category = "Snacks",
            prepTimeMins = 20,
            rating = 4.7,
            baseSpice = "Medium",
            ingredients = listOf("Tortilla", "Capsicum", "Onion", "Corn", "Cheese", "Beans"),
            allergens = listOf("Gluten", "Milk"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Sauté chopped capsicum, onions, corn, and cooked beans with salt and pepper.",
                    "Place the vegetable mixture and grated cheese on one half of a tortilla.",
                    "Fold and toast on a pan until both sides are golden and cheese melts."
                ),
                AppLanguage.TELUGU to listOf(
                    "క్యాప్సికమ్, ఉల్లిపాయలు, మొక్కజొన్న మరియు ఉడికించిన బీన్స్‌ను ఉప్పు, మిరియాలతో వేయించండి.",
                    "టోర్టిల్లాలో ఒక వైపు కూరగాయల మిశ్రమం మరియు తురిమిన చీజ్ వేయండి.",
                    "మడిచి పాన్‌పై రెండు వైపులా బంగారు రంగు వచ్చే వరకు కాల్చండి."
                ),
                AppLanguage.HINDI to listOf(
                    "शिमला मिर्च, प्याज, मक्का और उबले बीन्स को नमक और काली मिर्च के साथ भूनें।",
                    "टॉर्टिला के एक हिस्से पर सब्जियों का मिश्रण और कद्दूकस किया चीज़ रखें।",
                    "मोड़कर पैन पर दोनों तरफ सुनहरा होने और चीज़ पिघलने तक सेंकें।"
                )
            )
        ),
        Recipe(
            id = "31",
            title = mapOf(
                AppLanguage.ENGLISH to "American Pancakes",
                AppLanguage.TELUGU to "అమెరికన్ పాన్‌కేక్స్",
                AppLanguage.HINDI to "अमेरिकन पैनकेक"
            ),
            cuisine = "International",
            region = "USA",
            isVeg = true,
            mealType = "Breakfast",
            foodType = "Light Food",
            category = "Tiffins",
            prepTimeMins = 20,
            rating = 4.8,
            baseSpice = "Less Spicy",
            ingredients = listOf("Flour", "Milk", "Sugar", "Baking Powder", "Butter"),
            allergens = listOf("Gluten", "Milk", "Egg"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Mix flour, sugar, baking powder, milk, and egg into a smooth batter.",
                    "Heat a lightly buttered pan and pour a small portion of batter.",
                    "Flip when bubbles appear and cook the other side until golden. Serve with honey."
                ),
                AppLanguage.TELUGU to listOf(
                    "పిండి, చక్కెర, బేకింగ్ పౌడర్, పాలు మరియు గుడ్డు కలిపి మెత్తని పిండి తయారు చేయండి.",
                    "వెన్న రాసిన పాన్ వేడి చేసి కొద్దిగా పిండి పోయండి.",
                    "బుడగలు వచ్చినప్పుడు తిప్పి మరో వైపు బంగారు రంగు వచ్చే వరకు కాల్చి తేనెతో వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "मैदा, चीनी, बेकिंग पाउडर, दूध और अंडा मिलाकर चिकना घोल बनाएं।",
                    "हल्के मक्खन लगे पैन को गरम करके थोड़ा घोल डालें।",
                    "बुलबुले आने पर पलटें और दूसरी तरफ सुनहरा होने तक पकाएं। शहद के साथ परोसें।"
                )
            )
        ),
        Recipe(
            id = "32",
            title = mapOf(
                AppLanguage.ENGLISH to "Spaghetti Aglio e Olio",
                AppLanguage.TELUGU to "స్పఘెట్టి అగ్లియో ఎ ఒలియో",
                AppLanguage.HINDI to "स्पेगेटी अग्लियो ए ओलियो"
            ),
            cuisine = "International",
            region = "Italy",
            isVeg = true,
            mealType = "Dinner",
            foodType = "Light Food",
            category = "Tiffins",
            prepTimeMins = 20,
            rating = 4.8,
            baseSpice = "Medium",
            ingredients = listOf("Spaghetti", "Garlic", "Olive Oil", "Chilli Flakes", "Parsley"),
            allergens = listOf("Gluten"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Boil spaghetti in salted water until al dente. Reserve some pasta water.",
                    "Heat olive oil and gently sauté sliced garlic and chilli flakes.",
                    "Add spaghetti and a little pasta water. Toss with parsley and serve hot."
                ),
                AppLanguage.TELUGU to listOf(
                    "ఉప్పు నీటిలో స్పఘెట్టిని మెత్తగా కాకుండా ఉడికించి కొద్దిగా పాస్తా నీటిని పక్కన పెట్టండి.",
                    "ఆలివ్ ఆయిల్ వేడి చేసి వెల్లుల్లి ముక్కలు మరియు చిల్లీ ఫ్లేక్స్ వేయించండి.",
                    "స్పఘెట్టి మరియు కొద్దిగా పాస్తా నీరు వేసి పార్స్లీతో కలిపి వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "नमक वाले पानी में स्पेगेटी को अल डेंटे तक उबालें और थोड़ा पास्ता पानी बचाएं।",
                    "जैतून का तेल गरम करके कटे लहसुन और चिली फ्लेक्स हल्के भूनें।",
                    "स्पेगेटी और थोड़ा पास्ता पानी डालें। पार्सले मिलाकर गरमागरम परोसें।"
                )
            )
        ),

        // ================= 10. FAMOUS INDIAN STREET FOODS =================
        Recipe(
            id = "33",
            title = mapOf(
                AppLanguage.ENGLISH to "Pani Puri (Golgappa)",
                AppLanguage.TELUGU to "పానీ పూరి (గోల్‌గప్పా)",
                AppLanguage.HINDI to "पानी पूरी (गोलगप्पा)"
            ),
            cuisine = "Street Food",
            region = "Pan-India",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Light Food",
            category = "Snacks",
            prepTimeMins = 25,
            rating = 4.9,
            baseSpice = "Spicy",
            ingredients = listOf("Potato", "Chickpeas", "Mint", "Coriander", "Tamarind", "Puri"),
            allergens = listOf("Gluten"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Blend mint, coriander, green chillies, tamarind, cumin, and salt with cold water to make spiced pani.",
                    "Mash boiled potatoes and chickpeas with chaat masala and salt for the filling.",
                    "Crack the top of crispy puris, stuff with potato filling, dip in spiced water, and eat immediately."
                ),
                AppLanguage.TELUGU to listOf(
                    "పుదీనా, కొత్తిమీర, పచ్చిమిర్చి, చింతపండు, జీలకర్ర మరియు ఉప్పుతో చల్లని నీరు కలిపి మసాలా పానీ తయారు చేయండి.",
                    "ఉడికించిన బంగాళాదుంపలు, శనగలను చాట్ మసాలా మరియు ఉప్పుతో కలిపి స్టఫింగ్ సిద్ధం చేయండి.",
                    "క్రిస్పీ పూరీల మధ్యలో బంగాళాదుంప మిశ్రమం పెట్టి, పానీలో ముంచి వెంటనే తినండి."
                ),
                AppLanguage.HINDI to listOf(
                    "पुदीना, धनिया, हरी मिर्च, इमली, जीरा और नमक को ठंडे पानी के साथ पीसकर तीखा पानी बनाएं।",
                    "उबले आलू और छोले को चाट मसाला व नमक के साथ मिलाकर भरावन तैयार करें।",
                    "कुरकुरी पूरी में आलू-छोले भरें, मसालेदार पानी में डुबोएं और तुरंत खाएं।"
                )
            )
        ),
        Recipe(
            id = "34",
            title = mapOf(
                AppLanguage.ENGLISH to "Mumbai Vada Pav",
                AppLanguage.TELUGU to "ముంబై వడ పావ్",
                AppLanguage.HINDI to "मुंबई वड़ा पाव"
            ),
            cuisine = "Street Food",
            region = "Maharashtra",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Heavy Food",
            category = "Snacks",
            prepTimeMins = 25,
            rating = 4.8,
            baseSpice = "Medium",
            ingredients = listOf("Potato", "Garlic", "Ginger", "Gram Flour", "Pav Bread"),
            allergens = listOf("Gluten", "Peanuts"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Temper mustard seeds, curry leaves, green chillies, garlic, and ginger; mix into mashed boiled potatoes with salt.",
                    "Shape into patties, dip in spiced gram flour batter, and deep-fry until golden.",
                    "Slice pav buns, spread garlic-peanut chutney and green chutney, place the hot vada inside, and serve."
                ),
                AppLanguage.TELUGU to listOf(
                    "ఆవాలు, కరివేపాకు, పచ్చిమిర్చి, వెల్లుల్లి, అల్లం వేయించి ఉడికించిన బంగాళాదుంపలలో కలిపి వడలుగా చేయండి.",
                    "శనగపిండి మిశ్రమంలో ముంచి బంగారు రంగు వచ్చేవరకు నూనెలో వేయించండి.",
                    "పావ్ బన్‌ను చీల్చి చట్నీలు రాసి వేడి వడ పెట్టి వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "राई, करी पत्ता, हरी मिर्च, लहसुन और अदरक का तड़का लगाकर उबले मैश आलू में मिलाएं व टिक्की बनाएं।",
                    "बेसन के घोल में डुबोकर सुनहरा और कुरकुरा तल लें।",
                    "पाव को बीच से काटें, चटनी लगाएं, गरम वड़ा रखें और परोसें।"
                )
            )
        ),
        Recipe(
            id = "35",
            title = mapOf(
                AppLanguage.ENGLISH to "Hyderabad Mirchi Bajji",
                AppLanguage.TELUGU to "హైదరాబాద్ మిర్చి బజ్జీ",
                AppLanguage.HINDI to "हैदराबाद मिर्ची बज्जी"
            ),
            cuisine = "Street Food",
            region = "Telangana",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Heavy Food",
            category = "Snacks",
            prepTimeMins = 20,
            rating = 4.9,
            baseSpice = "Spicy",
            ingredients = listOf("Green Chillies", "Gram Flour", "Rice Flour", "Onion", "Lemon"),
            allergens = listOf("Gluten"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Slit thick bajji chillies lengthwise and remove excess seeds if preferred.",
                    "Whisk gram flour, a pinch of rice flour, carom seeds, turmeric, and salt with water into a thick batter.",
                    "Coat each chilli evenly, deep-fry until golden, slit and stuff with chopped onions and lemon juice."
                ),
                AppLanguage.TELUGU to listOf(
                    "లావుగా ఉండే బజ్జీ మిరపకాయలను నిలువుగా చీల్చి గింజలు తీయండి.",
                    "శనగపిండి, కొద్దిగా బియ్యప్పిండి, వాము, పసుపు మరియు ఉప్పుతో చిక్కని పిండి కలపండి.",
                    "మిరపకాయలను పిండిలో ముంచి వేయించండి; మధ్యలో చీల్చి ఉల్లిపాయలు, నిమ్మరసం పెట్టి వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "मोटी हरी मिर्च को चीरें और चाहें तो बीज निकाल दें।",
                    "बेसन, थोड़ा चावल का आटा, अजवाइन, हल्दी और नमक को पानी के साथ मिलाकर गाढ़ा घोल बनाएं।",
                    "मिर्च को घोल में लपेटकर सुनहरा तलें, बीच से काटकर कटा प्याज व नींबू रस भरें।"
                )
            )
        ),
        Recipe(
            id = "36",
            title = mapOf(
                AppLanguage.ENGLISH to "Delhi Chole Bhature",
                AppLanguage.TELUGU to "ఢిల్లీ చోలే భటూరే",
                AppLanguage.HINDI to "दिल्ली छोले भटूरे"
            ),
            cuisine = "Street Food",
            region = "North India",
            isVeg = true,
            mealType = "Breakfast",
            foodType = "Heavy Food",
            category = "Snacks",
            prepTimeMins = 45,
            rating = 4.8,
            baseSpice = "Spicy",
            ingredients = listOf("Chickpeas", "Onion", "Tomato", "Ginger", "Garlic", "Flour"),
            allergens = listOf("Gluten", "Milk"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Simmer soaked chickpeas with tea bag or spices until tender, then cook in onion-tomato-ginger-garlic masala.",
                    "Knead flour with yogurt, baking powder, and salt; rest, roll into oval discs, and deep-fry until puffed.",
                    "Serve hot puffed bhature with spicy chole, sliced onions, and green chillies."
                ),
                AppLanguage.TELUGU to listOf(
                    "నానబెట్టిన శనగలను ఉడికించి ఉల్లిపాయ-టమాటా-అల్లం-వెల్లుల్లి మసాలాలో చిక్కగా ఉడికించండి.",
                    "మైదా పిండిలో పెరుగు, బేకింగ్ పౌడర్, ఉప్పు కలిపి పిండి తడిపి పూరీలుగా ఒత్తి నూనెలో పొంగేలా వేయించండి.",
                    "వేడి భటూరేలను కారం చోలే, ఉల్లిపాయ ముక్కలతో వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "उबले काबुली चने को प्याज-टमाटर-अदरक-लहसुन मसाले के साथ गाढ़ा पकाएं।",
                    "मैदा में दही, बेकिंग पाउडर और नमक मिलाकर नरम आटा गूंथें, बेलें और फुला-फुला तलें।",
                    "गरमागरम भटूरे को मसालेदार छोले, प्याज और हरी मिर्च के साथ परोसें।"
                )
            )
        ),
        Recipe(
            id = "37",
            title = mapOf(
                AppLanguage.ENGLISH to "Kolkata Kati Roll",
                AppLanguage.TELUGU to "కోల్‌కతా కాటీ రోల్",
                AppLanguage.HINDI to "कोलकाता काठी रोल"
            ),
            cuisine = "Street Food",
            region = "West Bengal",
            isVeg = false,
            mealType = "Dinner",
            foodType = "Heavy Food",
            category = "Snacks",
            prepTimeMins = 30,
            rating = 4.7,
            baseSpice = "Medium",
            ingredients = listOf("Chicken", "Egg", "Onion", "Flour", "Lemon"),
            allergens = listOf("Gluten", "Egg"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Cook spiced diced chicken with onions and green chillies until dry and flavorful.",
                    "Roll wheat/refined flour paratha, pan-cook with a beaten egg spread on one side until crisp.",
                    "Place chicken filling, sliced onions, chaat masala, and lemon juice on the paratha and roll tightly."
                ),
                AppLanguage.TELUGU to listOf(
                    "మసాలాలు, ఉల్లిపాయలతో చికెన్ ముక్కలను పొడిగా వేయించండి.",
                    "పరాటాను పాన్‌పై కాల్చి ఒక వైపు గిలకొట్టిన గుడ్డు వేసి క్రిస్పీగా కాల్చండి.",
                    "పరాటాపై చికెన్, ఉల్లిపాయలు, నిమ్మరసం పెట్టి రోల్ చేసి వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "मसाले, प्याज और हरी मिर्च के साथ चिकन के टुकड़ों को भूनकर सूखा पकाएं।",
                    "पराठा बेलकर तवे पर सेकें और एक तरफ फेंटा अंडा फैलाकर कुरकुरा बना लें।",
                    "पराठे पर चिकन, कटा प्याज, चाट मसाला और नींबू रस रखकर रोल करें।"
                )
            )
        ),
        Recipe(
            id = "38",
            title = mapOf(
                AppLanguage.ENGLISH to "Jhalmuri",
                AppLanguage.TELUGU to "ఝల్మురి (మసాలా బొరుగులు)",
                AppLanguage.HINDI to "झालमुड़ी"
            ),
            cuisine = "Street Food",
            region = "West Bengal",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Light Food",
            category = "Snacks",
            prepTimeMins = 10,
            rating = 4.6,
            baseSpice = "Spicy",
            ingredients = listOf("Puffed Rice", "Onion", "Tomato", "Peanuts", "Mustard Oil"),
            allergens = listOf("Peanuts"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Combine crispy puffed rice with finely chopped onions, tomatoes, green chillies, and roasted peanuts.",
                    "Add roasted chickpeas, chaat masala, salt, and a generous drizzle of mustard oil.",
                    "Shake or toss briskly in a bowl and serve immediately before it softens."
                ),
                AppLanguage.TELUGU to listOf(
                    "క్రిస్పీ బొరుగులలో సన్నగా తరిగిన ఉల్లిపాయలు, టమాటాలు, పచ్చిమిర్చి, వేయించిన పల్లీలు కలపండి.",
                    "పుట్నాలు, చాట్ మసాలా, ఉప్పు మరియు ఆవనూనె వేయండి.",
                    "బాగా కలిపి మెత్తబడకముందే వెంటనే వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "कुरकुरे मुरमुरे में बारीक कटा प्याज, टमाटर, हरी मिर्च और भुनी मूंगफली मिलाएं।",
                    "भुने चने, चाट मसाला, नमक और थोड़ा सरसों का तेल डालें।",
                    "अच्छी तरह मिलाकर नरम होने से पहले तुरंत परोसें।"
                )
            )
        ),

        // ================= 11. FAMOUS WORLD STREET FOODS =================
        Recipe(
            id = "39",
            title = mapOf(
                AppLanguage.ENGLISH to "Mexican Street Tacos (Al Pastor Style)",
                AppLanguage.TELUGU to "మెక్సికన్ స్ట్రీట్ టాకోస్",
                AppLanguage.HINDI to "मेक्सिकन स्ट्रीट टैकोज़"
            ),
            cuisine = "World Street Food",
            region = "Mexico",
            isVeg = false,
            mealType = "Dinner",
            foodType = "Light Food",
            category = "Snacks",
            prepTimeMins = 25,
            rating = 4.9,
            baseSpice = "Medium",
            ingredients = listOf("Corn Tortilla", "Chicken", "Pineapple", "Onion", "Coriander", "Lime"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Pan-sear spiced diced chicken and pineapple chunks until caramelized.",
                    "Warm small corn tortillas on a dry skillet until pliable.",
                    "Top tortillas with chicken, pineapple, diced onions, coriander, and fresh lime juice."
                ),
                AppLanguage.TELUGU to listOf(
                    "మసాలాలు కలిపిన చికెన్ ముక్కలు, పైనాపిల్ ముక్కలను పాన్‌పై వేయించండి.",
                    "చిన్న మొక్కజొన్న టోర్టిల్లాలను పాన్‌పై వేడి చేయండి.",
                    "టోర్టిల్లాలపై చికెన్, పైనాపిల్, ఉల్లిపాయలు, కొత్తిమీర, నిమ్మరసం వేసి వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "मसालेदार चिकन के टुकड़े और अनानास को पैन में सुनहरा होने तक भूनें।",
                    "छोटी मकई की टॉर्टिला को तवे पर हल्का गरम करें।",
                    "टॉर्टिला पर चिकन, अनानास, कटा प्याज, धनिया और नींबू रस डालकर परोसें।"
                )
            )
        ),
        Recipe(
            id = "40",
            title = mapOf(
                AppLanguage.ENGLISH to "Thai Pad Thai Street Noodles",
                AppLanguage.TELUGU to "థాయ్ ప్యాడ్ థాయ్ నూడుల్స్",
                AppLanguage.HINDI to "थाई पैड थाई नूडल्स"
            ),
            cuisine = "World Street Food",
            region = "Thailand",
            isVeg = true,
            mealType = "Dinner",
            foodType = "Heavy Food",
            category = "Snacks",
            prepTimeMins = 20,
            rating = 4.8,
            baseSpice = "Medium",
            ingredients = listOf("Rice Noodles", "Tofu", "Peanuts", "Garlic", "Bean Sprouts", "Lime"),
            allergens = listOf("Peanuts", "Soy"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Soak flat rice noodles in warm water until tender, then drain.",
                    "Stir-fry diced tofu, garlic, and soaked noodles with tamarind sauce, soy sauce, and a touch of sugar.",
                    "Toss in bean sprouts, top with crushed peanuts and lime wedges, and serve hot."
                ),
                AppLanguage.TELUGU to listOf(
                    "ఫ్లాట్ రైస్ నూడుల్స్‌ను గోరువెచ్చని నీటిలో నానబెట్టి నీరు వడకట్టండి.",
                    "టోఫు, వెల్లుల్లి మరియు నూడుల్స్‌ను చింతపండు సాస్, సోయా సాస్, కొద్దిగా చక్కెరతో వేయించండి.",
                    "బీన్ స్ప్రౌట్స్, పల్లీలు మరియు నిమ్మచెక్కలతో కలిపి వేడిగా వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "चपटे चावल के नूडल्स को गुनगुने पानी में भिगोकर छान लें।",
                    "टोफू, लहसुन और नूडल्स को इमली सॉस, सोया सॉस व थोड़ी चीनी के साथ भूनें।",
                    "बीन्स स्प्राउट्स, कुटी मूंगफली और नींबू के साथ गरमागरम परोसें।"
                )
            )
        ),
        Recipe(
            id = "41",
            title = mapOf(
                AppLanguage.ENGLISH to "Japanese Takoyaki (Savory Octopus/Veg Balls)",
                AppLanguage.TELUGU to "జపనీస్ తకోయాకి బాల్స్",
                AppLanguage.HINDI to "जापानी ताकोयाकी बॉल्स"
            ),
            cuisine = "World Street Food",
            region = "Japan",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Light Food",
            category = "Snacks",
            prepTimeMins = 25,
            rating = 4.7,
            baseSpice = "Less Spicy",
            ingredients = listOf("Flour", "Egg", "Cabbage", "Spring Onion", "Ginger"),
            allergens = listOf("Gluten", "Egg", "Soy"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Whisk flour, egg, stock/water, and salt into a smooth batter; finely chop cabbage, spring onion, and ginger.",
                    "Pour batter into a greased takoyaki/aebleskiver pan, add vegetables, and turn with skewers as it cooks.",
                    "Cook until spherical and golden outside, then drizzle savory sauce and mayo."
                ),
                AppLanguage.TELUGU to listOf(
                    "మైదా, గుడ్డు, నీరు, ఉప్పుతో పిండి కలపండి; క్యాబేజీ, ఉల్లికాడలు, అల్లం సన్నగా తరగండి.",
                    "నూనె రాసిన గుంత పాన్‌లో పిండి, కూరగాయలు వేసి పుల్లతో తిప్పుతూ గుండ్రంగా కాల్చండి.",
                    "బంగారు రంగు వచ్చాక సాస్ మరియు మయోన్నైస్ వేసి వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "मैदा, अंडा, पानी और नमक मिलाकर घोल बनाएं; पत्तागोभी, हरा प्याज व अदरक बारीक काटें।",
                    "चिकने पैन के सांचों में घोल व सब्जियां डालकर घुमाते हुए गोल-गोल पकाएं।",
                    "सुनहरा होने पर सॉस और मेयोनेज़ डालकर परोसें।"
                )
            )
        ),
        Recipe(
            id = "42",
            title = mapOf(
                AppLanguage.ENGLISH to "Turkish Falafel Wrap",
                AppLanguage.TELUGU to "టర్కిష్ ఫలాఫెల్ రాప్",
                AppLanguage.HINDI to "तुर्की फलाफेल रैप"
            ),
            cuisine = "World Street Food",
            region = "Middle East",
            isVeg = true,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Snacks",
            prepTimeMins = 30,
            rating = 4.8,
            baseSpice = "Medium",
            ingredients = listOf("Chickpeas", "Garlic", "Parsley", "Cumin", "Flatbread", "Tomato"),
            allergens = listOf("Gluten", "Sesame"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Pulse soaked chickpeas, garlic, parsley, cumin, salt, and a little flour into a coarse mixture.",
                    "Form small patties or balls and shallow/deep-fry until crisp and browned.",
                    "Wrap falafel in warm flatbread with sliced tomatoes, onions, and sesame-yogurt sauce."
                ),
                AppLanguage.TELUGU to listOf(
                    "నానబెట్టిన శనగలు, వెల్లుల్లి, పార్స్లీ, జీలకర్ర, ఉప్పు, కొద్దిగా పిండి కలిపి బరకగా రుబ్బండి.",
                    "చిన్న ఉండలుగా చేసి క్రిస్పీగా వేయించండి.",
                    "ఫ్లాట్‌బ్రెడ్‌లో ఫలాఫెల్, టమాటాలు, ఉల్లిపాయలు, సాస్ పెట్టి చుట్టి వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "भीगे चने, लहसुन, पार्सले, जीरा, नमक और थोड़ा आटा मिलाकर दरदरा मिश्रण पीस लें।",
                    "छोटी टिक्की या गोले बनाकर कुरकुरा होने तक तलें।",
                    "फ्लैटब्रेड में फलाफेल, टमाटर, प्याज और सॉस रखकर लपेटें व परोसें।"
                )
            )
        ),
        Recipe(
            id = "43",
            title = mapOf(
                AppLanguage.ENGLISH to "Korean Tteokbokki (Spicy Rice Cakes)",
                AppLanguage.TELUGU to "కొరియన్ త్తేయోక్బోక్కి",
                AppLanguage.HINDI to "कोरियाई त्तेओकबोक्की"
            ),
            cuisine = "World Street Food",
            region = "South Korea",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Heavy Food",
            category = "Snacks",
            prepTimeMins = 20,
            rating = 4.7,
            baseSpice = "Spicy",
            ingredients = listOf("Rice Cakes", "Garlic", "Spring Onion", "Chilli Paste", "Sesame Seeds"),
            allergens = listOf("Soy", "Sesame"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Simmer chilli paste, garlic, a pinch of sugar, and water/stock in a pan until a glossy sauce forms.",
                    "Add chewy rice cakes and cook for 8–10 minutes until tender and coated in sauce.",
                    "Top with sliced spring onions and toasted sesame seeds before serving."
                ),
                AppLanguage.TELUGU to listOf(
                    "కారం పేస్ట్, వెల్లుల్లి, కొద్దిగా చక్కెర, నీరు పాన్‌లో వేసి చిక్కని సాస్ తయారు చేయండి.",
                    "రైస్ కేక్స్ వేసి 8–10 నిమిషాలు మెత్తగా సాస్ పట్టేలా ఉడికించండి.",
                    "ఉల్లికాడలు మరియు నువ్వులతో అలంకరించి వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "चिली पेस्ट, लहसुन, थोड़ी चीनी और पानी को पैन में उबालकर गाढ़ी सॉस बनाएं।",
                    "राइस केक डालकर 8–10 मिनट तक नरम और सॉस में लिपटने तक पकाएं।",
                    "कटा हरा प्याज और भुने तिल डालकर परोसें।"
                )
            )
        ),
        Recipe(
            id = "44",
            title = mapOf(
                AppLanguage.ENGLISH to "Belgian Street Waffles",
                AppLanguage.TELUGU to "బెల్జియన్ స్ట్రీట్ వాఫల్స్",
                AppLanguage.HINDI to "बेल्जियन स्ट्रीट वाफल्स"
            ),
            cuisine = "World Street Food",
            region = "Europe",
            isVeg = true,
            mealType = "Breakfast",
            foodType = "Light Food",
            category = "Tiffins",
            prepTimeMins = 20,
            rating = 4.8,
            baseSpice = "Less Spicy",
            ingredients = listOf("Flour", "Milk", "Butter", "Sugar", "Baking Powder"),
            allergens = listOf("Gluten", "Milk", "Egg"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Whisk flour, baking powder, sugar, melted butter, milk, and egg into a batter.",
                    "Preheat a waffle iron, brush with butter or oil, and pour batter evenly.",
                    "Bake until crisp and golden, then dust with powdered sugar or drizzle honey."
                ),
                AppLanguage.TELUGU to listOf(
                    "మైదా, బేకింగ్ పౌడర్, చక్కెర, కరిగించిన వెన్న, పాలు, గుడ్డు కలిపి పిండి తయారు చేయండి.",
                    "వాఫల్ ఐరన్‌ను వేడి చేసి వెన్న రాసి పిండి పోయండి.",
                    "క్రిస్పీగా బంగారు రంగు వచ్చే వరకు కాల్చి చక్కెర పొడి లేదా తేనెతో వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "मैदा, बेकिंग पाउडर, चीनी, पिघला मक्खन, दूध और अंडा मिलाकर घोल बनाएं।",
                    "वाफल आयरन गरम करें, मक्खन लगाएं और घोल डालें।",
                    "कुरकुरा और सुनहरा होने तक पकाएं, फिर चीनी पाउडर या शहद के साथ परोसें।"
                )
            )
        )
    )
}