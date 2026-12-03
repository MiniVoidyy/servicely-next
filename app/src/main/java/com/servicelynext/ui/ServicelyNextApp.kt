package com.servicelynext.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.servicelynext.ui.theme.ServicelyNextTheme
import com.servicelynext.ui.route.AppRouter

@Composable
fun ServicelyNextApp() {
    ServicelyNextTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.surface
        ) {
            AppRouter()
        }
    }
}
