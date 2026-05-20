package org.digitaller.project.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.digitaller.project.models.Reparacion
import org.digitaller.project.viewmodel.TallerViewModel

@Composable
fun ReparacionesScreen(viewModel: TallerViewModel, onBack: () -> Unit) {

    var id by remember { mutableStateOf("") }
    var vehiculoId by remember { mutableStateOf("") }
    var clienteId by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }
    var averia by remember { mutableStateOf("") }
    var costoPiezas by remember { mutableStateOf("") }
    var costoMano by remember { mutableStateOf("") }
    var km by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(onClick = onBack) { Text("← Tornar") }
        Text("Crear reparació", style = MaterialTheme.typography.h6)

        TextField(value = id, onValueChange = { id = it }, label = { Text("ID (ex: r001)") }, modifier = Modifier.fillMaxWidth())
        TextField(value = vehiculoId, onValueChange = { vehiculoId = it }, label = { Text("ID del vehicle") }, modifier = Modifier.fillMaxWidth())
        TextField(value = clienteId, onValueChange = { clienteId = it }, label = { Text("DNI del client") }, modifier = Modifier.fillMaxWidth())
        TextField(value = fecha, onValueChange = { fecha = it }, label = { Text("Data inici (yyyy-mm-dd)") }, modifier = Modifier.fillMaxWidth())
        TextField(value = averia, onValueChange = { averia = it }, label = { Text("Descripció de l'averia") }, modifier = Modifier.fillMaxWidth())
        TextField(value = costoPiezas, onValueChange = { costoPiezas = it }, label = { Text("Cost peces") }, modifier = Modifier.fillMaxWidth())
        TextField(value = costoMano, onValueChange = { costoMano = it }, label = { Text("Cost mà d'obra") }, modifier = Modifier.fillMaxWidth())
        TextField(value = km, onValueChange = { km = it }, label = { Text("Quilòmetres d'entrada") }, modifier = Modifier.fillMaxWidth())

        Button(onClick = {
            viewModel.agregarReparacion(
                id, vehiculoId, clienteId, fecha, averia,
                costoPiezas.toDoubleOrNull() ?: 0.0,
                costoMano.toDoubleOrNull() ?: 0.0,
                km.toIntOrNull() ?: 0
            ) { resultat ->
                mensaje = resultat
                if (!resultat.startsWith("Error")) {
                    id = ""; vehiculoId = ""; clienteId = ""; fecha = ""
                    averia = ""; costoPiezas = ""; costoMano = ""; km = ""
                }
            }
        }) { Text("Crear") }

        if (mensaje.isNotEmpty()) Text(mensaje)

        Spacer(Modifier.height(16.dp))
        Text("Reparacions:", style = MaterialTheme.typography.h6)
        viewModel.servicios.filterIsInstance<Reparacion>().forEach {
            Text("${it.id} - ${it.averia} | ${it.calcularCosto()}€")
        }
    }
}