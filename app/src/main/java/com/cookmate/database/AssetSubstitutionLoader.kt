package com.cookmate.database

import android.content.Context
import android.util.Log
import com.cookmate.model.AppLanguage
import org.json.JSONObject
import java.util.Locale

data class SubstitutionOption(
    val ingredientId: String,
    val names: Map<AppLanguage, String>,
    val ratioOrAmount: String,
    val notes: String
)

data class SubstitutionEntry(
    val id: String,
    val names: Map<AppLanguage, String>,
    val substitutions: List<SubstitutionOption>
)

object AssetSubstitutionLoader {

    private const val TAG = "AssetSubstitutionLoader"
    private const val SUBSTITUTIONS_ASSET_PATH =
        "Substitutions/cookmate_ingredient_substitutions_en_te_hi.json"

    private var cachedEntries: List<SubstitutionEntry>? = null

    fun loadAll(context: Context, forceReload: Boolean = false): List<SubstitutionEntry> {
        if (!forceReload && cachedEntries != null) {
            return cachedEntries.orEmpty()
        }

        val parsed = try {
            val jsonText = context.assets.open(SUBSTITUTIONS_ASSET_PATH)
                .bufferedReader(Charsets.UTF_8)
                .use { it.readText() }
            parseJson(jsonText)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to load $SUBSTITUTIONS_ASSET_PATH", e)
            emptyList()
        }

        Log.d(TAG, "Loaded substitution entries=${parsed.size}")
        cachedEntries = parsed
        return parsed
    }

    private fun normalizeQuery(raw: String): String {
        val cleaned = raw.trim()
            .lowercase(Locale.ROOT)
            .replace("_", " ")
            .replace(Regex("""[^\p{L}\p{N}\s]"""), " ")
            .replace(Regex("""\s+"""), " ")
            .trim()

        if (cleaned.length < 4 || !cleaned.all { it.code < 128 }) {
            return cleaned
        }

        return when {
            cleaned.endsWith("ies") && cleaned.length > 4 -> cleaned.dropLast(3) + "y"
            cleaned.endsWith("oes") && cleaned.length > 4 -> cleaned.dropLast(2)
            cleaned.endsWith("s") && !cleaned.endsWith("ss") && !cleaned.endsWith("us") -> cleaned.dropLast(1)
            else -> cleaned
        }
    }

    private fun matchesCandidate(candidate: String, normalizedQuery: String): Boolean {
        val normCandidate = normalizeQuery(candidate)
        if (normCandidate.isEmpty() || normalizedQuery.isEmpty()) return false
        if (normCandidate == normalizedQuery) return true

        if (normalizedQuery.length <= 3) {
            val words = normCandidate.split(" ")
            return normalizedQuery in words
        }

        return normCandidate.contains(normalizedQuery) || normalizedQuery.contains(normCandidate)
    }

    fun findTip(
        context: Context,
        ingredient: String,
        language: AppLanguage
    ): String? {
        val normalizedQuery = normalizeQuery(ingredient)
        if (normalizedQuery.isEmpty()) return null

        val entries = loadAll(context)
        val matched = entries.firstOrNull { entry ->
            matchesCandidate(entry.id, normalizedQuery) ||
                    entry.names.values.any { localizedName ->
                        matchesCandidate(localizedName, normalizedQuery)
                    }
        } ?: return null

        if (matched.substitutions.isEmpty()) return null

        return matched.substitutions.joinToString("\n") { sub ->
            val subName = sub.names[language]
                ?.takeIf { it.isNotBlank() }
                ?: sub.names[AppLanguage.ENGLISH].orEmpty()
            val ratioPart = sub.ratioOrAmount.takeIf { it.isNotBlank() }?.let { " ($it)" }.orEmpty()
            val notesPart = sub.notes.takeIf { it.isNotBlank() }?.let { " — $it" }.orEmpty()
            "• $subName$ratioPart$notesPart"
        }
    }

    private fun parseJson(jsonText: String): List<SubstitutionEntry> {
        val root = JSONObject(jsonText)
        val ingArray = root.optJSONArray("ingredients") ?: return emptyList()
        val result = mutableListOf<SubstitutionEntry>()

        for (i in 0 until ingArray.length()) {
            val obj = ingArray.optJSONObject(i) ?: continue
            val id = obj.optString("id", "").trim()
            val nameObj = obj.optJSONObject("name")
            val names = mapOf(
                AppLanguage.ENGLISH to nameObj?.optString("en", "").orEmpty().trim(),
                AppLanguage.TELUGU to nameObj?.optString("te", "").orEmpty().trim(),
                AppLanguage.HINDI to nameObj?.optString("hi", "").orEmpty().trim()
            )

            val subsArray = obj.optJSONArray("substitutions")
            val subs = mutableListOf<SubstitutionOption>()
            if (subsArray != null) {
                for (j in 0 until subsArray.length()) {
                    val subObj = subsArray.optJSONObject(j) ?: continue
                    val subNameObj = subObj.optJSONObject("name")
                    val subNames = mapOf(
                        AppLanguage.ENGLISH to subNameObj?.optString("en", "").orEmpty().trim(),
                        AppLanguage.TELUGU to subNameObj?.optString("te", "").orEmpty().trim(),
                        AppLanguage.HINDI to subNameObj?.optString("hi", "").orEmpty().trim()
                    )
                    subs.add(
                        SubstitutionOption(
                            ingredientId = subObj.optString("ingredient_id", "").trim(),
                            names = subNames,
                            ratioOrAmount = subObj.optString("ratio_or_amount", "").trim(),
                            notes = subObj.optString("notes", "").trim()
                        )
                    )
                }
            }

            if (id.isNotEmpty() || names.values.any { it.isNotEmpty() }) {
                result.add(
                    SubstitutionEntry(
                        id = id,
                        names = names,
                        substitutions = subs
                    )
                )
            }
        }

        return result
    }
}