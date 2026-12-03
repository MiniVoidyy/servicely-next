package com.servicelynext.data.repository

import com.servicelynext.data.local.preferences.AppPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class PreferencesRepositoryImpl(private val prefs: AppPreferences) : PreferencesRepository {

    override suspend val themeMode: Flow<String>
        get() = flow { emit(prefs.read(AppPreferencesKeys.THEME_MODE).await()) }

    override suspend val dynamicColor: Flow<Boolean>
        get() = flow { emit(prefs.read(AppPreferencesKeys.DYNAMIC_COLOR).await()) }

    override suspend val showSystemServices: Flow<Boolean>
        get() = flow { emit(prefs.read(AppPreferencesKeys.SHOW_SYSTEM_SERVICES).await()) }

    override suspend val autoDisable: Flow<Boolean>
        get() = flow { emit(prefs.read(AppPreferencesKeys.AUTO_DISABLE_ENABLED).await()) }

    override suspend val autoReleaseWakelocks: Flow<Boolean>
        get() = flow { emit(prefs.read(AppPreferencesKeys.AUTO_RELEASE_WAKELocks).await()) }

    override suspend val serviceFilter: Flow<String>
        get() = flow { emit(prefs.read(AppPreferencesKeys.SERVICE_FILTER).await()) }

    override suspend val showCategories: Flow<Boolean>
        get() = flow { emit(prefs.read(AppPreferencesKeys.SHOW_CATEGORIES).await()) }

    override suspend fun setThemeMode(value: String) =
        prefs.write(AppPreferencesKeys.THEME_MODE, value)

    override suspend fun setDynamicColor(value: Boolean) =
        prefs.write(AppPreferencesKeys.DYNAMIC_COLOR, value)

    override suspend fun setShowSystemServices(value: Boolean) =
        prefs.write(AppPreferencesKeys.SHOW_SYSTEM_SERVICES, value)

    override suspend fun setAutoDisable(value: Boolean) =
        prefs.write(AppPreferencesKeys.AUTO_DISABLE_ENABLED, value)

    override suspend fun setAutoReleaseWakelocks(value: Boolean) =
        prefs.write(AppPreferencesKeys.AUTO_RELEASE_WAKELocks, value)

    override suspend fun setServiceFilter(value: String) =
        prefs.write(AppPreferencesKeys.SERVICE_FILTER, value)

    override suspend fun setShowCategories(value: Boolean) =
        prefs.write(AppPreferencesKeys.SHOW_CATEGORIES, value)
}
