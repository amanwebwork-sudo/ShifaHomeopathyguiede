package com.example.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.AppLanguage
import com.example.ui.theme.AppThemePalette
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "shifa_homeo_prefs")

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val FAVORITE_IDS = stringSetPreferencesKey("favorite_remedy_ids")
        val RECENT_IDS = stringPreferencesKey("recent_remedy_ids")
        val LANGUAGE = stringPreferencesKey("app_language")
        val THEME_PALETTE = stringPreferencesKey("app_theme_palette")
        val TEXT_ZOOM_SCALE = floatPreferencesKey("text_zoom_scale")
    }

    val favoriteIds: Flow<Set<String>> = context.dataStore.data.map { prefs ->
        prefs[Keys.FAVORITE_IDS] ?: setOf("arnica", "aconite", "nux_vomica")
    }

    val recentIds: Flow<List<String>> = context.dataStore.data.map { prefs ->
        val raw = prefs[Keys.RECENT_IDS] ?: ""
        if (raw.isBlank()) emptyList() else raw.split(",").filter { it.isNotBlank() }
    }

    val language: Flow<AppLanguage> = context.dataStore.data.map { prefs ->
        when (prefs[Keys.LANGUAGE]) {
            AppLanguage.URDU_NASTALIQ.name -> AppLanguage.URDU_NASTALIQ
            AppLanguage.ROMAN_URDU.name -> AppLanguage.ROMAN_URDU
            else -> AppLanguage.ENGLISH
        }
    }

    val themePalette: Flow<AppThemePalette> = context.dataStore.data.map { prefs ->
        runCatching {
            AppThemePalette.valueOf(prefs[Keys.THEME_PALETTE] ?: AppThemePalette.EMERALD.name)
        }.getOrDefault(AppThemePalette.EMERALD)
    }

    val textZoomScale: Flow<Float> = context.dataStore.data.map { prefs ->
        (prefs[Keys.TEXT_ZOOM_SCALE] ?: 1.0f).coerceIn(0.85f, 1.80f)
    }

    suspend fun toggleFavorite(remedyId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.FAVORITE_IDS] ?: setOf("arnica", "aconite", "nux_vomica")
            prefs[Keys.FAVORITE_IDS] = if (remedyId in current) {
                current - remedyId
            } else {
                current + remedyId
            }
        }
    }

    suspend fun recordViewed(remedyId: String) {
        context.dataStore.edit { prefs ->
            val current = (prefs[Keys.RECENT_IDS] ?: "")
                .split(",")
                .filter { it.isNotBlank() && it != remedyId }
            val updated = (listOf(remedyId) + current).take(8)
            prefs[Keys.RECENT_IDS] = updated.joinToString(",")
        }
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.dataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = language.name
        }
    }

    suspend fun setThemePalette(palette: AppThemePalette) {
        context.dataStore.edit { prefs ->
            prefs[Keys.THEME_PALETTE] = palette.name
        }
    }

    suspend fun setTextZoomScale(scale: Float) {
        context.dataStore.edit { prefs ->
            prefs[Keys.TEXT_ZOOM_SCALE] = scale.coerceIn(0.85f, 1.80f)
        }
    }
}
