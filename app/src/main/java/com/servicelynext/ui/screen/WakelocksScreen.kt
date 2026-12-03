package com.servicelynext.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.icons.filled.Power
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.servicelynext.ui.theme.ServicelyNextTheme
import com.servicelynext.ui.viewmodel.WakelocksViewModel
import com.servicelynext.data.model.Wakelock
import com.servicelynext.ui.route.Screens

@Composable
fun WakelocksScreen(onlyPersistent: Boolean = false) {
    val viewModel: WakelocksViewModel = hiltViewModel()
    val wakelocks by viewModel.wakelocks.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val persistent by viewModel.onlyPersistent.collectAsState()
    val autoRelease by viewModel.autoRelease.collectAsState()

    ServicelyNextTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Wakelocks") },
                    actions = {
                        Switch(
                            checked = persistent,
                            onCheckedChange = { viewModel.setOnlyPersistent(it) }
                        )
                        Text("Persistent", style = MaterialTheme.typography.labelLarge)
                    }
                )
            }
        ) { padding ->
            Surface(
                modifier = Modifier.fillMaxSize().padding(padding),
                color = MaterialTheme.colorScheme.surface
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = androidx.compose.foundation.layout.Alignment.CenterHorizontally
                ) {
                    if (loading) {
                        androidx.compose.material3.CircularProgressIndicator(modifier = Modifier.size(40.dp))
                    } else {
                        Text(
                            text = if (wakelocks.isEmpty()) "No wakelocks detected" else wakelocks.joinToString { it.name },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Button(
                            onClick = { viewModel.releaseAll() },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(text = "Release All Wakelocks")
                        }
                    }

                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                        colors = androidx.compose.material3.CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        androidx.compose.foundation.layout.Row(
                            modifier = Modifier.fillMaxWidth().padding(16.dp),
                            verticalAlignment = androidx.compose.foundation.layout.Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Auto-release on boot",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Switch(
                                checked = autoRelease,
                                onCheckedChange = { viewModel.setAutoRelease(it) }
                            )
                        }
                    }

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = androidx.compose.foundation.lazy.LazyColumnDefaults.itemPadding(8.dp)
                    ) {
                        itemsIndexed(wakelocks) { index, wl ->
                            WakelockItem(wakelock = wl, onRelease = { viewModel.release(wl.name) })
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun WakelockItem(wakelock: Wakelock, onRelease: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 4.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        androidx.compose.foundation.layout.Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = androidx.compose.foundation.layout.Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = wakelock.name, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                Text(text = if (wakelock.persistent) "Persistent" else "Transient", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            androidx.compose.material3.IconButton(onClick = onRelease) {
                androidx.compose.material3.Icon(
                    imageVector = androidx.compose.material3.icons.filled.Power,
                    contentDescription = "Release",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}
