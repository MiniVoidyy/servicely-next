package com.servicelynext.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.icons.filled.Dashboard
import androidx.compose.material3.icons.filled.List
import androidx.compose.material3.icons.filled.Power
import androidx.compose.material3.icons.filled.Tune
import androidx.compose.material3.icons.filled.Settings
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.servicelynext.ui.theme.ServicelyNextTheme
import com.servicelynext.ui.route.Screens
import com.servicelynext.ui.viewmodel.DashboardViewModel
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement

@Composable
fun DashboardScreen(tab: String = "overview") {
    val viewModel: DashboardViewModel = hiltViewModel()

    ServicelyNextTheme {
        Scaffold(
            topBar = {
                TopAppBar(title = { Text("Dashboard") })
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
                    QuickStatCard(
                        label = "Services Managed",
                        value = "0",
                        icon = androidx.compose.material3.icons.filled.List,
                        color = MaterialTheme.colorScheme.primary
                    )
                    QuickStatCard(
                        label = "Wakelocks Released",
                        value = "0",
                        icon = androidx.compose.material3.icons.filled.Power,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    QuickStatCard(
                        label = "Service Groups",
                        value = "0",
                        icon = androidx.compose.material3.icons.filled.Group,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickStatCard(label: String, value: String, icon: androidx.compose.material3.Icon, color: androidx.compose.ui.graphics.Color) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp)
            .padding(vertical = 8.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = androidx.compose.foundation.layout.Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Icon(imageVector = icon, contentDescription = null, tint = color)
                Text(text = label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Text(text = value, style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onSurface)
        }
    }
}
