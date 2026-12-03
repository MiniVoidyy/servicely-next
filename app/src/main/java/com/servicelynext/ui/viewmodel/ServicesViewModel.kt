package com.servicelynext.ui.viewmodel

import androidx.hilt.lifecycle.ViewModelInject
import androidx.lifecycle.viewmodel.ViewModel
import androidx.lifecycle.viewModelScope
import com.servicelynext.data.model.AppService
import com.servicelynext.data.model.ServiceGroup
import com.servicelynext.data.repository.PreferencesRepository
import com.servicelynext.domain.usecase.BulkToggleUseCase
import com.servicelynext.domain.usecase.GetServicesUseCase
import com.servicelynext.domain.usecase.ToggleServiceUseCase
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

@ViewModelInject
class ServicesViewModel @Inject constructor(
    private val getServices: GetServicesUseCase,
    private val toggleService: ToggleServiceUseCase,
    private val bulkToggle: BulkToggleUseCase,
    private val prefs: PreferencesRepository
) : ViewModel() {

    private val _showSystem = MutableStateFlow(false)
    val showSystem = _showSystem.asStateFlow()

    private val _filter = MutableStateFlow("")
    val filter = _filter.asStateFlow()

    private val _selectedCategory = MutableStateFlow("all")
    val selectedCategory = _selectedCategory.asStateFlow()

    private val _showCategories = MutableStateFlow(false)
    val showCategories = _showCategories.asStateFlow()

    private val _services = MutableStateFlow<List<AppService>>(emptyList())
    val services = _services.asStateFlow()

    private val _loading = MutableStateFlow(false)
    val loading = _loading.asStateFlow()

    val categories = listOf("all", "system", "network", "location", "sensor", "account", "other")

    init {
        viewModelScope.launch {
            _showCategories.value = prefs.showCategories.first()
        }
        viewModelScope.launch {
            combine(_showSystem, _filter, _selectedCategory) { sys, f, c ->
                Triple(sys, f, c)
            }.collect { (sys, f, c) ->
                _loading.value = true
                try {
                    val all = getServices.invoke(sys).first()
                    _services.value = all.filter { svc ->
                        val matchesText = f.isEmpty() || svc.name.contains(f, ignoreCase = true) ||
                            svc.packageName.contains(f, ignoreCase = true)
                        val matchesCat = c == "all" || svc.category == c
                        matchesText && matchesCat
                    }
                } finally {
                    _loading.value = false
                }
            }
        }
    }

    fun setShowSystem(value: Boolean) { _showSystem.value = value }
    fun setFilter(value: String) { _filter.value = value }
    fun setCategory(value: String) { _selectedCategory.value = value }
    fun setShowCategories(value: Boolean) {
        _showCategories.value = value
        viewModelScope.launch { prefs.setShowCategories(value) }
    }

    fun toggle(packageName: String, enable: Boolean) {
        viewModelScope.launch { toggleService.invoke(packageName, enable) }
    }

    fun bulkToggle(packages: List<String>, enable: Boolean) {
        viewModelScope.launch { bulkToggle.invoke(packages, enable) }
    }

    fun bulkToggleGroup(group: ServiceGroup, enable: Boolean) {
        viewModelScope.launch { bulkToggle.invokeGroup(group, enable) }
    }
}
