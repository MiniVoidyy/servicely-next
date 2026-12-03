package com.servicelynext.ui.route

import androidx.compose.material3.icons.filled.Home
import androidx.compose.material3.icons.filled.List
import androidx.compose.material3.icons.filled.Settings
import androidx.compose.material3.icons.filled.Power
import androidx.compose.material3.icons.filled.Group
import androidx.compose.material3.icons.filled.Info

object Screens {
    const val ROOT = "root"
    const val DASHBOARD = "dashboard"
    const val SERVICES = "services"
    const val WAKELocks = "wakelocks"
    const val SERVICE_GROUPS = "groups"
    const val SETTINGS = "settings"

    object Icon {
        val Home = Home
        val List = List
        val Power = Power
        val Group = Group
        val Settings = Settings
        val Info = Info
    }
}

sealed class AppRoute(val route: String, val title: String, val icon: Any? = null) {
    object Root : AppRoute(Screens.ROOT, "Root Check")
    object Dashboard : AppRoute(Screens.DASHBOARD, "Dashboard", Screens.Icon.Home)
    object Services : AppRoute(Screens.SERVICES, "Services", Screens.Icon.List)
    object Wakelocks : AppRoute(Screens.WAKELocks, "Wakelocks", Screens.Icon.Power)
    object ServiceGroups : AppRoute(Screens.SERVICE_GROUPS, "Groups", Screens.Icon.Group)
    object Settings : AppRoute(Screens.SETTINGS, "Settings", Screens.Icon.Settings)

    val all = listOf(Dashboard, Services, Wakelocks, ServiceGroups, Settings)

    fun fromRoute(route: String): AppRoute = when (route) {
        Screens.ROOT -> Root
        Screens.SERVICES -> Services
        Screens.WAKELocks -> Wakelocks
        Screens.SERVICE_GROUPS -> ServiceGroups
        Screens.SETTINGS -> Settings
        else -> Dashboard
    }
}
