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
import androidx.compose.material3.icons.filled.Info
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.servicelynext.ui.theme.ServicelyNextTheme
import com.servicelynext.ui.viewmodel.RootViewModel
import com.servicelynext.ui.route.Screens

@Composable
fun RootCheckScreen() {
    val viewModel: RootViewModel = hiltViewModel()
    val isRooted by viewModel.isRooted.collectAsState()
    val checking by viewModel.checking.collectAsState()

    ServicelyNextTheme {
        Scaffold(
            topBar = {
                TopAppBar(title = { Text("Root Check") })
            }
        ) { padding ->
            Surface(
                modifier = Modifier.fillMaxSize().padding(padding),
                color = MaterialTheme.colorScheme.surface
            ) {
                Column(
                    modifier = Modifier.fillMaxSize().padding(16.dp),
                    horizontalAlignment = androidx.compose.foundation.layout.Alignment.CenterHorizontally
                ) {
                    if (checking) {
                        androidx.compose.material3.CircularProgressIndicator(modifier = Modifier.size(40.dp))
                    } else {
                        Icon(
                            imageVector = if (isRooted) Info else androidx.compose.material3.icons.filled.Warning,
                            contentDescription = if (isRooted) "Rooted" else "Not rooted",
                            tint = if (isRooted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                        )
                        Text(
                            text = if (isRooted) "Root access detected" else "Root access not available",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (isRooted) "servicely-next can manage services and kernel tuning." else "Most features require a rooted device.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Button(
                        onClick = { viewModel.check() },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(text = if (checking) "Checking…" else "Check Root Again")
                    }
                }
            }
        }
    }
}
