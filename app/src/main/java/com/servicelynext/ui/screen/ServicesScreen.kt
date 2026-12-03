package com.servicelynext.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.icons.filled.List
import androidx.compose.material3.icons.default.FilledCheckCircle
import androidx.compose.material3.icons.default.FilledCircle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.servicelynext.ui.theme.ServicelyNextTheme
import com.servicelynext.ui.viewmodel.ServicesViewModel
import com.servicelynext.data.model.AppService
import com.servicelynext.ui.route.Screens
import com.servicelynext.ui.route.AppRoute
import androidx.navigation.NavController
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import androidx.navigation.navGraphBuilder
import androidx.navigation.navType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun ServicesScreen(packageFilter: String? = null) {
    val viewModel: ServicesViewModel = hiltViewModel()
    val services by viewModel.services.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val showSystem by viewModel.showSystem.collectAsState()
    val filter by viewModel.filter.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()

    ServicelyNextTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Services") },
                    actions = {
                        Switch(
                            checked = showSystem,
                            onCheckedChange = { viewModel.setShowSystem(it) }
                        )
                        Text("System", style = MaterialTheme.typography.labelLarge)
                    }
                )
            }
        ) { padding ->
            Surface(
                modifier = Modifier.fillMaxSize().padding(padding),
                color = MaterialTheme.colorScheme.surface
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    // Search bar
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                        colors = androidx.compose.material3.CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        androidx.compose.foundation.layout.Row(
                            modifier = Modifier.fillMaxWidth().padding(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = androidx.compose.material3.icons.filled.Search,
                                contentDescription = "Search",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            TextField(
                                value = filter,
                                onValueChange = { viewModel.setFilter(it) },
                                placeholder = { Text("Search services…") },
                                singleLine = true,
                                modifier = Modifier.weight(1f).padding(start = 8.dp),
                                colors = androidx.compose.material3.TextFieldDefaults.colors(
                                    unfocusedContainerColor = Color.Transparent,
                                    focusedContainerColor = Color.Transparent
                                )
                            )
                        }
                    }

                    // Category chips
                    if (viewModel.showCategories.value) {
                        androidx.compose.foundation.layout.Row(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 4.dp),
                            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(4.dp)
                        ) {
                            viewModel.categories.forEach { cat ->
                                val selected = selectedCategory == cat
                                androidx.compose.material3.Chip(
                                    onClick = { viewModel.setCategory(cat) },
                                    selected = selected,
                                    colors = androidx.compose.material3.ChipDefaults.colors(
                                        containerColor = if (selected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent,
                                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                                    )
                                ) {
                                    Text(text = cat.capitalize())
                                }
                            }
                        }
                    }

                    if (loading) {
                        androidx.compose.material3.CircularProgressIndicator(
                            modifier = Modifier.align(Alignment.Center)
                        )
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = androidx.compose.foundation.lazy.LazyColumnDefaults.itemPadding(8.dp)
                        ) {
                            itemsIndexed(services) { index, service ->
                                ServiceItem(service = service, onToggle = { enable ->
                                    viewModel.toggle(service.packageName, enable)
                                })
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ServiceItem(service: AppService, onToggle: (Boolean) -> Unit) {
    val enabledColor = MaterialTheme.colorScheme.primary

    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 4.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = if (service.enabled) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f) else MaterialTheme.colorScheme.surface
        )
    ) {
        androidx.compose.foundation.layout.Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
                .clickable { onToggle(!service.enabled) },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = service.name, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                Text(text = service.packageName, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(
                    text = "${service.category.capitalize()}  •  ${if (service.running) "Running" else "Stopped"}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Checkbox(
                checked = service.enabled,
                onCheckedChange = { onToggle(it) },
                colors = androidx.compose.material3.CheckboxDefaults.colors(
                    checkedColor = enabledColor,
                    uncheckedColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}
