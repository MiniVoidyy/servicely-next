package com.servicelynext.ui.viewmodel

import androidx.hilt.lifecycle.ViewModelInject
import androidx.lifecycle.viewmodel.ViewModel
import com.servicelynext.data.repository.PreferencesRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@ViewModelInject
class SettingsViewModel @Inject constructor(
    private val prefs: PreferencesRepository
) : ViewModel() {

    val themeMode = MutableStateFlow("system")
    val dynamicColor = MutableStateFlow(true)
    val showSystem = MutableStateFlow(false)
    val autoDisable = MutableStateFlow(false)
    val autoReleaseWakelocks = MutableStateFlow(false)
    val showCategories = MutableStateFlow(false)

    init {
        viewModelScope.launch {
            themeMode.value = prefs.themeMode.first()
            dynamicColor.value = prefs.dynamicColor.first()
            showSystem.value = prefs.showSystemServices.first()
            autoDisable.value = prefs.autoDisable.first()
            autoReleaseWakelocks.value = prefs.autoReleaseWakelocks.first()
            showCategories.value = prefs.showCategories.first()
        }
    }

    fun setThemeMode(value: String) {
        viewModelScope.launch { prefs.setThemeMode(value) }
        themeMode.value = value
    }

    fun setDynamicColor(value: Boolean) {
        viewModelScope.launch { prefs.setDynamicColor(value) }
        dynamicColor.value = value
    }

    fun setShowSystem(value: Boolean) {
        viewModelScope.launch { prefs.setShowSystemServices(value) }
        showSystem.value = value
    }

    fun setAutoDisable(value: Boolean) {
        viewModelScope.launch { prefs.setAutoDisable(value) }
        autoDisable.value = value
    }

    fun setAutoReleaseWakelocks(value: Boolean) {
        viewModelScope.launch { prefs.setAutoReleaseWakelocks(value) }
        autoReleaseWakelocks.value = value
    }

    fun setShowCategories(value: Boolean) {
        viewModelScope.launch { prefs.setShowCategories(value) }
        showCategories.value = value
    }
}
