package com.servicelynext.ui.route

import androidx.compose.foundation.layout.WindowInsetsPadding
import androidx.compose.material3.BottomNavigation
import androidx.compose.material3.BottomNavigationItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import androidx.navigation.navGraphBuilder
import androidx.navigation.navigate
import com.servicelynext.ui.screen.RootCheckScreen
import com.servicelynext.ui.screen.DashboardScreen
import com.servicelynext.ui.screen.ServicesScreen
import com.servicelynext.ui.screen.WakelocksScreen
import com.servicelynext.ui.screen.SettingsScreen
import com.servicelynext.ui.screen.ServiceGroupsScreen
import com.servicelynext.ui.screen.ServiceDetailsScreen

@Composable
fun AppRouter() {
    val navController = rememberNavController()

    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route ?: Screens.DASHBOARD

    Scaffold(
        bottomBar = {
            BottomNavigation {
                Screens.all.forEach { screen ->
                    BottomNavigationItem(
                        selected = currentRoute == screen.route,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    inclusive = true
                                }
                            }
                        },
                        icon = {
                            Icon(imageVector = screen.icon ?: androidx.compose.material3.icons.filled.Home, contentDescription = null)
                        },
                        label = { Text(text = screen.title) }
                    )
                }
            }
        }
    ) { padding ->
        Surface(
            modifier = androidx.compose.foundation.layout.Modifier
                .fillMaxSize()
                .padding(padding),
            color = MaterialTheme.colorScheme.surface
        ) {
            NavHost(
                navController = navController,
                startDestination = Screens.DASHBOARD
            ) {
                composable<DashboardArgs>(
                    route = Screens.DASHBOARD,
                    arguments = listOf(navArgument("tab") { type = NavType.StringType; defaultValue = "overview" }),
                    deepLinks = listOf(navDeepLink { uriPattern = "servicely-next://dashboard" })
                ) { backStackEntry ->
                    DashboardScreen(tab = backStackEntry.arguments?.getString("tab") ?: "overview")
                }
                composable<ServicesArgs>(
                    route = Screens.SERVICES,
                    arguments = listOf(navArgument("pkg") { type = NavType.StringType; nullable = true }),
                    deepLinks = listOf(navDeepLink { uriPattern = "servicely-next://services" })
                ) { backStackEntry ->
                    ServicesScreen(packageFilter = backStackEntry.arguments?.getString("pkg"))
                }
                composable<WakelocksArgs>(
                    route = Screens.WAKELocks,
                    arguments = listOf(navArgument("onlyPersistent") { type = NavType.BoolType; defaultValue = false }),
                    deepLinks = listOf(navDeepLink { uriPattern = "servicely-next://wakelocks" })
                ) { backStackEntry ->
                    WakelocksScreen(onlyPersistent = backStackEntry.arguments?.getBoolean("onlyPersistent") == true)
                }
                composable<ServiceGroupsArgs>(
                    route = Screens.SERVICE_GROUPS,
                    deepLinks = listOf(navDeepLink { uriPattern = "servicely-next://groups" })
                ) { backStackEntry ->
                    ServiceGroupsScreen()
                }
                composable<ServiceDetailsArgs>(
                    route = Screens.SERVICE_DETAILS,
                    arguments = listOf(navArgument("pkg") { type = NavType.StringType; nullable = true }),
                    deepLinks = listOf(navDeepLink { uriPattern = "servicely-next://service/*" })
                ) { backStackEntry ->
                    ServiceDetailsScreen(packageName = backStackEntry.arguments?.getString("pkg"))
                }
                composable<SettingsArgs>(
                    route = Screens.SETTINGS,
                    deepLinks = listOf(navDeepLink { uriPattern = "servicely-next://settings" })
                ) { backStackEntry ->
                    SettingsScreen()
                }
                composable<RootArgs>(
                    route = Screens.ROOT,
                    deepLinks = listOf(navDeepLink { uriPattern = "servicely-next://root" })
                ) { backStackEntry ->
                    RootCheckScreen()
                }
            }
        }
    }
}
