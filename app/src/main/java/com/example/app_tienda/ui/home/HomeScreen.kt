package com.example.app_tienda.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun HomeScreen() {
    Scaffold { padding ->
        Column(modifier = Modifier.padding(padding)) {
            Text("Pantalla Home - Verdulería")
        }
    }
}