package com.ute.catalogo.ui

// ui/PantallaCategoria_mp.kt

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun PantallaCategoria_mp() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(Icons.Default.AllInbox, null, Modifier.size(80.dp),
                tint = MaterialTheme.colorScheme.primary)
            Text("Categorias de motos", style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold)
            Text("Proximanente estara la lista de categorias", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaCategoria_Preview_mp() {
    MaterialTheme { Paso03_NavigationScreenCalderon_mp() }
}
