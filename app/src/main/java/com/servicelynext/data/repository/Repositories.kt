package com.servicelynext.data.repository

import com.servicelynext.data.model.AppService
import com.servicelynext.data.model.ServiceGroup
import com.servicelynext.data.model.ServiceRule
import com.servicelynext.data.model.Wakelock
import com.servicelynext.data.model.WakelockRule
import kotlinx.coroutines.flow.Flow

interface ServiceRepository {
    suspend fun getServices(showSystem: Boolean): Flow<List<AppService>>
    suspend fun getServicesByGroup(group: ServiceGroup): Flow<List<AppService>>
    suspend fun toggleService(packageName: String, enable: Boolean): Boolean
    suspend fun bulkToggle(packages: List<String>, enable: Boolean): Int
    suspend fun bulkToggleGroup(group: ServiceGroup, enable: Boolean): Int
}

interface WakelockRepository {
    suspend fun getWakelocks(onlyPersistent: Boolean): Flow<List<Wakelock>>
    suspend fun releaseWakelock(name: String): Boolean
    suspend fun releaseAll(): Int
    suspend fun applyWakelockRule(wakelockName: String, action: String): Boolean
}

interface PreferencesRepository {
    suspend val themeMode: Flow<String>
    suspend val dynamicColor: Flow<Boolean>
    suspend val showSystemServices: Flow<Boolean>
    suspend val autoDisable: Flow<Boolean>
    suspend val autoReleaseWakelocks: Flow<Boolean>
    suspend val serviceFilter: Flow<String>
    suspend val showCategories: Flow<Boolean>

    suspend fun setThemeMode(value: String)
    suspend fun setDynamicColor(value: Boolean)
    suspend fun setShowSystemServices(value: Boolean)
    suspend fun setAutoDisable(value: Boolean)
    suspend fun setAutoReleaseWakelocks(value: Boolean)
    suspend fun setServiceFilter(value: String)
    suspend fun setShowCategories(value: Boolean)
}
