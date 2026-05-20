package org.digitaller.project.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.digitaller.project.models.Mantenimiento
import org.digitaller.project.models.TipoMantenimiento
import org.digitaller.project.viewmodel.TallerViewModel

@Composable
fun MantenimientoScreen(viewModel: TallerViewModel, onBack: () -> Unit) {

    var id by remember { mutableStateOf("") }
    var vehiculoId by remember { mutableStateOf("") }
    var clienteId by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf("ACEITE") }
    var km by remember { mutableStateOf("") }
    var intervalo by remember { mutableStateOf("") }
    var producto by remember { mutableStateOf("") }
    var costo by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(onClick = onBack) { Text("← Tornar") }
        Text("Crear manteniment", style = MaterialTheme.typography.h6)

        TextField(value = id, onValueChange = { id = it }, label = { Text("ID (ex: m001)") }, modifier = Modifier.fillMaxWidth())
        TextField(value = vehiculoId, onValueChange = { vehiculoId = it }, label = { Text("ID del vehicle") }, modifier = Modifier.fillMaxWidth())
        TextField(value = clienteId, onValueChange = { clienteId = it }, label = { Text("DNI del client") }, modifier = Modifier.fillMaxWidth())
        TextField(value = fecha, onValueChange = { fecha = it }, label = { Text("Data inici (yyyy-mm-dd)") }, modifier = Modifier.fillMaxWidth())
        TextField(value = tipo, onValueChange = { tipo = it }, label = { Text("Tipus (ACEITE, NEUMATICOS, FRENOS, FILTROS, CORREA)") }, modifier = Modifier.fillMaxWidth())
        TextField(value = km, onValueChange = { km = it }, label = { Text("Quilòmetres del vehicle") }, modifier = Modifier.fillMaxWidth())
        TextField(value = intervalo, onValueChange = { intervalo = it }, label = { Text("Interval de km") }, modifier = Modifier.fillMaxWidth())
        TextField(value = producto, onValueChange = { producto = it }, label = { Text("Producte utilitzat") }, modifier = Modifier.fillMaxWidth())
        TextField(value = costo, onValueChange = { costo = it }, label = { Text("Cost del producte") }, modifier = Modifier.fillMaxWidth())

        Button(onClick = {
            val tipoMantenimiento = try {
                TipoMantenimiento.valueOf(tipo.uppercase())
            } catch (e: Exception) { null }

            if (tipoMantenimiento == null) {
                mensaje = "Error: tipus de manteniment no vàlid."
            } else {
                viewModel.agregarMantenimiento(
                    id, vehiculoId, clienteId, fecha, tipoMantenimiento,
                    km.toIntOrNull() ?: 0, intervalo.toIntOrNull() ?: 0,
                    producto, costo.toDoubleOrNull() ?: 0.0
                ) { resultat ->
                    mensaje = resultat
                    if (!resultat.startsWith("Error")) {
                        id = ""; vehiculoId = ""; clienteId = ""; fecha = ""
                        tipo = "ACEITE"; km = ""; intervalo = ""; producto = ""; costo = ""
                    }
                }
            }
        }) { Text("Crear") }

        if (mensaje.isNotEmpty()) Text(mensaje)

        Spacer(Modifier.height(16.dp))
        Text("Manteniments:", style = MaterialTheme.typography.h6)
        viewModel.servicios.filterIsInstance<Mantenimiento>().forEach {
            Text("${it.id} - ${it.tipoMantenimiento.name} | ${it.calcularCosto()}€")
        }
    }
}