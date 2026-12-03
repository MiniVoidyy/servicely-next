package com.servicelynext.ui.viewmodel

import androidx.hilt.lifecycle.ViewModelInject
import androidx.lifecycle.viewmodel.ViewModel
import com.servicelynext.data.model.ServiceGroup
import javax.inject.Inject

@ViewModelInject
class ServiceGroupsViewModel @Inject constructor(
) : ViewModel() {

    val groups = mutableListOf(
        ServiceGroup(id = "g1", name = "System Core", packageNames = emptyList(), color = 0xFF6366F1, icon = "device_hub"),
        ServiceGroup(id = "g2", name = "Network", packageNames = emptyList(), color = 0xFF0EA5E9, icon = "wifi"),
        ServiceGroup(id = "g3", name = "Location", packageNames = emptyList(), color = 0xFF22D3EE, icon = "location_on"),
        ServiceGroup(id = "g4", name = "Google Services", packageNames = emptyList(), color = 0xFF6366F1, icon = "edit")
    )

    fun addGroup(name: String, packages: List<String>, color: Int) {
        groups.add(ServiceGroup(
            id = "g${groups.size + 1}",
            name = name,
            packageNames = packages,
            color = color,
            icon = "group"
        ))
    }

    fun removeGroup(id: String) {
        groups.removeIf { it.id == id }
    }
}
