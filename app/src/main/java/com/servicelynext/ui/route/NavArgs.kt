package com.servicelynext.ui.route

data class DashboardArgs(val tab: String = "overview")
data class ServicesArgs(val packageFilter: String? = null)
data class WakelocksArgs(val onlyPersistent: Boolean = false)
data class ServiceGroupsArgs()
data class ServiceDetailsArgs(val packageName: String? = null)
data class SettingsArgs()
data class RootArgs()
