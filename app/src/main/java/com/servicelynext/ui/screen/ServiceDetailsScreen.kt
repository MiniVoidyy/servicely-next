package com.servicelynext.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.servicelynext.ui.theme.ServicelyNextTheme
import com.servicelynext.ui.viewmodel.ServiceDetailsViewModel

@Composable
fun ServiceDetailsScreen(packageName: String? = null) {
    val viewModel: ServiceDetailsViewModel = hiltViewModel()

    ServicelyNextTheme {
        Scaffold(
            topBar = {
                TopAppBar(title = { Text("Service Details") })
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
                    Text(
                        text = packageName ?: "Select a service",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "App info, activities, receivers, and providers coming soon.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
