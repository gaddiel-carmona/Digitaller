package org.digitaller.project.ui

import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.*
import org.digitaller.project.viewmodel.TallerViewModel

@Composable
fun TallerApp(viewModel: TallerViewModel) {
    var pantalla by remember { mutableStateOf("MENU") }

    MaterialTheme {
        when (pantalla) {
            "MENU" -> MainMenu(onSelect = { pantalla = it })
            "CLIENTES" -> ClienteScreen(viewModel = viewModel, onBack = { pantalla = "MENU" })
            "VEHICULOS" -> VehiculoScreen(viewModel = viewModel, onBack = { pantalla = "MENU" })
            "REPARACIONES" -> ReparacionesScreen(viewModel = viewModel, onBack = { pantalla = "MENU" })
            "MANTENIMIENTOS" -> MantenimientoScreen(viewModel = viewModel, onBack = { pantalla = "MENU" })
        }
    }
}