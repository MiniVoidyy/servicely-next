package com.servicelynext.ui.viewmodel

import androidx.hilt.lifecycle.ViewModelInject
import androidx.lifecycle.viewmodel.ViewModel
import com.servicelynext.domain.usecase.CheckRootUseCase
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@ViewModelInject
class RootViewModel @Inject constructor(
    private val checkRoot: CheckRootUseCase
) : ViewModel() {

    val isRooted = MutableStateFlow(false)
    val checking = MutableStateFlow(false)

    fun check() {
        viewModelScope.launch {
            checking.value = true
            try {
                isRooted.value = checkRoot.invoke()
            } finally {
                checking.value = false
            }
        }
    }
}
