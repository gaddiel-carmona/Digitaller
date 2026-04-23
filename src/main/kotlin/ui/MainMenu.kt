package ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MainMenu(onSelect: (String) -> Unit) {
    Column(
        modifier = Modifier.padding(24.dp),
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