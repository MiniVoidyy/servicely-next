package com.servicelynext.data.local.preferences

import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.preferencesKey
import androidx.datastore.preferences.context.createDataStore
import androidx.datastore.preferences.preferences
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

object AppPreferencesKeys {
    val THEME_MODE = stringPreferencesKey("theme_mode")
    val DYNAMIC_COLOR = booleanPreferencesKey("dynamic_color")
    val ROOT_AGREED = booleanPreferencesKey("root_agreed")
    val SHOW_SYSTEM_SERVICES = booleanPreferencesKey("show_system_services")
    val AUTO_DISABLE_ENABLED = booleanPreferencesKey("auto_disable_enabled")
    val AUTO_RELEASE_WAKELocks = booleanPreferencesKey("auto_release_wakelocks")
    val LAST_ROOT_CHECK = longPreferencesKey("last_root_check")
    val SERVICE_FILTER = stringPreferencesKey("service_filter")
    val SHOW_CATEGORIES = booleanPreferencesKey("show_categories")
}

class AppPreferences(private val context: android.content.Context) {
    private val dataStore = context.createDataStore(name = "servicely_next_prefs")

    suspend fun <T> read(key: androidx.datastore.preferences.core.PreferenceKey<T>): T =
        dataStore.data.first().map { it[key] ?: key.defaultValue }

    suspend fun write(key: androidx.datastore.preferences.core.PreferenceKey<*>, value: Any?) =
        dataStore.edit { preferences ->
            when {
                key == AppPreferencesKeys.THEME_MODE ->
                    preferences[AppPreferencesKeys.THEME_MODE] = value as String
                key == AppPreferencesKeys.DYNAMIC_COLOR ->
                    preferences[AppPreferencesKeys.DYNAMIC_COLOR] = value as Boolean
                key == AppPreferencesKeys.ROOT_AGREED ->
                    preferences[AppPreferencesKeys.ROOT_AGREED] = value as Boolean
                key == AppPreferencesKeys.SHOW_SYSTEM_SERVICES ->
                    preferences[AppPreferencesKeys.SHOW_SYSTEM_SERVICES] = value as Boolean
                key == AppPreferencesKeys.AUTO_DISABLE_ENABLED ->
                    preferences[AppPreferencesKeys.AUTO_DISABLE_ENABLED] = value as Boolean
                key == AppPreferencesKeys.AUTO_RELEASE_WAKELocks ->
                    preferences[AppPreferencesKeys.AUTO_RELEASE_WAKELocks] = value as Boolean
                key == AppPreferencesKeys.LAST_ROOT_CHECK ->
                    preferences[AppPreferencesKeys.LAST_ROOT_CHECK] = value as Long
                key == AppPreferencesKeys.SERVICE_FILTER ->
                    preferences[AppPreferencesKeys.SERVICE_FILTER] = value as String
                key == AppPreferencesKeys.SHOW_CATEGORIES ->
                    preferences[AppPreferencesKeys.SHOW_CATEGORIES] = value as Boolean
            }
        }
}
