package com.servicelynext.ui.viewmodel

import androidx.hilt.lifecycle.ViewModelInject
import androidx.lifecycle.viewmodel.ViewModel
import androidx.lifecycle.viewModelScope
import com.servicelynext.data.model.Wakelock
import com.servicelynext.domain.usecase.ApplyWakelockRuleUseCase
import com.servicelynext.domain.usecase.GetWakelocksUseCase
import com.servicelynext.domain.usecase.ReleaseWakelockUseCase
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

@ViewModelInject
class WakelocksViewModel @Inject constructor(
    private val getWakelocks: GetWakelocksUseCase,
    private val releaseWakelock: ReleaseWakelockUseCase,
    private val applyWakelockRule: ApplyWakelockRuleUseCase
) : ViewModel() {

    private val _onlyPersistent = MutableStateFlow(false)
    val onlyPersistent = _onlyPersistent.asStateFlow()

    private val _autoRelease = MutableStateFlow(false)
    val autoRelease = _autoRelease.asStateFlow()

    private val _wakelocks = MutableStateFlow<List<Wakelock>>(emptyList())
    val wakelocks = _wakelocks.asStateFlow()

    private val _loading = MutableStateFlow(false)
    val loading = _loading.asStateFlow()

    init {
        viewModelScope.launch {
            combine(_onlyPersistent, _autoRelease) { pers, ar -> Triple(pers, ar) }
                .collect { (pers, ar) ->
                    _loading.value = true
                    try {
                        _wakelocks.value = getWakelocks.invoke(pers).first()
                        if (ar) {
                            _wakelocks.value.forEach { wl ->
                                applyWakelockRule.invoke(wl.name, "RELEASE")
                            }
                        }
                    } finally {
                        _loading.value = false
                    }
                }
        }
    }

    fun setOnlyPersistent(value: Boolean) { _onlyPersistent.value = value }
    fun setAutoRelease(value: Boolean) { _autoRelease.value = value }

    fun release(name: String) {
        viewModelScope.launch { releaseWakelock.invoke(name) }
    }

    fun releaseAll() {
        viewModelScope.launch { releaseWakelock.invokeAll() }
    }
}
