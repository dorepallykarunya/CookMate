package com.cookmate.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cookmate.model.AppLanguage
import com.cookmate.ui.theme.*

private data class CuisineCardItem(
    val emoji: String,
    val cuisineKey: String,
    val regionKey: String,
    val title: String,
    val subtitle: String
)

@Composable
fun CuisineHubScreen(
    language: AppLanguage,
    onSelectCuisineAndRegion: (cuisine: String, region: String) -> Unit,
    onBack: () -> Unit
) {
    val items = when (language) {
        AppLanguage.TELUGU -> listOf(
            CuisineCardItem("🌶️", "Telugu", "Telangana", "తెలంగాణ ప్రత్యేకతలు", "సర్వపిండి, హైదరాబాదీ బిర్యానీ"),
            CuisineCardItem("🍛", "Telugu", "Andhra", "ఆంధ్ర వంటకాలు", "ఆంధ్ర చికెన్, పెసరట్టు, బజ్జీ"),
            CuisineCardItem("🌿", "Telugu", "Godavari", "గోదావరి రుచులు", "గోంగూర చికెన్ & తీరప్రాంత కూరలు"),
            CuisineCardItem("🍚", "Telugu", "Rayalaseema", "రాయలసీమ రుచులు", "ఉగ్గాని, రాగి సంగటి & కారపు వంటకాలు"),
            CuisineCardItem("🥥", "Tamil Nadu", "All", "తమిళనాడు", "చెట్టినాడ్ మసాలా, వెన్ పొంగల్"),
            CuisineCardItem("🥘", "Maharashtra", "All", "మహారాష్ట్ర", "కాందా పోహా, కొల్హాపురి, మసాలా భాత్"),
            CuisineCardItem("🧈", "North Indian", "All", "ఉత్తర భారత వంటకాలు", "బటర్ చికెన్, పాలక్ పనీర్, జీరా రైస్"),
            CuisineCardItem("🍜", "Chinese", "All", "ఇండో-చైనీస్", "హక్కా నూడుల్స్, ఫ్రైడ్ రైస్, చిల్లీ చికెన్"),
            CuisineCardItem("🍝", "Continental", "All", "కాంటినెంటల్", "పాస్తా, గార్లిక్ ఆమ్లెట్, గ్రిల్డ్ చికెన్")
        )
        AppLanguage.HINDI -> listOf(
            CuisineCardItem("🌶️", "Telugu", "Telangana", "तेलंगाना स्पेशल", "सर्वपिंडी, हैदराबादी बिरयानी"),
            CuisineCardItem("🍛", "Telugu", "Andhra", "आंध्र क्लासिक्स", "आंध्र चिकन, पेसरट्टू, बज्जी"),
            CuisineCardItem("🌿", "Telugu", "Godavari", "गोदावरी स्वाद", "गोंगुरा चिकन और तटीय करी"),
            CuisineCardItem("🍚", "Telugu", "Rayalaseema", "रायलसीमा व्यंजन", "उग्गानी, मसालेदार रागी और चावल"),
            CuisineCardItem("🥥", "Tamil Nadu", "All", "तमिलनाडु", "चेट्टीनाड मसाला, वेन पोंगल"),
            CuisineCardItem("🥘", "Maharashtra", "All", "महाराष्ट्र", "कांदा पोहा, कोल्हापुरी, मसाला भात"),
            CuisineCardItem("🧈", "North Indian", "All", "उत्तर भारतीय", "बटर चिकन, पालक पनीर, जीरा राइस"),
            CuisineCardItem("🍜", "Chinese", "All", "इंडो-चाइनीज", "हक्का नूडल्स, फ्राइड राइस, चिली चिकन"),
            CuisineCardItem("🍝", "Continental", "All", "कॉन्टिनेंटल", "पास्ता, गार्लिक ऑमलेट, ग्रिल्ड चिकन")
        )
        else -> listOf(
            CuisineCardItem("🌶️", "Telugu", "Telangana", "Telangana Specials", "Sarvapindi, Hyderabadi Biryani"),
            CuisineCardItem("🍛", "Telugu", "Andhra", "Andhra Classics", "Andhra Chicken, Pesarattu, Bajji"),
            CuisineCardItem("🌿", "Telugu", "Godavari", "Godavari Ruchulu", "Gongura Chicken & Coastal Curries"),
            CuisineCardItem("🍚", "Telugu", "Rayalaseema", "Rayalaseema Flavors", "Uggani, Spicy Ragi & Rice Dishes"),
            CuisineCardItem("🥥", "Tamil Nadu", "All", "Tamil Nadu", "Chettinad Masala, Ven Pongal"),
            CuisineCardItem("🥘", "Maharashtra", "All", "Maharashtra", "Kanda Poha, Kolhapuri, Masala Bhaat"),
            CuisineCardItem("🧈", "North Indian", "All", "North Indian", "Butter Chicken, Palak Paneer, Jeera Rice"),
            CuisineCardItem("🍜", "Chinese", "All", "Indo-Chinese", "Hakka Noodles, Fried Rice, Chilli Chicken"),
            CuisineCardItem("🍝", "Continental", "All", "Continental", "Pasta, Garlic Omelette, Grilled Chicken")
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
    ) {
        CookMateTopBar(
            title = when (language) {
                AppLanguage.TELUGU -> "వంటకాల ప్రాంతాలు"
                AppLanguage.HINDI -> "क्षेत्रीय व्यंजन"
                else -> "Explore Cuisines & Regions"
            },
            onBack = onBack
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(items) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(145.dp)
                        .clickable { onSelectCuisineAndRegion(item.cuisineKey, item.regionKey) },
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(item.emoji, fontSize = 30.sp)
                        Column {
                            Text(
                                text = item.title,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = DarkText
                            )
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = item.subtitle,
                                fontSize = 11.sp,
                                color = DarkText.copy(alpha = 0.65f),
                                maxLines = 2
                            )
                        }
                    }
                }
            }
        }
    }
}