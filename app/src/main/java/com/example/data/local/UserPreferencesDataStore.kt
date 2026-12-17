package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.academyPrefsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "academy_preferences"
)

data class AppPreferences(
    val darkModeEnabled: Boolean = false,
    val followSystemTheme: Boolean = true,
    val ttsSpeechRate: Float = 0.9f,
    val adDateKey: String = "",
    val adPromptsShownToday: Int = 0,
    val lastAdClickTimestampMs: Long = 0L
)

class UserPreferencesDataStore(private val context: Context) {

    private object Keys {
        val DARK_MODE = booleanPreferencesKey("dark_mode_enabled")
        val FOLLOW_SYSTEM = booleanPreferencesKey("follow_system_theme")
        val TTS_RATE = floatPreferencesKey("tts_speech_rate")
        val AD_DATE_KEY = stringPreferencesKey("ad_date_key")
        val AD_PROMPTS_TODAY = intPreferencesKey("ad_prompts_today")
        val LAST_AD_CLICK_MS = longPreferencesKey("last_ad_click_ms")
    }

    val preferencesFlow: Flow<AppPreferences> = context.academyPrefsDataStore.data.map { prefs ->
        AppPreferences(
            darkModeEnabled = prefs[Keys.DARK_MODE] ?: false,
            followSystemTheme = prefs[Keys.FOLLOW_SYSTEM] ?: true,
            ttsSpeechRate = prefs[Keys.TTS_RATE] ?: 0.9f,
            adDateKey = prefs[Keys.AD_DATE_KEY] ?: "",
            adPromptsShownToday = prefs[Keys.AD_PROMPTS_TODAY] ?: 0,
            lastAdClickTimestampMs = prefs[Keys.LAST_AD_CLICK_MS] ?: 0L
        )
    }

    suspend fun setThemeMode(followSystem: Boolean, darkMode: Boolean) {
        context.academyPrefsDataStore.edit { prefs ->
            prefs[Keys.FOLLOW_SYSTEM] = followSystem
            prefs[Keys.DARK_MODE] = darkMode
        }
    }

    suspend fun setTtsSpeechRate(rate: Float) {
        context.academyPrefsDataStore.edit { prefs ->
            prefs[Keys.TTS_RATE] = rate.coerceIn(0.6f, 1.2f)
        }
    }

    suspend fun recordAdPromptShown(todayDateKey: String) {
        context.academyPrefsDataStore.edit { prefs ->
            val prevDate = prefs[Keys.AD_DATE_KEY] ?: ""
            val currentCount = if (prevDate == todayDateKey) (prefs[Keys.AD_PROMPTS_TODAY] ?: 0) else 0
            prefs[Keys.AD_DATE_KEY] = todayDateKey
            prefs[Keys.AD_PROMPTS_TODAY] = currentCount + 1
        }
    }

    suspend fun recordAdClick(nowMs: Long = System.currentTimeMillis()) {
        context.academyPrefsDataStore.edit { prefs ->
            prefs[Keys.LAST_AD_CLICK_MS] = nowMs
        }
    }
}
