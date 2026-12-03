package com.servicelynext.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.icons.filled.Settings
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.servicelynext.ui.theme.ServicelyNextTheme
import com.servicelynext.ui.viewmodel.SettingsViewModel
import com.servicelynext.ui.route.Screens

@Composable
fun SettingsScreen() {
    val viewModel: SettingsViewModel = hiltViewModel()
    val themeMode by viewModel.themeMode.collectAsState()
    val dynamicColor by viewModel.dynamicColor.collectAsState()
    val showSystem by viewModel.showSystem.collectAsState()
    val autoDisable by viewModel.autoDisable.collectAsState()
    val autoRelease by viewModel.autoReleaseWakelocks.collectAsState()
    val showCategories by viewModel.showCategories.collectAsState()

    ServicelyNextTheme {
        Scaffold(
            topBar = {
                TopAppBar(title = { Text("Settings") })
            }
        ) { padding ->
            Surface(
                modifier = Modifier.fillMaxSize().padding(padding),
                color = MaterialTheme.colorScheme.surface
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    SettingRow(
                        title = "Dynamic Color",
                        subtitle = "Match theme to your wallpaper (Android 12+)",
                        checked = dynamicColor,
                        onCheckedChange = { viewModel.setDynamicColor(it) }
                    )
                    SettingRow(
                        title = "Show System Services",
                        subtitle = "Include system packages in the services list",
                        checked = showSystem,
                        onCheckedChange = { viewModel.setShowSystem(it) }
                    )
                    SettingRow(
                        title = "Auto-Disable on Boot",
                        subtitle = "Hibernate selected services at boot",
                        checked = autoDisable,
                        onCheckedChange = { viewModel.setAutoDisable(it) }
                    )
                    SettingRow(
                        title = "Auto-Release Wakelocks",
                        subtitle = "Release wakelocks automatically on boot",
                        checked = autoRelease,
                        onCheckedChange = { viewModel.setAutoReleaseWakelocks(it) }
                    )
                    SettingRow(
                        title = "Show Category Chips",
                        subtitle = "Filter services by category",
                        checked = showCategories,
                        onCheckedChange = { viewModel.setShowCategories(it) }
                    )
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                        colors = androidx.compose.material3.CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = "Theme Mode", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                            Button(onClick = { viewModel.setThemeMode("system") }, modifier = Modifier.fillMaxWidth()) {
                                Text(text = "System (current: $themeMode)")
                            }
                        }
                    }
                    Button(
                        onClick = { /* export rules */ },
                        modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
                    ) {
                        Text(text = "Export Configuration")
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingRow(title: String, subtitle: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        androidx.compose.foundation.layout.Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = androidx.compose.foundation.layout.Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                Text(text = subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Switch(checked = checked, onCheckedChange = onCheckedChange)
        }
    }
}
