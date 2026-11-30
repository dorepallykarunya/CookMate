package com.cookmate.database

import com.cookmate.model.AppLanguage
import com.cookmate.model.Recipe

object SampleRecipes {
    val list = listOf(
        // ================= 1. TELUGU CUISINE — ANDHRA (15 Dishes) =================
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
            id = "101",
            title = mapOf(
                AppLanguage.ENGLISH to "Andhra Kodi Pulao",
                AppLanguage.TELUGU to "ఆంధ్రా కోడి పులావ్",
                AppLanguage.HINDI to "आंध्रा कोडी पुलाव"
            ),
            cuisine = "Telugu",
            region = "Andhra",
            isVeg = false,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Rice",
            prepTimeMins = 50,
            rating = 4.9,
            baseSpice = "Spicy",
            ingredients = listOf("Rice", "Chicken", "Onion", "Tomato", "Ginger", "Garlic"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Marinate chicken with spices, ginger-garlic paste, curd, and salt.",
                    "Sauté onions, green chillies, and tomatoes in ghee and oil, then add chicken.",
                    "Add soaked rice, hot water, and spices; cook covered until rice and chicken are done."
                ),
                AppLanguage.TELUGU to listOf(
                    "చికెన్‌కు మసాలాలు, అల్లం-వెల్లుల్లి పేస్ట్, పెరుగు, ఉప్పు కలిపి నానబెట్టండి.",
                    "నెయ్యి, నూనెలో ఉల్లిపాయలు, పచ్చిమిర్చి, టమాటాలు వేయించి చికెన్ కలపండి.",
                    "నానబెట్టిన బియ్యం, వేడి నీరు పోసి మూత పెట్టి పులావ్ ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "चिकन को मसाले, अदरक-लहसुन पेस्ट, दही और नमक के साथ मैरीनेट करें।",
                    "घी और तेल में प्याज, हरी मिर्च व टमाटर भूनकर चिकन डालें।",
                    "भीगे चावल और गरम पानी डालकर ढककर पकाएं।"
                )
            )
        ),
        Recipe(
            id = "102",
            title = mapOf(
                AppLanguage.ENGLISH to "Andhra Pappu Charu",
                AppLanguage.TELUGU to "ఆంధ్రా పప్పు చారు",
                AppLanguage.HINDI to "आंध्रा पप्पू चारू"
            ),
            cuisine = "Telugu",
            region = "Andhra",
            isVeg = true,
            mealType = "Lunch",
            foodType = "Light Food",
            category = "Curries",
            prepTimeMins = 30,
            rating = 4.8,
            baseSpice = "Medium",
            ingredients = listOf("Lentils", "Tomato", "Onion", "Garlic", "Tamarind"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Pressure cook toor dal until soft and mash smoothly with salt.",
                    "Simmer dal with tamarind extract, chopped tomatoes, onions, and sambar powder.",
                    "Temper mustard seeds, cumin, garlic, red chillies, and curry leaves in oil and pour over."
                ),
                AppLanguage.TELUGU to listOf(
                    "కందిపప్పును మెత్తగా ఉడికించి ఉప్పు వేసి మెదపండి.",
                    "పప్పులో చింతపండు రసం, టమాటాలు, ఉల్లిపాయలు, పప్పుచారు పొడి వేసి మరిగించండి.",
                    "ఆవాలు, జీలకర్ర, వెల్లుల్లి, ఎండుమిర్చి, కరివేపాకు పోపు కలిపి వేడిగా వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "तुअर दाल को नरम उबालकर नमक के साथ मसल लें।",
                    "दाल में इमली का रस, कटे टमाटर, प्याज और मसाला डालकर उबालें।",
                    "राई, जीरा, लहसुन, सूखी मिर्च और करी पत्ते का तड़का लगाकर परोसें।"
                )
            )
        ),
        Recipe(
            id = "103",
            title = mapOf(
                AppLanguage.ENGLISH to "Upma Pesarattu",
                AppLanguage.TELUGU to "ఉప్మా పెసరట్టు",
                AppLanguage.HINDI to "उपमा पेसरट्टू"
            ),
            cuisine = "Telugu",
            region = "Andhra",
            isVeg = true,
            mealType = "Breakfast",
            foodType = "Light Food",
            category = "Tiffins",
            prepTimeMins = 25,
            rating = 4.8,
            baseSpice = "Medium",
            ingredients = listOf("Rice", "Onion", "Ginger"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Prepare soft rava upma separately with onions, green chillies, ginger, and salt.",
                    "Spread green gram batter on a hot tawa and drizzle oil.",
                    "Place warm upma in the center, fold the pesarattu, and serve with chutney."
                ),
                AppLanguage.TELUGU to listOf(
                    "ఉల్లిపాయలు, పచ్చిమిర్చి, అల్లం, ఉప్పు వేసి మెత్తని రవ్వ ఉప్మా తయారు చేయండి.",
                    "వేడి పెనంపై పెసరట్టు పోసి నూనె వేయండి.",
                    "మధ్యలో ఉప్మా పెట్టి మడిచి చట్నీతో వేడిగా వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "प्याज, हरी मिर्च, अदरक और नमक डालकर नरम सूजी उपमा तैयार करें।",
                    "गरम तवे पर मूंग दाल का घोल फैलाकर तेल डालें।",
                    "बीच में उपमा रखकर मोड़ें और चटनी के साथ परोसें।"
                )
            )
        ),
        Recipe(
            id = "104",
            title = mapOf(
                AppLanguage.ENGLISH to "Andhra Chicken Fry (Vepudu)",
                AppLanguage.TELUGU to "ఆంధ్రా కోడి వేపుడు",
                AppLanguage.HINDI to "आंध्रा चिकन फ्राई (वेपुडु)"
            ),
            cuisine = "Telugu",
            region = "Andhra",
            isVeg = false,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Snacks",
            prepTimeMins = 40,
            rating = 4.9,
            baseSpice = "Spicy",
            ingredients = listOf("Chicken", "Onion", "Ginger", "Garlic", "Curry Leaves"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Cook chicken pieces with turmeric, ginger-garlic paste, salt, and little water until dry.",
                    "Heat oil in a heavy pan and fry curry leaves, green chillies, and onions.",
                    "Add cooked chicken, chilli powder, and garam masala; roast until crisp and coated."
                ),
                AppLanguage.TELUGU to listOf(
                    "చికెన్ ముక్కలకు పసుపు, అల్లం-వెల్లుల్లి పేస్ట్, ఉప్పు వేసి నీరు ఇంకే వరకు ఉడికించండి.",
                    "పాన్‌లో నూనె వేడి చేసి కరివేపాకు, పచ్చిమిర్చి, ఉల్లిపాయలు వేయించండి.",
                    "చికెన్, కారం, మసాలా వేసి దోరగా వేయించి వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "चिकन को हल्दी, अदरक-लहसुन पेस्ट, नमक और थोड़े पानी के साथ सूखा होने तक पकाएं।",
                    "पैन में तेल गरम करके करी पत्ता, हरी मिर्च और प्याज भूनें।",
                    "चिकन, मिर्च पाउडर और गरम मसाला डालकर कुरकुरा भूनें।"
                )
            )
        ),
        Recipe(
            id = "105",
            title = mapOf(
                AppLanguage.ENGLISH to "Tomato Pappu",
                AppLanguage.TELUGU to "టమాటా పప్పు",
                AppLanguage.HINDI to "टमाटर पप्पू"
            ),
            cuisine = "Telugu",
            region = "Andhra",
            isVeg = true,
            mealType = "Lunch",
            foodType = "Light Food",
            category = "Curries",
            prepTimeMins = 30,
            rating = 4.7,
            baseSpice = "Medium",
            ingredients = listOf("Lentils", "Tomato", "Onion", "Garlic", "Green Chillies"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Cook toor dal with chopped tomatoes, green chillies, turmeric, and little water until soft.",
                    "Mash with salt and chilli powder until well blended.",
                    "Temper mustard seeds, cumin, garlic, and curry leaves in oil and mix in."
                ),
                AppLanguage.TELUGU to listOf(
                    "కందిపప్పు, టమాటా ముక్కలు, పచ్చిమిర్చి, పసుపు వేసి మెత్తగా ఉడికించండి.",
                    "ఉప్పు, కారం వేసి మెత్తగా మెదపండి.",
                    "ఆవాలు, జీలకర్ర, వెల్లుల్లి, కరివేపాకు పోపు కలిపి వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "दाल, कटे टमाटर, हरी मिर्च और हल्दी को नरम होने तक उबालें।",
                    "नमक और मिर्च पाउडर डालकर अच्छी तरह मसल लें।",
                    "राई, जीरा, लहसुन और करी पत्ते का तड़का मिलाकर परोसें।"
                )
            )
        ),
        Recipe(
            id = "106",
            title = mapOf(
                AppLanguage.ENGLISH to "Andhra Egg Roast",
                AppLanguage.TELUGU to "ఆంధ్రా ఎగ్ రోస్ట్",
                AppLanguage.HINDI to "आंध्रा एग रोस्ट"
            ),
            cuisine = "Telugu",
            region = "Andhra",
            isVeg = false,
            mealType = "Dinner",
            foodType = "Heavy Food",
            category = "Curries",
            prepTimeMins = 25,
            rating = 4.7,
            baseSpice = "Spicy",
            ingredients = listOf("Egg", "Onion", "Tomato", "Ginger", "Garlic"),
            allergens = listOf("Egg"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Boil eggs, peel, score lightly, and pan-fry with turmeric and salt.",
                    "Sauté finely chopped onions, ginger-garlic paste, green chillies, and tomatoes in oil.",
                    "Add spices and toss the eggs in the thick masala until coated."
                ),
                AppLanguage.TELUGU to listOf(
                    "కోడిగుడ్లు ఉడికించి గాట్లు పెట్టి పసుపు, ఉప్పుతో వేయించండి.",
                    "నూనెలో ఉల్లిపాయలు, అల్లం-వెల్లుల్లి పేస్ట్, పచ్చిమిర్చి, టమాటాలు వేయించండి.",
                    "మసాలాలు వేసి గుడ్లను మసాలాలో బాగా కలిపి వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "उबले अंडों को छीलकर हल्का चीरा लगाएं और हल्दी व नमक के साथ भूनें।",
                    "तेल में प्याज, अदरक-लहसुन पेस्ट, हरी मिर्च और टमाटर भूनें।",
                    "मसाले डालकर अंडों को मसाले में अच्छी तरह लपेटें।"
                )
            )
        ),
        Recipe(
            id = "107",
            title = mapOf(
                AppLanguage.ENGLISH to "Andhra Bendakaya Fry",
                AppLanguage.TELUGU to "ఆంధ్రా బెండకాయ వేపుడు",
                AppLanguage.HINDI to "आंध्रा भिंडी फ्राई"
            ),
            cuisine = "Telugu",
            region = "Andhra",
            isVeg = true,
            mealType = "Lunch",
            foodType = "Light Food",
            category = "Snacks",
            prepTimeMins = 25,
            rating = 4.7,
            baseSpice = "Medium",
            ingredients = listOf("Onion", "Garlic", "Peanuts"),
            allergens = listOf("Peanuts"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Wash and pat dry okra completely, then slice into rounds.",
                    "Heat oil, add mustard seeds, crushed garlic, and sliced onions, then add okra.",
                    "Stir-fry on medium flame with salt, chilli powder, and crushed roasted peanuts until crisp."
                ),
                AppLanguage.TELUGU to listOf(
                    "బెండకాయలను తుడిచి చిన్న ముక్కలుగా తరగండి.",
                    "నూనెలో ఆవాలు, దంచిన వెల్లుల్లి, ఉల్లిపాయలు వేసి బెండకాయ ముక్కలు కలపండి.",
                    "ఉప్పు, కారం, పల్లీల పొడి వేసి క్రిస్పీగా వేయించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "भिंडी को धोकर सुखाएं और गोल टुकड़ों में काट लें।",
                    "तेल में राई, कुटा लहसुन और प्याज डालकर भिंडी भूनें।",
                    "नमक, मिर्च पाउडर और कुटी मूंगफली डालकर कुरकुरा होने तक भूनें।"
                )
            )
        ),
        Recipe(
            id = "108",
            title = mapOf(
                AppLanguage.ENGLISH to "Dondakaya Karam Fry",
                AppLanguage.TELUGU to "దొండకాయ కారం వేపుడు",
                AppLanguage.HINDI to "कुंदरू कारम फ्राई"
            ),
            cuisine = "Telugu",
            region = "Andhra",
            isVeg = true,
            mealType = "Lunch",
            foodType = "Light Food",
            category = "Snacks",
            prepTimeMins = 30,
            rating = 4.7,
            baseSpice = "Spicy",
            ingredients = listOf("Garlic", "Peanuts", "Onion"),
            allergens = listOf("Peanuts"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Slice ivy gourd (dondakaya) lengthwise and sauté in oil until tender and browned.",
                    "Crush garlic, roasted peanuts, and dried red chillies with salt into coarse karam.",
                    "Toss the cooked ivy gourd with the garlic-peanut spice mix for 3 minutes."
                ),
                AppLanguage.TELUGU to listOf(
                    "దొండకాయలను చీల్చి నూనెలో మెత్తగా బంగారు రంగు వచ్చేవరకు వేయించండి.",
                    "వెల్లుల్లి, వేయించిన పల్లీలు, ఎండుమిర్చి, ఉప్పు కలిపి కారం పొడి చేయండి.",
                    "దొండకాయ ముక్కలలో కారం పొడి వేసి 3 నిమిషాలు కలపండి."
                ),
                AppLanguage.HINDI to listOf(
                    "कुंदरू को लंबाई में काटकर तेल में नरम और सुनहरा होने तक भूनें।",
                    "लहसुन, भुनी मूंगफली, सूखी लाल मिर्च और नमक को दरदरा पीस लें।",
                    "भुने कुंदरू में यह मसाला मिलाकर 3 मिनट भूनें।"
                )
            )
        ),
        Recipe(
            id = "109",
            title = mapOf(
                AppLanguage.ENGLISH to "Punugulu (Andhra Rice Fritters)",
                AppLanguage.TELUGU to "పునుగులు",
                AppLanguage.HINDI to "पुनugulu (आंध्रा पकोड़े)"
            ),
            cuisine = "Telugu",
            region = "Andhra",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Light Food",
            category = "Snacks",
            prepTimeMins = 20,
            rating = 4.8,
            baseSpice = "Medium",
            ingredients = listOf("Rice", "Onion", "Ginger"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Mix fermented rice-lentil batter with finely chopped onions, ginger, green chillies, and salt.",
                    "Drop small spoonfuls into hot oil on medium flame.",
                    "Fry until golden and crisp, then serve hot with peanut or ginger chutney."
                ),
                AppLanguage.TELUGU to listOf(
                    "పులిసిన పిండిలో తరిగిన ఉల్లిపాయలు, అల్లం, పచ్చిమిర్చి, ఉప్పు కలపండి.",
                    "వేడి నూనెలో చిన్న ఉండలుగా వేయండి.",
                    "బంగారు రంగు వచ్చేవరకు వేయించి చట్నీతో వేడిగా వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "खमीर वाले चावल-दाल के घोल में कटा प्याज, अदरक, हरी मिर्च और नमक मिलाएं।",
                    "गरम तेल में छोटे-छोटे पकोड़े डालें।",
                    "सुनहरा और कुरकुरा होने तक तलकर चटनी के साथ परोसें।"
                )
            )
        ),
        Recipe(
            id = "110",
            title = mapOf(
                AppLanguage.ENGLISH to "Andhra Fish Curry (Chepala Pulusu)",
                AppLanguage.TELUGU to "చేపల పులుసు",
                AppLanguage.HINDI to "आंध्रा फिश करी (चेपला पुलुसु)"
            ),
            cuisine = "Telugu",
            region = "Andhra",
            isVeg = false,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Curries",
            prepTimeMins = 40,
            rating = 4.9,
            baseSpice = "Spicy",
            ingredients = listOf("Onion", "Tomato", "Garlic", "Ginger", "Tamarind"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Simmer tamarind extract with onions, green chillies, ginger-garlic paste, chilli powder, and salt.",
                    "Once the tangy gravy boils and oil rises, gently slide in cleaned fish pieces.",
                    "Swirl the pan gently without stirring with a spoon and simmer for 12 minutes."
                ),
                AppLanguage.TELUGU to listOf(
                    "చింతపండు రసంలో ఉల్లిపాయలు, పచ్చిమిర్చి, అల్లం-వెల్లుల్లి పేస్ట్, కారం, ఉప్పు వేసి మరిగించండి.",
                    "పులుసు మరుగుతుండగా శుభ్రం చేసిన చేప ముక్కలు వేయండి.",
                    "గరిటెతో కలపకుండా పాన్‌ను తిప్పుతూ 12 నిమిషాలు ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "इमली के रस में प्याज, हरी मिर्च, अदरक-लहसुन पेस्ट, मिर्च पाउडर और नमक डालकर उबालें।",
                    "ग्रेवी उबलने लगे तो साफ मछली के टुकड़े धीरे से डालें।",
                    "कड़ाही को हल्के से हिलाते हुए 12 मिनट धीमी आंच पर पकाएं।"
                )
            )
        ),
        Recipe(
            id = "111",
            title = mapOf(
                AppLanguage.ENGLISH to "Chintakaya Pulihora (Tamarind Rice)",
                AppLanguage.TELUGU to "చింతకాయ పులిహోర",
                AppLanguage.HINDI to "चिंताकाया पुलिहोरा"
            ),
            cuisine = "Telugu",
            region = "Andhra",
            isVeg = true,
            mealType = "Lunch",
            foodType = "Light Food",
            category = "Rice",
            prepTimeMins = 25,
            rating = 4.8,
            baseSpice = "Medium",
            ingredients = listOf("Rice", "Peanuts", "Tamarind", "Green Chillies"),
            allergens = listOf("Peanuts"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Spread cooked rice on a wide plate with a little oil and salt to cool.",
                    "Cook tamarind paste with turmeric, salt, and slit green chillies in oil until thick.",
                    "Temper mustard seeds, chana dal, peanuts, and curry leaves; mix into rice with tamarind paste."
                ),
                AppLanguage.TELUGU to listOf(
                    "వండిన అన్నాన్ని పళ్లెంలో వేసి కొద్దిగా నూనె, ఉప్పు కలిపి చల్లారనివ్వండి.",
                    "నూనెలో చింతపండు పేస్ట్, పసుపు, ఉప్పు, పచ్చిమిర్చి వేసి చిక్కగా ఉడికించండి.",
                    "ఆవాలు, శనగపప్పు, పల్లీలు, కరివేపాకు పోపు కలిపి అన్నంలో కలపండి."
                ),
                AppLanguage.HINDI to listOf(
                    "पके चावल को थाली में थोड़ा तेल और नमक मिलाकर ठंडा करें।",
                    "तेल में इमली का पेस्ट, हल्दी, नमक और हरी मिर्च डालकर गाढ़ा पकाएं।",
                    "राई, चना दाल, मूंगफली और करी पत्ते का तड़का लगाकर चावल में मिलाएं।"
                )
            )
        ),
        Recipe(
            id = "112",
            title = mapOf(
                AppLanguage.ENGLISH to "Andhra Kodi Kura with Gongura",
                AppLanguage.TELUGU to "ఆంధ్రా గోంగూర కోడి కూర",
                AppLanguage.HINDI to "आंध्रा गोंगुरा चिकन"
            ),
            cuisine = "Telugu",
            region = "Andhra",
            isVeg = false,
            mealType = "Dinner",
            foodType = "Heavy Food",
            category = "Curries",
            prepTimeMins = 45,
            rating = 4.8,
            baseSpice = "Spicy",
            ingredients = listOf("Chicken", "Gongura", "Onion", "Garlic", "Ginger"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Sauté gongura leaves with green chillies and blend into a smooth paste.",
                    "Cook chicken with onions, ginger-garlic paste, salt, and spices until nearly tender.",
                    "Stir in gongura paste and simmer for 10 minutes until rich and flavorful."
                ),
                AppLanguage.TELUGU to listOf(
                    "గోంగూర ఆకులను పచ్చిమిర్చితో వేయించి మెత్తగా పేస్ట్ చేయండి.",
                    "ఉల్లిపాయలు, అల్లం-వెల్లుల్లి పేస్ట్, ఉప్పు, మసాలాలతో చికెన్ ఉడికించండి.",
                    "గోంగూర పేస్ట్ వేసి 10 నిమిషాలు చిన్న మంటపై ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "गोंगुरा के पत्तों को हरी मिर्च के साथ भूनकर पेस्ट बना लें।",
                    "प्याज, अदरक-लहसुन पेस्ट, नमक और मसालों के साथ चिकन पकाएं।",
                    "गोंगुरा पेस्ट डालकर 10 मिनट धीमी आंच पर पकाएं।"
                )
            )
        ),
        Recipe(
            id = "113",
            title = mapOf(
                AppLanguage.ENGLISH to "Minapa Garelu (Andhra Vada)",
                AppLanguage.TELUGU to "మినప గారెలు",
                AppLanguage.HINDI to "मिनपा गारेलु (उड़द दाल वड़ा)"
            ),
            cuisine = "Telugu",
            region = "Andhra",
            isVeg = true,
            mealType = "Breakfast",
            foodType = "Light Food",
            category = "Tiffins",
            prepTimeMins = 30,
            rating = 4.8,
            baseSpice = "Less Spicy",
            ingredients = listOf("Lentils", "Ginger", "Onion"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Grind soaked urad dal with minimal water, ginger, green chillies, and salt into a fluffy batter.",
                    "Shape batter into rounds with a center hole on a wet cloth or plastic sheet.",
                    "Deep-fry in hot oil until golden brown and serve with sambar or chutney."
                ),
                AppLanguage.TELUGU to listOf(
                    "నానబెట్టిన మినపప్పును అల్లం, పచ్చిమిర్చి, ఉప్పు వేసి మెత్తగా రుబ్బండి.",
                    "తడి వస్త్రంపై గారెలుగా ఒత్తి మధ్యలో రంధ్రం చేయండి.",
                    "వేడి నూనెలో బంగారు రంగు వచ్చేవరకు వేయించి సాంబార్ లేదా చట్నీతో వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "भीगी उड़द दाल को अदरक, हरी मिर्च और नमक के साथ हल्के पानी में पीस लें।",
                    "गीले कपड़े पर बीच में छेद करके वड़े का आकार दें।",
                    "गरम तेल में सुनहरा होने तक तलें और सांभर या चटनी के साथ परोसें।"
                )
            )
        ),

        // ================= 2. TELUGU CUISINE — TELANGANA (15 Dishes) =================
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
        Recipe(
            id = "201",
            title = mapOf(
                AppLanguage.ENGLISH to "Hyderabadi Chicken Dum Biryani",
                AppLanguage.TELUGU to "హైదరాబాదీ చికెన్ దమ్ బిర్యానీ",
                AppLanguage.HINDI to "हैदराबादी चिकन दम बिरयानी"
            ),
            cuisine = "Telugu",
            region = "Telangana",
            isVeg = false,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Rice",
            prepTimeMins = 60,
            rating = 4.9,
            baseSpice = "Spicy",
            ingredients = listOf("Rice", "Chicken", "Onion", "Ginger", "Garlic"),
            allergens = listOf("Milk"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Marinate chicken with curd, fried onions, ginger-garlic paste, mint, spices, and salt.",
                    "Parboil basmati rice with whole spices until 70% cooked.",
                    "Layer rice over marinated chicken, seal, and cook on dum over low heat for 25 minutes."
                ),
                AppLanguage.TELUGU to listOf(
                    "చికెన్‌కు పెరుగు, వేయించిన ఉల్లిపాయలు, అల్లం-వెల్లుల్లి పేస్ట్, పుదీనా, మసాలాలు, ఉప్పు కలపండి.",
                    "బాస్మతి బియ్యాన్ని మసాలాలతో 70% ఉడికించండి.",
                    "చికెన్‌పై అన్నం వేసి మూత పెట్టి 25 నిమిషాలు దమ్ చేయండి."
                ),
                AppLanguage.HINDI to listOf(
                    "चिकन को दही, तली प्याज, अदरक-लहसुन पेस्ट, पुदीना, मसाले और नमक के साथ मैरीनेट करें।",
                    "बासमती चावल को खड़े मसालों के साथ 70% तक उबालें।",
                    "चिकन पर चावल की परत लगाकर ढकें और धीमी आंच पर 25 मिनट दम दें।"
                )
            )
        ),
        Recipe(
            id = "202",
            title = mapOf(
                AppLanguage.ENGLISH to "Telangana Sakinalu",
                AppLanguage.TELUGU to "తెలంగాణ సకినాలు",
                AppLanguage.HINDI to "तेलंगाना सकिनालू"
            ),
            cuisine = "Telugu",
            region = "Telangana",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Light Food",
            category = "Snacks",
            prepTimeMins = 35,
            rating = 4.8,
            baseSpice = "Medium",
            ingredients = listOf("Rice", "Salt"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Soak rice, dry slightly, grind into fine flour, and mix with sesame seeds, carom seeds, and salt.",
                    "Knead with warm water into a firm dough.",
                    "Pipe spiral rings onto a cloth and deep-fry in hot oil until crisp."
                ),
                AppLanguage.TELUGU to listOf(
                    "బియ్యం పిండిలో నువ్వులు, వాము, ఉప్పు కలిపి గోరువెచ్చని నీటితో పిండి కలపండి.",
                    "వస్త్రంపై గుండ్రని సుడులుగా వేయండి.",
                    "వేడి నూనెలో క్రిస్పీగా వచ్చేవరకు వేయించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "चावल के आटे में तिल, अजवाइन और नमक मिलाकर गुनगुने पानी से आटा गूंथें।",
                    "कपड़े पर गोल चकरी की तरह बनाएं।",
                    "गरम तेल में कुरकुरा होने तक तलें।"
                )
            )
        ),
        Recipe(
            id = "203",
            title = mapOf(
                AppLanguage.ENGLISH to "Telangana Mutton Kura",
                AppLanguage.TELUGU to "తెలంగాణ మటన్ కూర",
                AppLanguage.HINDI to "तेलंगाना मटन करी"
            ),
            cuisine = "Telugu",
            region = "Telangana",
            isVeg = false,
            mealType = "Dinner",
            foodType = "Heavy Food",
            category = "Curries",
            prepTimeMins = 55,
            rating = 4.9,
            baseSpice = "Spicy",
            ingredients = listOf("Onion", "Tomato", "Ginger", "Garlic"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Heat oil, sauté onions, green chillies, ginger-garlic paste, and tomatoes with salt.",
                    "Add mutton pieces, turmeric, chilli powder, and coriander powder; sear well.",
                    "Add water and pressure cook or simmer until mutton is tender and gravy thickens."
                ),
                AppLanguage.TELUGU to listOf(
                    "నూనెలో ఉల్లిపాయలు, పచ్చిమిర్చి, అల్లం-వెల్లుల్లి పేస్ట్, టమాటాలు, ఉప్పు వేయించండి.",
                    "మటన్ ముక్కలు, పసుపు, కారం, ధనియాల పొడి వేసి వేయించండి.",
                    "నీళ్లు పోసి మటన్ మెత్తగా ఉడికే వరకు ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "तेल में प्याज, हरी मिर्च, अदरक-लहसुन पेस्ट, टमाटर और नमक डालकर भूनें।",
                    "मटन के टुकड़े, हल्दी, मिर्च पाउडर और धनिया पाउडर डालकर भूनें।",
                    "पानी डालकर मटन नरम होने और ग्रेवी गाढ़ी होने तक पकाएं।"
                )
            )
        ),
        Recipe(
            id = "204",
            title = mapOf(
                AppLanguage.ENGLISH to "Pachi Pulusu",
                AppLanguage.TELUGU to "పచ్చి పులుసు",
                AppLanguage.HINDI to "पच्ची पुलुसु (कच्ची इमली रसम)"
            ),
            cuisine = "Telugu",
            region = "Telangana",
            isVeg = true,
            mealType = "Lunch",
            foodType = "Light Food",
            category = "Curries",
            prepTimeMins = 15,
            rating = 4.8,
            baseSpice = "Medium",
            ingredients = listOf("Onion", "Tamarind", "Green Chillies"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Extract tamarind juice in water and add salt, jaggery pinch, and roasted cumin powder.",
                    "Mix in finely chopped raw onions, roasted green chillies, and coriander leaves.",
                    "Add mustard-cumin-curry leaf tempering and serve with rice."
                ),
                AppLanguage.TELUGU to listOf(
                    "చింతపండు రసంలో ఉప్పు, కొద్దిగా బెల్లం, వేయించిన జీలకర్ర పొడి కలపండి.",
                    "తరిగిన పచ్చి ఉల్లిపాయలు, కాల్చిన పచ్చిమిర్చి, కొత్తిమీర వేయండి.",
                    "ఆవాలు, జీలకర్ర, కరివేపాకు పోపు కలిపి అన్నంతో వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "इमली के रस में नमक, थोड़ा गुड़ और भुना जीरा पाउडर मिलाएं।",
                    "बारीक कटा कच्चा प्याज, भुनी हरी मिर्च और हरा धनिया डालें।",
                    "राई, जीरा और करी पत्ते का तड़का मिलाकर चावल के साथ परोसें।"
                )
            )
        ),
        Recipe(
            id = "205",
            title = mapOf(
                AppLanguage.ENGLISH to "Telangana Natu Kodi Pulusu",
                AppLanguage.TELUGU to "నాటు కోడి పులుసు",
                AppLanguage.HINDI to "तेलंगाना नाटू कोडी पुलुसु"
            ),
            cuisine = "Telugu",
            region = "Telangana",
            isVeg = false,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Curries",
            prepTimeMins = 55,
            rating = 4.9,
            baseSpice = "Spicy",
            ingredients = listOf("Chicken", "Onion", "Tomato", "Ginger", "Garlic"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Sauté onions, curry leaves, ginger-garlic paste, and tomatoes in oil.",
                    "Add country chicken pieces, chilli powder, coriander powder, and salt; roast well.",
                    "Pour water, cover, and cook until country chicken is tender and gravy is rich."
                ),
                AppLanguage.TELUGU to listOf(
                    "నూనెలో ఉల్లిపాయలు, కరివేపాకు, అల్లం-వెల్లుల్లి పేస్ట్, టమాటాలు వేయించండి.",
                    "నాటు కోడి ముక్కలు, కారం, ధనియాల పొడి, ఉప్పు వేసి వేయించండి.",
                    "నీళ్లు పోసి మూత పెట్టి నాటు కోడి మెత్తగా ఉడికే వరకు ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "तेल में प्याज, करी पत्ता, अदरक-लहसुन पेस्ट और टमाटर भूनें।",
                    "देसी चिकन, मिर्च पाउडर, धनिया पाउडर और नमक डालकर भूनें।",
                    "पानी डालकर ढकें और चिकन नरम होने तक पकाएं।"
                )
            )
        ),
        Recipe(
            id = "206",
            title = mapOf(
                AppLanguage.ENGLISH to "Golichina Mamsam",
                AppLanguage.TELUGU to "గోలిచ్చిన మాంసం",
                AppLanguage.HINDI to "गोलिचिना मांसम"
            ),
            cuisine = "Telugu",
            region = "Telangana",
            isVeg = false,
            mealType = "Dinner",
            foodType = "Heavy Food",
            category = "Snacks",
            prepTimeMins = 50,
            rating = 4.9,
            baseSpice = "Spicy",
            ingredients = listOf("Onion", "Ginger", "Garlic", "Curry Leaves"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Marinate mutton with ginger-garlic paste, chilli powder, turmeric, and salt.",
                    "Heat oil, sauté sliced onions and curry leaves, then add marinated mutton.",
                    "Slow-cook with splashes of water until dark, roasted, and dry."
                ),
                AppLanguage.TELUGU to listOf(
                    "మటన్‌కు అల్లం-వెల్లుల్లి పేస్ట్, కారం, పసుపు, ఉప్పు కలిపి నానబెట్టండి.",
                    "నూనెలో ఉల్లిపాయలు, కరివేపాకు వేయించి మటన్ కలపండి.",
                    "కొద్దికొద్దిగా నీళ్లు వేస్తూ మటన్ రోస్ట్ అయ్యే వరకు వేయించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "मटन को अदरक-लहसुन पेस्ट, मिर्च पाउडर, हल्दी और नमक के साथ मैरीनेट करें।",
                    "तेल में कटे प्याज और करी पत्ता भूनकर मटन डालें।",
                    "थोड़ा-थोड़ा पानी डालते हुए मटन के भुनकर सूखा होने तक पकाएं।"
                )
            )
        ),
        Recipe(
            id = "207",
            title = mapOf(
                AppLanguage.ENGLISH to "Kudumulu (Telangana Steamed Dumplings)",
                AppLanguage.TELUGU to "కుడుములు",
                AppLanguage.HINDI to "कुडुमुलु"
            ),
            cuisine = "Telugu",
            region = "Telangana",
            isVeg = true,
            mealType = "Breakfast",
            foodType = "Light Food",
            category = "Tiffins",
            prepTimeMins = 25,
            rating = 4.7,
            baseSpice = "Less Spicy",
            ingredients = listOf("Rice", "Lentils"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Boil water with salt and a little chana dal, then stir in rice rava until thick.",
                    "Cool slightly and shape into small balls or cylinders.",
                    "Steam for 10–12 minutes and serve hot with chutney or pappu."
                ),
                AppLanguage.TELUGU to listOf(
                    "ఉప్పు, కొద్దిగా శనగపప్పు వేసి నీరు మరిగించి నూక వేసి ఉడికించండి.",
                    "కొద్దిగా చల్లారాక చిన్న ఉండలుగా చేయండి.",
                    "10–12 నిమిషాలు ఆవిరిపై ఉడికించి చట్నీ లేదా పప్పుతో వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "नमक और थोड़ी चना दाल डालकर पानी उबालें, फिर चावल की रवा डालकर गाढ़ा पकाएं।",
                    "हल्का ठंडा करके छोटे गोले बनाएं।",
                    "10–12 मिनट भाप में पकाएं और चटनी या दाल के साथ परोसें।"
                )
            )
        ),
        Recipe(
            id = "208",
            title = mapOf(
                AppLanguage.ENGLISH to "Telangana Bonalu Payasam",
                AppLanguage.TELUGU to "బోనాల పాయసం",
                AppLanguage.HINDI to "तेलंगाना बोनालू पायसम"
            ),
            cuisine = "Telugu",
            region = "Telangana",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Light Food",
            category = "Sweets",
            prepTimeMins = 30,
            rating = 4.8,
            baseSpice = "Less Spicy",
            ingredients = listOf("Rice", "Milk"),
            allergens = listOf("Milk", "Nuts"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Simmer rice with milk until soft and creamy.",
                    "Stir in melted jaggery or sugar and cook gently until combined.",
                    "Add cardamom powder and ghee-roasted cashews and raisins before serving."
                ),
                AppLanguage.TELUGU to listOf(
                    "పాలలో బియ్యం వేసి మెత్తగా ఉడికించండి.",
                    "కరిగించిన బెల్లం లేదా చక్కెర వేసి కలపండి.",
                    "యాలకుల పొడి, నెయ్యిలో వేయించిన జీడిపప్పు, కిస్మిస్ వేసి వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "दूध में चावल डालकर नरम और गाढ़ा होने तक पकाएं।",
                    "पिघला गुड़ या चीनी डालकर अच्छी तरह मिलाएं।",
                    "इलायची पाउडर और घी में भुने काजू-किशमिश डालकर परोसें।"
                )
            )
        ),
        Recipe(
            id = "209",
            title = mapOf(
                AppLanguage.ENGLISH to "Ankapur Chicken Curry",
                AppLanguage.TELUGU to "అంకాపూర్ కోడి కూర",
                AppLanguage.HINDI to "अंकापुर चिकन करी"
            ),
            cuisine = "Telugu",
            region = "Telangana",
            isVeg = false,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Curries",
            prepTimeMins = 50,
            rating = 4.9,
            baseSpice = "Spicy",
            ingredients = listOf("Chicken", "Onion", "Ginger", "Garlic"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Roast spices and coconut for masala; sauté onions, ginger-garlic paste, and curry leaves.",
                    "Add chicken pieces, salt, and roasted masala and stir well.",
                    "Add water, cover, and cook on medium-low heat until thick and spicy."
                ),
                AppLanguage.TELUGU to listOf(
                    "మసాలాలు వేయించి ఉల్లిపాయలు, అల్లం-వెల్లుల్లి పేస్ట్, కరివేపాకు వేయించండి.",
                    "చికెన్ ముక్కలు, ఉప్పు, మసాలా వేసి కలపండి.",
                    "నీళ్లు పోసి మూత పెట్టి చిక్కగా ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "मसाले भूनें और प्याज, अदरक-लहसुन पेस्ट व करी पत्ता भूनें।",
                    "चिकन, नमक और मसाला डालकर अच्छी तरह मिलाएं।",
                    "पानी डालकर ढकें और गाढ़ा होने तक पकाएं।"
                )
            )
        ),
        Recipe(
            id = "210",
            title = mapOf(
                AppLanguage.ENGLISH to "Telangana Palakura Pappu",
                AppLanguage.TELUGU to "పాలకూర పప్పు",
                AppLanguage.HINDI to "पालक पप्पू"
            ),
            cuisine = "Telugu",
            region = "Telangana",
            isVeg = true,
            mealType = "Lunch",
            foodType = "Light Food",
            category = "Curries",
            prepTimeMins = 30,
            rating = 4.7,
            baseSpice = "Medium",
            ingredients = listOf("Lentils", "Spinach", "Tomato", "Garlic"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Cook toor dal with chopped spinach, tomatoes, green chillies, and turmeric until soft.",
                    "Mash with salt and tamarind extract.",
                    "Temper mustard seeds, cumin, garlic, and dried red chillies in oil and pour over."
                ),
                AppLanguage.TELUGU to listOf(
                    "పప్పు, పాలకూర, టమాటాలు, పచ్చిమిర్చి, పసుపు వేసి ఉడికించండి.",
                    "ఉప్పు, చింతపండు రసం వేసి మెదపండి.",
                    "ఆవాలు, జీలకర్ర, వెల్లుల్లి, ఎండుమిర్చి పోపు కలిపి వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "दाल, कटी पालक, टमाटर, हरी मिर्च और हल्दी को नरम होने तक पकाएं।",
                    "नमक और इमली का रस डालकर मसल लें।",
                    "राई, जीरा, लहसुन और सूखी लाल मिर्च का तड़का लगाकर परोसें।"
                )
            )
        ),
        Recipe(
            id = "211",
            title = mapOf(
                AppLanguage.ENGLISH to "Jonna Rotte with Palli Chutney",
                AppLanguage.TELUGU to "జొన్న రొట్టె & పల్లి చట్నీ",
                AppLanguage.HINDI to "ज्वार रोटी और मूंगफली चटनी"
            ),
            cuisine = "Telugu",
            region = "Telangana",
            isVeg = true,
            mealType = "Dinner",
            foodType = "Light Food",
            category = "Tiffins",
            prepTimeMins = 25,
            rating = 4.8,
            baseSpice = "Less Spicy",
            ingredients = listOf("Peanuts", "Garlic", "Green Chillies"),
            allergens = listOf("Peanuts"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Knead sorghum (jonna) flour with hot water and pat into thin rotis.",
                    "Roast rotis on a hot tawa, dab with water on top, flip, and puff directly over flame.",
                    "Serve hot with freshly ground peanut, garlic, and green chilli chutney."
                ),
                AppLanguage.TELUGU to listOf(
                    "జొన్న పిండిని వేడి నీటితో కలిపి పలుచని రొట్టెలుగా తట్టండి.",
                    "వేడి పెనంపై వేసి పైన నీళ్లు రాసి తిప్పి కాల్చండి.",
                    "పల్లి-వెల్లుల్లి చట్నీతో వేడిగా వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "ज्वार के आटे को गरम पानी से गूंथकर पतली रोटी बनाएं।",
                    "गरम तवे पर सेकें, ऊपर पानी लगाकर पलटें और आंच पर फुलाएं।",
                    "मूंगफली, लहसुन और हरी मिर्च की चटनी के साथ गरमागरम परोसें।"
                )
            )
        ),
        Recipe(
            id = "212",
            title = mapOf(
                AppLanguage.ENGLISH to "Bagara Baingan",
                AppLanguage.TELUGU to "బగారా బైంగన్",
                AppLanguage.HINDI to "बघारा बैंगन"
            ),
            cuisine = "Telugu",
            region = "Telangana",
            isVeg = true,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Curries",
            prepTimeMins = 40,
            rating = 4.8,
            baseSpice = "Medium",
            ingredients = listOf("Peanuts", "Onion", "Garlic", "Ginger", "Tamarind"),
            allergens = listOf("Peanuts"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Grind roasted peanuts, sesame, dry coconut, spices, and ginger-garlic into a smooth paste.",
                    "Slit small brinjals and pan-fry lightly in oil.",
                    "Simmer the masala paste with tamarind juice and salt, add brinjals, and cook until oil separates."
                ),
                AppLanguage.TELUGU to listOf(
                    "వేయించిన పల్లీలు, నువ్వులు, కొబ్బరి, మసాలాలు, అల్లం-వెల్లుల్లి కలిపి పేస్ట్ చేయండి.",
                    "చిన్న వంకాయలకు గాట్లు పెట్టి నూనెలో కొద్దిగా వేయించండి.",
                    "మసాలా పేస్ట్, చింతపండు రసం, ఉప్పు వేసి వంకాయలను ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "भुनी मूंगफली, तिल, सूखा नारियल, मसाले और अदरक-लहसुन पीसकर पेस्ट बनाएं।",
                    "छोटे बैंगन में चीरा लगाकर तेल में हल्का भूनें।",
                    "मसाला पेस्ट, इमली का रस और नमक डालकर बैंगन को तेल छूटने तक पकाएं।"
                )
            )
        ),
        Recipe(
            id = "213",
            title = mapOf(
                AppLanguage.ENGLISH to "Telangana Malai Kaja",
                AppLanguage.TELUGU to "మలై కాజా",
                AppLanguage.HINDI to "तेलंगाना मलाई काजा"
            ),
            cuisine = "Telugu",
            region = "Telangana",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Light Food",
            category = "Sweets",
            prepTimeMins = 45,
            rating = 4.8,
            baseSpice = "Less Spicy",
            ingredients = listOf("Flour", "Milk", "Butter"),
            allergens = listOf("Gluten", "Milk"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Knead flour with ghee/butter and milk into a soft dough, roll, layer, and cut into pieces.",
                    "Fry on low-medium flame until light golden and crisp.",
                    "Dip warm kaja briefly in sugar syrup and drain before serving."
                ),
                AppLanguage.TELUGU to listOf(
                    "మైదాలో నెయ్యి/వెన్న, పాలు వేసి పిండి కలిపి పొరలుగా కట్ చేయండి.",
                    "తక్కువ మంటపై బంగారు రంగు వచ్చేవరకు వేయించండి.",
                    "పాకంలో కొద్దిసేపు ముంచి తీసి వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "मैदा में घी/मक्खन और दूध मिलाकर नरम आटा गूंथें और परतदार टुकड़े काटें।",
                    "धीमी-मध्यम आंच पर सुनहरा होने तक तलें।",
                    "हल्के गरम काजा को चाशनी में डुबोकर निकालें और परोसें।"
                )
            )
        ),

        // ================= 3. TELUGU CUISINE — GODAVARI (15 Dishes) =================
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
            id = "301",
            title = mapOf(
                AppLanguage.ENGLISH to "Godavari Royyala Iguru (Prawn Fry)",
                AppLanguage.TELUGU to "గోదావరి రొయ్యల ఇగురు",
                AppLanguage.HINDI to "गोदावरी रॉयला इगुरू (प्रॉन करी)"
            ),
            cuisine = "Telugu",
            region = "Godavari",
            isVeg = false,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Curries",
            prepTimeMins = 35,
            rating = 4.9,
            baseSpice = "Spicy",
            ingredients = listOf("Onion", "Tomato", "Ginger", "Garlic", "Curry Leaves"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Sauté finely chopped onions, green chillies, curry leaves, and ginger-garlic paste in oil.",
                    "Add tomatoes, turmeric, chilli powder, coriander powder, and salt.",
                    "Add cleaned prawns and cook on medium flame for 10–12 minutes until gravy thickens."
                ),
                AppLanguage.TELUGU to listOf(
                    "నూనెలో ఉల్లిపాయలు, పచ్చిమిర్చి, కరివేపాకు, అల్లం-వెల్లుల్లి పేస్ట్ వేయించండి.",
                    "టమాటాలు, పసుపు, కారం, ధనియాల పొడి, ఉప్పు వేసి వేయించండి.",
                    "శుభ్రం చేసిన రొయ్యలు వేసి 10–12 నిమిషాలు చిక్కగా ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "तेल में कटे प्याज, हरी मिर्च, करी पत्ता और अदरक-लहसुन पेस्ट भूनें।",
                    "टमाटर, हल्दी, मिर्च पाउडर, धनिया पाउडर और नमक डालें।",
                    "साफ किए हुए झींगे डालकर 10–12 मिनट गाढ़ा होने तक पकाएं।"
                )
            )
        ),
        Recipe(
            id = "302",
            title = mapOf(
                AppLanguage.ENGLISH to "Godavari Kodi Pulao",
                AppLanguage.TELUGU to "గోదావరి కోడి పులావ్",
                AppLanguage.HINDI to "गोदावरी कोडी पुलाव"
            ),
            cuisine = "Telugu",
            region = "Godavari",
            isVeg = false,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Rice",
            prepTimeMins = 50,
            rating = 4.9,
            baseSpice = "Spicy",
            ingredients = listOf("Rice", "Chicken", "Onion", "Ginger", "Garlic", "Tomato"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Sauté whole spices, onions, green chillies, ginger-garlic paste, and tomatoes in ghee and oil.",
                    "Add spiced chicken pieces and cook until tender.",
                    "Add soaked rice and hot water, cover, and cook until aromatic and fluffy."
                ),
                AppLanguage.TELUGU to listOf(
                    "నెయ్యి, నూనెలో మసాలాలు, ఉల్లిపాయలు, పచ్చిమిర్చి, అల్లం-వెల్లుల్లి పేస్ట్, టమాటాలు వేయించండి.",
                    "చికెన్ ముక్కలు వేసి మెత్తగా ఉడికించండి.",
                    "నానబెట్టిన బియ్యం, వేడి నీళ్లు పోసి మూత పెట్టి పులావ్ ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "घी और तेल में खड़े मसाले, प्याज, हरी मिर्च, अदरक-लहसुन पेस्ट और टमाटर भूनें।",
                    "मसालेदार चिकन डालकर नरम होने तक पकाएं।",
                    "भीगे चावल और गरम पानी डालकर ढककर पकाएं।"
                )
            )
        ),
        Recipe(
            id = "303",
            title = mapOf(
                AppLanguage.ENGLISH to "Pootharekulu (Godavari Paper Sweets)",
                AppLanguage.TELUGU to "ఆత్రేయపురం పూతరేకులు",
                AppLanguage.HINDI to "पूथारेकुलु (गोदावरी मिठाई)"
            ),
            cuisine = "Telugu",
            region = "Godavari",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Light Food",
            category = "Sweets",
            prepTimeMins = 30,
            rating = 4.9,
            baseSpice = "Less Spicy",
            ingredients = listOf("Rice", "Butter"),
            allergens = listOf("Milk", "Nuts"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Prepare thin rice starch sheets and brush with melted ghee.",
                    "Sprinkle powdered jaggery or sugar and chopped nuts evenly over the sheet.",
                    "Fold neatly into parcels and serve at room temperature."
                ),
                AppLanguage.TELUGU to listOf(
                    "పలుచని రేకులపై కరిగించిన నెయ్యి రాయండి.",
                    "బెల్లం పొడి లేదా చక్కెర, డ్రైఫ్రూట్స్ ముక్కలు వేయండి.",
                    "మడతలు పెట్టి వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "पतली शीट पर पिघला घी लगाएं।",
                    "गुड़ या चीनी का पाउडर और कटे मेवे समान रूप से फैलाएं।",
                    "अच्छी तरह मोड़कर परोसें।"
                )
            )
        ),
        Recipe(
            id = "304",
            title = mapOf(
                AppLanguage.ENGLISH to "Bobbatlu (Godavari Poornam Burelu)",
                AppLanguage.TELUGU to "బొబ్బట్లు / భక్షాలు",
                AppLanguage.HINDI to "बोब्बाटलू (पूरन पोली)"
            ),
            cuisine = "Telugu",
            region = "Godavari",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Heavy Food",
            category = "Sweets",
            prepTimeMins = 45,
            rating = 4.8,
            baseSpice = "Less Spicy",
            ingredients = listOf("Flour", "Lentils", "Butter"),
            allergens = listOf("Gluten", "Milk"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Cook chana dal until soft, mash with jaggery and cardamom, and shape into stuffing balls.",
                    "Roll soft dough, place a stuffing ball inside, seal, and flatten gently.",
                    "Roast on a tawa with ghee until golden spots appear on both sides."
                ),
                AppLanguage.TELUGU to listOf(
                    "శనగపప్పును ఉడికించి బెల్లం, యాలకుల పొడితో పూర్ణం ఉండలుగా చేయండి.",
                    "పిండిలో పూర్ణం పెట్టి మృదువుగా ఒత్తండి.",
                    "పెనంపై నెయ్యి వేసి రెండు వైపులా కాల్చండి."
                ),
                AppLanguage.HINDI to listOf(
                    "चना दाल उबालकर गुड़ और इलायची के साथ पीसें व पूरन के गोले बनाएं।",
                    "आटे में पूरन भरकर धीरे से बेलें।",
                    "तवे पर घी लगाकर दोनों तरफ सुनहरा होने तक सेकें।"
                )
            )
        ),
        Recipe(
            id = "305",
            title = mapOf(
                AppLanguage.ENGLISH to "Konaseema Fish Fry",
                AppLanguage.TELUGU to "కోనసీమ చేపల వేపుడు",
                AppLanguage.HINDI to "कोनसीमा फिश फ्राई"
            ),
            cuisine = "Telugu",
            region = "Godavari",
            isVeg = false,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Snacks",
            prepTimeMins = 30,
            rating = 4.8,
            baseSpice = "Spicy",
            ingredients = listOf("Ginger", "Garlic", "Curry Leaves"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Marinate fish fillets with ginger-garlic paste, turmeric, chilli powder, coriander powder, lemon, and salt.",
                    "Rest for 15 minutes so spices absorb evenly.",
                    "Shallow-fry in oil with curry leaves until crisp and golden on both sides."
                ),
                AppLanguage.TELUGU to listOf(
                    "చేప ముక్కలకు అల్లం-వెల్లుల్లి పేస్ట్, పసుపు, కారం, ధనియాల పొడి, ఉప్పు కలిపి నానబెట్టండి.",
                    "15 నిమిషాలు పక్కన పెట్టండి.",
                    "నూనెలో కరివేపాకు వేసి రెండు వైపులా క్రిస్పీగా వేయించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "मछली को अदरक-लहसुन पेस्ट, हल्दी, मिर्च पाउडर, धनिया पाउडर और नमक के साथ मैरीनेट करें।",
                    "15 मिनट के लिए रख दें।",
                    "तेल में करी पत्ते के साथ दोनों तरफ कुरकुरा होने तक तलें।"
                )
            )
        ),
        Recipe(
            id = "306",
            title = mapOf(
                AppLanguage.ENGLISH to "Godavari Gongura Pappu",
                AppLanguage.TELUGU to "గోంగూర పప్పు",
                AppLanguage.HINDI to "गोंगुरा पप्पू"
            ),
            cuisine = "Telugu",
            region = "Godavari",
            isVeg = true,
            mealType = "Lunch",
            foodType = "Light Food",
            category = "Curries",
            prepTimeMins = 30,
            rating = 4.8,
            baseSpice = "Medium",
            ingredients = listOf("Lentils", "Gongura", "Onion", "Garlic"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Pressure cook toor dal until soft.",
                    "Simmer dal with gongura leaves, chopped onions, green chillies, turmeric, and salt until tender.",
                    "Temper mustard seeds, cumin, garlic, and dried chillies in oil and pour over."
                ),
                AppLanguage.TELUGU to listOf(
                    "కందిపప్పును మెత్తగా ఉడికించండి.",
                    "పప్పులో గోంగూర ఆకులు, ఉల్లిపాయలు, పచ్చిమిర్చి, పసుపు, ఉప్పు వేసి ఉడికించండి.",
                    "ఆవాలు, జీలకర్ర, వెల్లుల్లి, ఎండుమిర్చి పోపు కలిపి వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "दाल को नरम होने तक उबालें।",
                    "दाल में गोंगुरा के पत्ते, प्याज, हरी मिर्च, हल्दी और नमक डालकर पकाएं।",
                    "राई, जीरा, लहसुन और सूखी मिर्च का तड़का लगाकर परोसें।"
                )
            )
        ),
        Recipe(
            id = "307",
            title = mapOf(
                AppLanguage.ENGLISH to "Kakinada Kaja",
                AppLanguage.TELUGU to "కాకినాడ కాజా",
                AppLanguage.HINDI to "काकीनाडा काजा"
            ),
            cuisine = "Telugu",
            region = "Godavari",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Light Food",
            category = "Sweets",
            prepTimeMins = 45,
            rating = 4.9,
            baseSpice = "Less Spicy",
            ingredients = listOf("Flour", "Butter"),
            allergens = listOf("Gluten", "Milk"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Knead refined flour with ghee and water into a firm dough, roll thin, and cut into strips.",
                    "Deep-fry on low flame until crisp and golden.",
                    "Soak in warm sugar syrup until syrupy inside and crisp outside."
                ),
                AppLanguage.TELUGU to listOf(
                    "మైదాలో నెయ్యి, నీళ్లు వేసి పిండి కలిపి పలుచగా ఒత్తి ముక్కలుగా కట్ చేయండి.",
                    "తక్కువ మంటపై క్రిస్పీగా వేయించండి.",
                    "వేడి చక్కెర పాకంలో ముంచి తీసి వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "मैदा में घी और पानी मिलाकर आटा गूंथें, बेलें और पट्टियों में काटें।",
                    "धीमी आंच पर कुरकुरा और सुनहरा होने तक तलें।",
                    "हल्की गरम चाशनी में डुबोकर निकालें और परोसें।"
                )
            )
        ),
        Recipe(
            id = "308",
            title = mapOf(
                AppLanguage.ENGLISH to "Godavari Bamboo Chicken",
                AppLanguage.TELUGU to "వెదురు చికెన్",
                AppLanguage.HINDI to "गोदावरी बांस चिकन"
            ),
            cuisine = "Telugu",
            region = "Godavari",
            isVeg = false,
            mealType = "Dinner",
            foodType = "Heavy Food",
            category = "Curries",
            prepTimeMins = 50,
            rating = 4.8,
            baseSpice = "Spicy",
            ingredients = listOf("Chicken", "Onion", "Tomato", "Ginger", "Garlic"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Marinate chicken with onions, tomatoes, ginger-garlic paste, green chillies, spices, and salt.",
                    "Pack into a seasoned hollow or heavy pan with aromatics.",
                    "Cook slowly over low heat until chicken is juicy, tender, and aromatic."
                ),
                AppLanguage.TELUGU to listOf(
                    "చికెన్‌కు ఉల్లిపాయలు, టమాటాలు, అల్లం-వెల్లుల్లి పేస్ట్, పచ్చిమిర్చి, మసాలాలు, ఉప్పు కలపండి.",
                    "పాన్‌లో లేదా వెదురు గొట్టంలో వేసి మూత పెట్టండి.",
                    "తక్కువ మంటపై చికెన్ మెత్తగా ఉడికే వరకు ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "चिकन को प्याज, टमाटर, अदरक-लहसुन पेस्ट, हरी मिर्च, मसाले और नमक के साथ मिलाएं।",
                    "बर्तन में डालकर ढकें।",
                    "धीमी आंच पर चिकन के नरम और रसदार होने तक पकाएं।"
                )
            )
        ),
        Recipe(
            id = "309",
            title = mapOf(
                AppLanguage.ENGLISH to "Rajahmundry Rose Milk",
                AppLanguage.TELUGU to "రాజమండ్రి రోజ్ మిల్క్",
                AppLanguage.HINDI to "राजामुंदरी रोज़ मिल्क"
            ),
            cuisine = "Telugu",
            region = "Godavari",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Light Food",
            category = "Snacks",
            prepTimeMins = 15,
            rating = 4.7,
            baseSpice = "Less Spicy",
            ingredients = listOf("Milk"),
            allergens = listOf("Milk"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Boil milk briefly and chill it thoroughly in the refrigerator.",
                    "Stir in rose syrup and sugar to taste until dissolved.",
                    "Serve chilled topped with soaked sabja seeds or chopped nuts if desired."
                ),
                AppLanguage.TELUGU to listOf(
                    "పాలను మరిగించి పూర్తిగా చల్లార్చండి.",
                    "రోజ్ సిరప్, చక్కెర కలిపి బాగా కలపండి.",
                    "చల్లగా వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "दूध को उबालकर पूरी तरह ठंडा करें।",
                    "रोज़ सिरप और स्वादानुसार चीनी मिलाकर घोल लें।",
                    "ठंडा करके परोसें।"
                )
            )
        ),
        Recipe(
            id = "310",
            title = mapOf(
                AppLanguage.ENGLISH to "Godavari Crab Masala",
                AppLanguage.TELUGU to "పీతల మసాలా కూర",
                AppLanguage.HINDI to "गोदावरी क्रैब मसाला"
            ),
            cuisine = "Telugu",
            region = "Godavari",
            isVeg = false,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Curries",
            prepTimeMins = 45,
            rating = 4.8,
            baseSpice = "Spicy",
            ingredients = listOf("Onion", "Tomato", "Ginger", "Garlic"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Sauté onions, green chillies, ginger-garlic paste, and tomatoes in oil.",
                    "Add turmeric, chilli powder, coriander powder, and salt.",
                    "Add cleaned crab pieces and simmer covered until cooked through and flavorful."
                ),
                AppLanguage.TELUGU to listOf(
                    "నూనెలో ఉల్లిపాయలు, పచ్చిమిర్చి, అల్లం-వెల్లుల్లి పేస్ట్, టమాటాలు వేయించండి.",
                    "పసుపు, కారం, ధనియాల పొడి, ఉప్పు వేయండి.",
                    "శుభ్రం చేసిన పీత ముక్కలు వేసి మూత పెట్టి ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "तेल में प्याज, हरी मिर्च, अदरक-लहसुन पेस्ट और टमाटर भूनें।",
                    "हल्दी, मिर्च पाउडर, धनिया पाउडर और नमक डालें।",
                    "साफ किए हुए केकड़े डालकर ढककर पकाएं।"
                )
            )
        ),
        Recipe(
            id = "311",
            title = mapOf(
                AppLanguage.ENGLISH to "Ariselu (Godavari Sweet)",
                AppLanguage.TELUGU to "అరిసెలు",
                AppLanguage.HINDI to "अरिसलू (गुड़ की मिठाई)"
            ),
            cuisine = "Telugu",
            region = "Godavari",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Heavy Food",
            category = "Sweets",
            prepTimeMins = 40,
            rating = 4.8,
            baseSpice = "Less Spicy",
            ingredients = listOf("Rice", "Butter"),
            allergens = listOf("Milk"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Prepare jaggery syrup to soft-ball consistency and stir in rice flour and cardamom.",
                    "Rest the dough briefly, then pat into small discs coated with sesame seeds.",
                    "Deep-fry in hot oil/ghee until golden and press gently to drain excess oil."
                ),
                AppLanguage.TELUGU to listOf(
                    "బెల్లం పాకంలో బియ్యప్పిండి, యాలకుల పొడి వేసి కలపండి.",
                    "పిండిని చిన్న అరిసెలుగా ఒత్తి నువ్వులు అద్దండి.",
                    "నూనె/నెయ్యిలో వేయించి నూనె ఒత్తి తీయండి."
                ),
                AppLanguage.HINDI to listOf(
                    "गुड़ की चाशनी में चावल का आटा और इलायची मिलाकर आटा तैयार करें।",
                    "छोटी टिक्की बनाकर तिल लगाएं।",
                    "तेल या घी में सुनहरा तलें और अतिरिक्त तेल निकालें।"
                )
            )
        ),
        Recipe(
            id = "312",
            title = mapOf(
                AppLanguage.ENGLISH to "Godavari Bamboo Biryani",
                AppLanguage.TELUGU to "వెదురు బిర్యానీ",
                AppLanguage.HINDI to "गोदावरी बांस बिरयानी"
            ),
            cuisine = "Telugu",
            region = "Godavari",
            isVeg = false,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Rice",
            prepTimeMins = 55,
            rating = 4.9,
            baseSpice = "Spicy",
            ingredients = listOf("Rice", "Chicken", "Onion", "Ginger", "Garlic"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Sauté onions, spices, ginger-garlic paste, and chicken with salt.",
                    "Add soaked rice and water, stir gently, and cover.",
                    "Cook over low heat until rice is fluffy and chicken is tender."
                ),
                AppLanguage.TELUGU to listOf(
                    "ఉల్లిపాయలు, మసాలాలు, అల్లం-వెల్లుల్లి పేస్ట్, చికెన్, ఉప్పు వేయించండి.",
                    "నానబెట్టిన బియ్యం, నీళ్లు పోసి మూత పెట్టండి.",
                    "తక్కువ మంటపై బిర్యానీ ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "प्याज, मसाले, अदरक-लहसुन पेस्ट, चिकन और नमक भूनें।",
                    "भीगे चावल और पानी डालकर ढकें।",
                    "धीमी आंच पर चावल और चिकन पकने तक पकाएं।"
                )
            )
        ),
        Recipe(
            id = "313",
            title = mapOf(
                AppLanguage.ENGLISH to "Godavari Ullavacharu",
                AppLanguage.TELUGU to "ఉలవచారు",
                AppLanguage.HINDI to "गोदावरी उलावचारु"
            ),
            cuisine = "Telugu",
            region = "Godavari",
            isVeg = true,
            mealType = "Lunch",
            foodType = "Light Food",
            category = "Curries",
            prepTimeMins = 45,
            rating = 4.7,
            baseSpice = "Medium",
            ingredients = listOf("Onion", "Garlic", "Tamarind"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Boil horse gram (ulavalu) in water until concentrated and strain the dark extract.",
                    "Simmer the extract with tamarind juice, chopped onions, garlic, chilli powder, and salt.",
                    "Temper mustard seeds, cumin, and curry leaves in oil and serve with rice."
                ),
                AppLanguage.TELUGU to listOf(
                    "ఉలవలను నీటిలో ఉడికించి కషాయం వడకట్టండి.",
                    "కషాయంలో చింతపండు రసం, ఉల్లిపాయలు, వెల్లుల్లి, కారం, ఉప్పు వేసి మరిగించండి.",
                    "ఆవాలు, జీలకర్ర, కరివేపాకు పోపు కలిపి అన్నంతో వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "कुलथी (उलवा) को पानी में उबालकर गाढ़ा रस छान लें।",
                    "इस रस में इमली का पानी, प्याज, लहसुन, मिर्च पाउडर और नमक डालकर उबालें।",
                    "राई, जीरा और करी पत्ते का तड़का लगाकर चावल के साथ परोसें।"
                )
            )
        ),

        // ================= 4. TELUGU CUISINE — RAYALASEEMA (15 Dishes) =================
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
            id = "401",
            title = mapOf(
                AppLanguage.ENGLISH to "Rayalaseema Ragi Sangati",
                AppLanguage.TELUGU to "రాగి సంగటి",
                AppLanguage.HINDI to "रायलसीमा रागी संगटी"
            ),
            cuisine = "Telugu",
            region = "Rayalaseema",
            isVeg = true,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Rice",
            prepTimeMins = 30,
            rating = 4.9,
            baseSpice = "Less Spicy",
            ingredients = listOf("Rice"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Boil rice with water and salt until soft and mushy.",
                    "Stir in ragi flour on low flame while mixing continuously until smooth and glossy.",
                    "Shape into balls with a little ghee and serve hot with spicy curry or pulusu."
                ),
                AppLanguage.TELUGU to listOf(
                    "బియ్యం, నీళ్లు, ఉప్పు వేసి మెత్తగా ఉడికించండి.",
                    "తక్కువ మంటపై రాగి పిండి వేసి గరిటెతో కలుపుతూ మెత్తగా చేయండి.",
                    "నెయ్యి రాసి ముద్దలుగా చేసి పులుసు లేదా కూరతో వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "चावल, पानी और नमक को नरम होने तक उबालें।",
                    "धीमी आंच पर रागी का आटा डालकर लगातार चलाते हुए चिकना पकाएं।",
                    "थोड़ा घी लगाकर गोले बनाएं और मसालेदार करी के साथ परोसें।"
                )
            )
        ),
        Recipe(
            id = "402",
            title = mapOf(
                AppLanguage.ENGLISH to "Mirchi Bajji with Uggani",
                AppLanguage.TELUGU to "ఉగ్గాని & మిర్చి బజ్జీ",
                AppLanguage.HINDI to "उग्गानी और मिर्ची बज्जी"
            ),
            cuisine = "Telugu",
            region = "Rayalaseema",
            isVeg = true,
            mealType = "Breakfast",
            foodType = "Heavy Food",
            category = "Tiffins",
            prepTimeMins = 30,
            rating = 4.9,
            baseSpice = "Spicy",
            ingredients = listOf("Rice", "Onion", "Tomato", "Gram Flour", "Green Chillies"),
            allergens = listOf("Gluten"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Prepare uggani with soaked puffed rice, onions, tomatoes, green chillies, and salt.",
                    "Dip slit bajji chillies in spiced gram flour batter and deep-fry until golden.",
                    "Serve hot uggani topped with crispy mirchi bajji."
                ),
                AppLanguage.TELUGU to listOf(
                    "బొరుగులు, ఉల్లిపాయలు, టమాటాలు, పచ్చిమిర్చి, ఉప్పుతో ఉగ్గాని చేయండి.",
                    "బజ్జీ మిరపకాయలను శనగపిండి మిశ్రమంలో ముంచి వేయించండి.",
                    "ఉగ్గానిపై మిర్చి బజ్జీ వేసి వేడిగా వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "मुरमुरे, प्याज, टमाटर, हरी मिर्च और नमक से उग्गानी बनाएं।",
                    "बेसन के घोल में हरी मिर्च डुबोकर सुनहरा तलें।",
                    "गरमागरम उग्गानी के साथ मिर्ची बज्जी परोसें।"
                )
            )
        ),
        Recipe(
            id = "403",
            title = mapOf(
                AppLanguage.ENGLISH to "Rayalaseema Nati Kodi Kura",
                AppLanguage.TELUGU to "రాయలసీమ నాటు కోడి కూర",
                AppLanguage.HINDI to "रायलसीमा नाटू कोडी करी"
            ),
            cuisine = "Telugu",
            region = "Rayalaseema",
            isVeg = false,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Curries",
            prepTimeMins = 55,
            rating = 4.9,
            baseSpice = "Spicy",
            ingredients = listOf("Chicken", "Onion", "Tomato", "Ginger", "Garlic"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Sauté onions, curry leaves, ginger-garlic paste, and tomatoes in oil.",
                    "Add country chicken, red chilli powder, coriander powder, and salt; sear well.",
                    "Add water, cover, and cook until country chicken is tender and spicy."
                ),
                AppLanguage.TELUGU to listOf(
                    "నూనెలో ఉల్లిపాయలు, కరివేపాకు, అల్లం-వెల్లుల్లి పేస్ట్, టమాటాలు వేయించండి.",
                    "నాటు కోడి, కారం, ధనియాల పొడి, ఉప్పు వేసి వేయించండి.",
                    "నీళ్లు పోసి మూత పెట్టి మెత్తగా ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "तेल में प्याज, करी पत्ता, अदरक-लहसुन पेस्ट और टमाटर भूनें।",
                    "देसी चिकन, मिर्च पाउडर, धनिया पाउडर और नमक डालकर भूनें।",
                    "पानी डालकर ढकें और नरम होने तक पकाएं।"
                )
            )
        ),
        Recipe(
            id = "404",
            title = mapOf(
                AppLanguage.ENGLISH to "Rayalaseema Mutton Fry",
                AppLanguage.TELUGU to "రాయలసీమ మటన్ ఫ్రై",
                AppLanguage.HINDI to "रायलसीमा मटन फ्राई"
            ),
            cuisine = "Telugu",
            region = "Rayalaseema",
            isVeg = false,
            mealType = "Dinner",
            foodType = "Heavy Food",
            category = "Snacks",
            prepTimeMins = 50,
            rating = 4.8,
            baseSpice = "Spicy",
            ingredients = listOf("Onion", "Ginger", "Garlic", "Curry Leaves"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Cook mutton pieces with ginger-garlic paste, turmeric, salt, and water until tender.",
                    "Heat oil, fry sliced onions, curry leaves, and green chillies.",
                    "Add cooked mutton, chilli powder, and garam masala; roast until dry and crisp."
                ),
                AppLanguage.TELUGU to listOf(
                    "మటన్‌ను అల్లం-వెల్లుల్లి పేస్ట్, పసుపు, ఉప్పు, నీళ్లతో మెత్తగా ఉడికించండి.",
                    "నూనెలో ఉల్లిపాయలు, కరివేపాకు, పచ్చిమిర్చి వేయించండి.",
                    "మటన్, కారం, మసాలా వేసి పొడిగా వేయించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "मटन को अदरक-लहसुन पेस्ट, हल्दी, नमक और पानी के साथ नरम होने तक पकाएं।",
                    "तेल में कटे प्याज, करी पत्ता और हरी मिर्च भूनें।",
                    "मटन, मिर्च पाउडर और गरम मसाला डालकर सूखा भूनें।"
                )
            )
        ),
        Recipe(
            id = "405",
            title = mapOf(
                AppLanguage.ENGLISH to "Palli Karam Dosa",
                AppLanguage.TELUGU to "పల్లి కారం దోస",
                AppLanguage.HINDI to "पल्ली कारम डोसा"
            ),
            cuisine = "Telugu",
            region = "Rayalaseema",
            isVeg = true,
            mealType = "Breakfast",
            foodType = "Light Food",
            category = "Tiffins",
            prepTimeMins = 20,
            rating = 4.8,
            baseSpice = "Spicy",
            ingredients = listOf("Rice", "Peanuts", "Garlic"),
            allergens = listOf("Peanuts"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Grind roasted peanuts, garlic, dried chillies, and salt into a coarse spicy powder.",
                    "Spread dosa batter thin on a hot tawa and drizzle oil or ghee.",
                    "Sprinkle palli karam evenly over the dosa, roast until crisp, and fold."
                ),
                AppLanguage.TELUGU to listOf(
                    "వేయించిన పల్లీలు, వెల్లుల్లి, ఎండుమిర్చి, ఉప్పు కలిపి కారం పొడి చేయండి.",
                    "వేడి పెనంపై దోస పోసి నూనె లేదా నెయ్యి వేయండి.",
                    "పైన పల్లి కారం చల్లి క్రిస్పీగా కాల్చి మడవండి."
                ),
                AppLanguage.HINDI to listOf(
                    "भुनी मूंगफली, लहसुन, सूखी मिर्च और नमक पीसकर तीखा मसाला बनाएं।",
                    "गरम तवे पर डोसा फैलाएं और तेल या घी डालें।",
                    "ऊपर से पल्ली कारम छिड़ककर कुरकुरा होने तक सेकें।"
                )
            )
        ),
        Recipe(
            id = "406",
            title = mapOf(
                AppLanguage.ENGLISH to "Rayalaseema Ragi Mudda with Natu Kodi",
                AppLanguage.TELUGU to "రాగి ముద్ద & నాటు కోడి",
                AppLanguage.HINDI to "रागी मुड्डा और नाटू कोडी"
            ),
            cuisine = "Telugu",
            region = "Rayalaseema",
            isVeg = false,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Rice",
            prepTimeMins = 55,
            rating = 4.9,
            baseSpice = "Spicy",
            ingredients = listOf("Rice", "Chicken", "Onion", "Ginger", "Garlic"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Prepare soft ragi mudda with cooked rice, ragi flour, water, and salt.",
                    "Simmer country chicken with onions, ginger-garlic paste, chilli powder, and spices until tender.",
                    "Serve ragi mudda alongside hot spicy chicken curry."
                ),
                AppLanguage.TELUGU to listOf(
                    "బియ్యం, రాగి పిండి, నీళ్లు, ఉప్పుతో మెత్తని రాగి ముద్ద చేయండి.",
                    "ఉల్లిపాయలు, అల్లం-వెల్లుల్లి పేస్ట్, కారం, మసాలాలతో నాటు కోడి ఉడికించండి.",
                    "రాగి ముద్దను నాటు కోడి కూరతో వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "चावल, रागी का आटा, पानी और नमक से नरम रागी मुड्डा तैयार करें।",
                    "प्याज, अदरक-लहसुन पेस्ट, मिर्च पाउडर और मसालों के साथ देसी चिकन पकाएं।",
                    "रागी मुड्डा को तीखी चिकन करी के साथ परोसें।"
                )
            )
        ),
        Recipe(
            id = "407",
            title = mapOf(
                AppLanguage.ENGLISH to "Kurnool Egg Masala",
                AppLanguage.TELUGU to "కర్నూలు ఎగ్ మసాలా",
                AppLanguage.HINDI to "कुरनूल एग मसाला"
            ),
            cuisine = "Telugu",
            region = "Rayalaseema",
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
                    "Boil eggs, peel, and lightly pan-fry with turmeric and salt.",
                    "Sauté onions, green chillies, ginger-garlic paste, and tomatoes in oil.",
                    "Add chilli powder, coriander powder, garam masala, and eggs; simmer until thick."
                ),
                AppLanguage.TELUGU to listOf(
                    "కోడిగుడ్లు ఉడికించి పసుపు, ఉప్పుతో వేయించండి.",
                    "నూనెలో ఉల్లిపాయలు, పచ్చిమిర్చి, అల్లం-వెల్లుల్లి పేస్ట్, టమాటాలు వేయించండి.",
                    "కారం, ధనియాల పొడి, మసాలా, గుడ్లు వేసి చిక్కగా ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "उबले अंडों को छीलकर हल्दी और नमक के साथ भूनें।",
                    "तेल में प्याज, हरी मिर्च, अदरक-लहसुन पेस्ट और टमाटर भूनें।",
                    "मिर्च पाउडर, धनिया पाउडर, गरम मसाला और अंडे डालकर गाढ़ा पकाएं।"
                )
            )
        ),
        Recipe(
            id = "408",
            title = mapOf(
                AppLanguage.ENGLISH to "Rayalaseema Brinjal Curry",
                AppLanguage.TELUGU to "రాయలసీమ వంకాయ కూర",
                AppLanguage.HINDI to "रायलसीमा बैंगन करी"
            ),
            cuisine = "Telugu",
            region = "Rayalaseema",
            isVeg = true,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Curries",
            prepTimeMins = 35,
            rating = 4.7,
            baseSpice = "Spicy",
            ingredients = listOf("Peanuts", "Onion", "Tomato", "Garlic"),
            allergens = listOf("Peanuts"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Roast peanuts and spices, then grind with onions, garlic, and salt.",
                    "Sauté brinjal pieces in oil until softened.",
                    "Add ground masala, tomatoes, and tamarind juice; simmer until cooked through."
                ),
                AppLanguage.TELUGU to listOf(
                    "పల్లీలు, మసాలాలు వేయించి ఉల్లిపాయలు, వెల్లుల్లి, ఉప్పుతో రుబ్బండి.",
                    "నూనెలో వంకాయ ముక్కలు వేయించండి.",
                    "మసాలా పేస్ట్, టమాటాలు, చింతపండు రసం వేసి ఉడికించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "मूंगफली और मसाले भूनकर प्याज, लहसुन और नमक के साथ पीसें।",
                    "तेल में बैंगन के टुकड़े भूनें।",
                    "मसाला पेस्ट, टमाटर और इमली का रस डालकर पकाएं।"
                )
            )
        ),
        Recipe(
            id = "409",
            title = mapOf(
                AppLanguage.ENGLISH to "Karam Dosa",
                AppLanguage.TELUGU to "కారం దోస",
                AppLanguage.HINDI to "कारम डोसा"
            ),
            cuisine = "Telugu",
            region = "Rayalaseema",
            isVeg = true,
            mealType = "Breakfast",
            foodType = "Light Food",
            category = "Tiffins",
            prepTimeMins = 20,
            rating = 4.8,
            baseSpice = "Spicy",
            ingredients = listOf("Rice", "Onion", "Garlic"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Blend onions, garlic, dried red chillies, and salt into a spicy karam paste.",
                    "Spread dosa batter thin on a hot tawa and drizzle oil.",
                    "Spread karam paste over the dosa, roast until crisp, and serve hot."
                ),
                AppLanguage.TELUGU to listOf(
                    "ఉల్లిపాయలు, వెల్లుల్లి, ఎండుమిర్చి, ఉప్పు కలిపి కారం పేస్ట్ చేయండి.",
                    "వేడి పెనంపై దోస పోసి నూనె వేయండి.",
                    "కారం పేస్ట్ రాసి క్రిస్పీగా కాల్చి వేడిగా వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "प्याज, लहसुन, सूखी लाल मिर्च और नमक पीसकर तीखा पेस्ट बनाएं।",
                    "गरम तवे पर डोसा फैलाकर तेल डालें।",
                    "डोसे पर पेस्ट लगाकर कुरकुरा होने तक सेकें।"
                )
            )
        ),
        Recipe(
            id = "410",
            title = mapOf(
                AppLanguage.ENGLISH to "Rayalaseema Chekkalu",
                AppLanguage.TELUGU to "చెక్కలు",
                AppLanguage.HINDI to "रायलसीमा चेक्कालु"
            ),
            cuisine = "Telugu",
            region = "Rayalaseema",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Light Food",
            category = "Snacks",
            prepTimeMins = 30,
            rating = 4.7,
            baseSpice = "Medium",
            ingredients = listOf("Rice", "Peanuts"),
            allergens = listOf("Peanuts"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Mix rice flour, chana dal, roasted peanuts, curry leaves, green chillies, and salt.",
                    "Knead with warm water into a dough and flatten into small discs.",
                    "Deep-fry in hot oil until crisp and golden."
                ),
                AppLanguage.TELUGU to listOf(
                    "బియ్యప్పిండి, శనగపప్పు, పల్లీలు, కరివేపాకు, పచ్చిమిర్చి, ఉప్పు కలపండి.",
                    "గోరువెచ్చని నీటితో పిండి కలిపి చిన్న చెక్కలుగా ఒత్తండి.",
                    "వేడి నూనెలో క్రిస్పీగా వేయించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "चावल का आटा, चना दाल, मूंगफली, करी पत्ता, हरी मिर्च और नमक मिलाएं।",
                    "गुनगुने पानी से आटा गूंथकर छोटी टिक्की बनाएं।",
                    "गरम तेल में कुरकुरा होने तक तलें।"
                )
            )
        ),
        Recipe(
            id = "411",
            title = mapOf(
                AppLanguage.ENGLISH to "Rayalaseema Pulihora",
                AppLanguage.TELUGU to "రాయలసీమ పులిహోర",
                AppLanguage.HINDI to "रायलसीमा पुलिहोरा"
            ),
            cuisine = "Telugu",
            region = "Rayalaseema",
            isVeg = true,
            mealType = "Lunch",
            foodType = "Light Food",
            category = "Rice",
            prepTimeMins = 25,
            rating = 4.7,
            baseSpice = "Medium",
            ingredients = listOf("Rice", "Peanuts", "Tamarind"),
            allergens = listOf("Peanuts"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Cool cooked rice with a little oil and salt.",
                    "Simmer tamarind extract with turmeric, green chillies, and salt until thick.",
                    "Mix tempering of mustard seeds, peanuts, and curry leaves with rice and tamarind paste."
                ),
                AppLanguage.TELUGU to listOf(
                    "వండిన అన్నాన్ని నూనె, ఉప్పు కలిపి చల్లారనివ్వండి.",
                    "చింతపండు రసంలో పసుపు, పచ్చిమిర్చి, ఉప్పు వేసి చిక్కగా ఉడికించండి.",
                    "ఆవాలు, పల్లీలు, కరివేపాకు పోపు కలిపి అన్నంలో కలపండి."
                ),
                AppLanguage.HINDI to listOf(
                    "पके चावल में थोड़ा तेल और नमक मिलाकर ठंडा करें।",
                    "इमली के रस में हल्दी, हरी मिर्च और नमक डालकर गाढ़ा पकाएं।",
                    "राई, मूंगफली और करी पत्ते का तड़का लगाकर चावल में मिलाएं।"
                )
            )
        ),
        Recipe(
            id = "412",
            title = mapOf(
                AppLanguage.ENGLISH to "Rayalaseema Jonna Sangati",
                AppLanguage.TELUGU to "జొన్న సంగటి",
                AppLanguage.HINDI to "रायलसीमा ज्वार संगटी"
            ),
            cuisine = "Telugu",
            region = "Rayalaseema",
            isVeg = true,
            mealType = "Lunch",
            foodType = "Heavy Food",
            category = "Rice",
            prepTimeMins = 30,
            rating = 4.7,
            baseSpice = "Less Spicy",
            ingredients = listOf("Rice"),
            allergens = emptyList(),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Cook rice and water with salt until soft.",
                    "Stir in sorghum (jonna) flour on low flame until smooth and firm.",
                    "Shape into balls and serve with spicy curry or pulusu."
                ),
                AppLanguage.TELUGU to listOf(
                    "బియ్యం, నీళ్లు, ఉప్పు వేసి మెత్తగా ఉడికించండి.",
                    "తక్కువ మంటపై జొన్న పిండి వేసి కలుపుతూ ఉడికించండి.",
                    "ముద్దలుగా చేసి కూర లేదా పులుసుతో వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "चावल, पानी और नमक को नरम होने तक उबालें।",
                    "धीमी आंच पर ज्वार का आटा डालकर चलाते हुए पकाएं।",
                    "गोले बनाकर करी या पुलुसु के साथ परोसें।"
                )
            )
        ),
        Recipe(
            id = "413",
            title = mapOf(
                AppLanguage.ENGLISH to "Rayalaseema Mirapakaya Bajji",
                AppLanguage.TELUGU to "రాయలసీమ మిరపకాయ బజ్జీ",
                AppLanguage.HINDI to "रायलसीमा मिर्ची बज्जी"
            ),
            cuisine = "Telugu",
            region = "Rayalaseema",
            isVeg = true,
            mealType = "Snacks",
            foodType = "Heavy Food",
            category = "Snacks",
            prepTimeMins = 20,
            rating = 4.8,
            baseSpice = "Spicy",
            ingredients = listOf("Green Chillies", "Gram Flour", "Onion"),
            allergens = listOf("Gluten"),
            baseSteps = mapOf(
                AppLanguage.ENGLISH to listOf(
                    "Whisk gram flour, carom seeds, turmeric, and salt with water into a smooth batter.",
                    "Dip slit bajji chillies in the batter and deep-fry until crisp and golden.",
                    "Slit open and stuff with chopped onions and lemon juice before serving."
                ),
                AppLanguage.TELUGU to listOf(
                    "శనగపిండి, వాము, పసుపు, ఉప్పు, నీళ్లతో పిండి కలపండి.",
                    "మిరపకాయలను పిండిలో ముంచి క్రిస్పీగా వేయించండి.",
                    "మధ్యలో చీల్చి ఉల్లిపాయలు, నిమ్మరసం పెట్టి వడ్డించండి."
                ),
                AppLanguage.HINDI to listOf(
                    "बेसन, अजवाइन, हल्दी, नमक और पानी मिलाकर घोल बनाएं।",
                    "हरी मिर्च को घोल में डुबोकर कुरकुरा और सुनहरा तलें।",
                    "बीच से काटकर कटा प्याज व नींबू रस भरकर परोसें।"
                )
            )
        ),

        // ================= 5. TAMIL NADU CUISINE =================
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

        // ================= 6. MAHARASHTRA CUISINE =================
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

        // ================= 7. NORTH INDIAN CUISINE =================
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

        // ================= 8. CHINESE CUISINE =================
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

        // ================= 9. CONTINENTAL CUISINE =================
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

        // ================= 10. ADDITIONAL CHINESE CUISINE =================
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

        // ================= 11. ADDITIONAL CONTINENTAL CUISINE =================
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

        // ================= 12. INTERNATIONAL CUISINE =================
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

        // ================= 13. FAMOUS INDIAN STREET FOODS =================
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

        // ================= 14. FAMOUS WORLD STREET FOODS =================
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