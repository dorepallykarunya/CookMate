package com.cookmate.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cookmate.database.SessionStorage
import com.cookmate.model.AppLanguage
import com.cookmate.ui.theme.CreamBackground
import com.cookmate.ui.theme.DarkText
import com.cookmate.ui.theme.PrimaryOrange

@Composable
fun LanguageSwitcherButton(
    currentLanguage: AppLanguage,
    onLanguageSelected: (AppLanguage) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        TextButton(
            onClick = { expanded = true },
            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
        ) {
            Text(
                text = when (currentLanguage) {
                    AppLanguage.ENGLISH -> "🌐 EN"
                    AppLanguage.TELUGU -> "🌐 తె"
                    AppLanguage.HINDI -> "🌐 हि"
                },
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = PrimaryOrange
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            DropdownMenuItem(
                text = {
                    Text(
                        text = if (currentLanguage == AppLanguage.ENGLISH) "✓ English" else "English",
                        fontWeight = if (currentLanguage == AppLanguage.ENGLISH) FontWeight.Bold else FontWeight.Normal
                    )
                },
                onClick = {
                    onLanguageSelected(AppLanguage.ENGLISH)
                    expanded = false
                }
            )
            DropdownMenuItem(
                text = {
                    Text(
                        text = if (currentLanguage == AppLanguage.TELUGU) "✓ తెలుగు (Telugu)" else "తెలుగు (Telugu)",
                        fontWeight = if (currentLanguage == AppLanguage.TELUGU) FontWeight.Bold else FontWeight.Normal
                    )
                },
                onClick = {
                    onLanguageSelected(AppLanguage.TELUGU)
                    expanded = false
                }
            )
            DropdownMenuItem(
                text = {
                    Text(
                        text = if (currentLanguage == AppLanguage.HINDI) "✓ हिंदी (Hindi)" else "हिंदी (Hindi)",
                        fontWeight = if (currentLanguage == AppLanguage.HINDI) FontWeight.Bold else FontWeight.Normal
                    )
                },
                onClick = {
                    onLanguageSelected(AppLanguage.HINDI)
                    expanded = false
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CookMateTopBar(
    title: String,
    onBack: () -> Unit,
    currentLanguage: AppLanguage? = null,
    onLanguageSelected: ((AppLanguage) -> Unit)? = null
) {
    val context = LocalContext.current
    var localLang by remember(currentLanguage) {
        mutableStateOf(currentLanguage ?: SessionStorage.loadSession(context).language)
    }
    val activeLang = currentLanguage ?: localLang

    TopAppBar(
        title = {
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                color = DarkText
            )
        },
        navigationIcon = {
            IconButton(onClick = onBack) {
                Text(
                    text = "←",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryOrange
                )
            }
        },
        actions = {
            LanguageSwitcherButton(
                currentLanguage = activeLang,
                onLanguageSelected = { selected ->
                    localLang = selected
                    SessionStorage.saveLanguage(context, selected)
                    onLanguageSelected?.invoke(selected)
                }
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = CreamBackground
        )
    )
}