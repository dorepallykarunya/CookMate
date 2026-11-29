package com.cookmate.database

import android.content.Context
import com.cookmate.model.AppLanguage
import com.cookmate.model.UserSessionState

object SessionStorage {
    private const val PREFS_NAME = "cookmate_session_prefs"
    private const val KEY_LANGUAGE = "selected_language"
    private const val KEY_ONBOARDED = "has_selected_language"
    private const val KEY_HEALTH_GOAL = "health_goal"

    fun hasSelectedLanguage(context: Context): Boolean {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getBoolean(KEY_ONBOARDED, false)
    }

    fun loadSession(context: Context): UserSessionState {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val langName = prefs.getString(KEY_LANGUAGE, AppLanguage.ENGLISH.name)
            ?: AppLanguage.ENGLISH.name
        val language = runCatching { AppLanguage.valueOf(langName) }
            .getOrDefault(AppLanguage.ENGLISH)

        val savedGoal = prefs.getString(KEY_HEALTH_GOAL, "No Preference") ?: "No Preference"
        val mappedCondition = if (savedGoal == "No Preference") "None" else savedGoal

        return UserSessionState(
            language = language,
            longTermHealthGoal = savedGoal,
            healthCondition = mappedCondition
        )
    }

    fun saveLanguage(context: Context, language: AppLanguage) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_LANGUAGE, language.name)
            .putBoolean(KEY_ONBOARDED, true)
            .apply()
    }

    fun saveHealthGoal(context: Context, goal: String) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_HEALTH_GOAL, goal)
            .apply()
    }
}