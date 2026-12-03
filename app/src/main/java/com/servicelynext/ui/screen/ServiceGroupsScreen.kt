package com.servicelynext.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.icons.filled.Group
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.servicelynext.ui.theme.ServicelyNextTheme
import com.servicelynext.ui.viewmodel.ServiceGroupsViewModel
import com.servicelynext.data.model.ServiceGroup
import com.servicelynext.ui.route.Screens

@Composable
fun ServiceGroupsScreen() {
    val viewModel: ServiceGroupsViewModel = hiltViewModel()
    val groups by remember { viewModel.groups }

    ServicelyNextTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Service Groups") },
                    actions = {
                        Button(onClick = { /* add group */ }) {
                            Text(text = "Add")
                        }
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
                    if (groups.isEmpty()) {
                        Text(
                            text = "No groups created yet",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        androidx.compose.foundation.lazy.LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = androidx.compose.foundation.lazy.LazyColumnDefaults.itemPadding(8.dp)
                        ) {
                            items(groups) { group: ServiceGroup ->
                                GroupCard(group = group)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GroupCard(group: ServiceGroup) {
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
                Text(text = group.name, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                Text(text = "${group.packageNames.size} services", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Button(onClick = { /* bulk toggle */ }, modifier = Modifier.padding(start = 8.dp)) {
                Text(text = "Toggle All")
            }
        }
    }
}
