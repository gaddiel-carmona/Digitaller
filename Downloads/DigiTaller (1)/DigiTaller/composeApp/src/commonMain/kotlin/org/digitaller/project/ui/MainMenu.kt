package org.digitaller.project.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MainMenu(onSelect: (String) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("DigiTaller", style = MaterialTheme.typography.h4)

        Button(onClick = { onSelect("CLIENTES") }) {
            Text("Gestió de clients")
        }
        Button(onClick = { onSelect("VEHICULOS") }) {
            Text("Gestió de vehicles")
        }
        Button(onClick = { onSelect("REPARACIONES") }) {
            Text("Reparacions")
        }
        Button(onClick = { onSelect("MANTENIMIENTOS") }) {
            Text("Manteniments")
        }
    }
}