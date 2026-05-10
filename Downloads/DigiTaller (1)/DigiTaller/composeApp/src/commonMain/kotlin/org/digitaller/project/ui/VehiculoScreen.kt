package org.digitaller.project.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.digitaller.project.viewmodel.TallerViewModel

@Composable
fun VehiculoScreen(viewModel: TallerViewModel, onBack: () -> Unit) {

    var id by remember { mutableStateOf("") }
    var matricula by remember { mutableStateOf("") }
    var marca by remember { mutableStateOf("") }
    var modelo by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf("") }
    var anyo by remember { mutableStateOf("") }
    var km by remember { mutableStateOf("") }
    var clienteId by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(onClick = onBack) { Text("← Volver") }
        Text("Añadir vehiculo", style = MaterialTheme.typography.h6)

        TextField(value = id, onValueChange = { id = it }, label = { Text("ID (ej: v001)") }, modifier = Modifier.fillMaxWidth())
        TextField(value = matricula, onValueChange = { matricula = it }, label = { Text("Matricula") }, modifier = Modifier.fillMaxWidth())
        TextField(value = marca, onValueChange = { marca = it }, label = { Text("Marca") }, modifier = Modifier.fillMaxWidth())
        TextField(value = modelo, onValueChange = { modelo = it }, label = { Text("Modelo") }, modifier = Modifier.fillMaxWidth())
        TextField(value = tipo, onValueChange = { tipo = it }, label = { Text("Tipo de vehiculo") }, modifier = Modifier.fillMaxWidth())
        TextField(value = anyo, onValueChange = { anyo = it }, label = { Text("Año de fabricacion") }, modifier = Modifier.fillMaxWidth())
        TextField(value = km, onValueChange = { km = it }, label = { Text("Kilometros") }, modifier = Modifier.fillMaxWidth())
        TextField(value = clienteId, onValueChange = { clienteId = it }, label = { Text("DNI del cliente") }, modifier = Modifier.fillMaxWidth())

        Button(onClick = {
            mensaje = viewModel.agregarVehiculo(id, matricula, marca, modelo, tipo,
                anyo.toIntOrNull() ?: 0, km.toIntOrNull() ?: 0, clienteId)
            if (!mensaje.startsWith("Error")) {
                id = ""; matricula = ""; marca = ""; modelo = ""
                tipo = ""; anyo = ""; km = ""; clienteId = ""
            }
        }) { Text("Añadir") }

        if (mensaje.isNotEmpty()) Text(mensaje)

        Spacer(Modifier.height(16.dp))
        Text("Vehiculos registrados:", style = MaterialTheme.typography.h6)
        viewModel.vehiculos.forEach { Text("${it.id} - ${it.descripcion()} | ${it.kilometros} km") }
    }
}