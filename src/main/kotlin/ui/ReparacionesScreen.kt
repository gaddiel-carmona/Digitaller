package ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import viewModel.TallerViewModel

@Composable
fun ReparacionScreen(viewModel: TallerViewModel, onBack: () -> Unit) {

    var id by remember { mutableStateOf("") }
    var vehiculoId by remember { mutableStateOf("") }
    var clienteId by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }
    var averia by remember { mutableStateOf("") }
    var costoPiezas by remember { mutableStateOf("") }
    var costoMano by remember { mutableStateOf("") }
    var km by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {

        Button(onClick = onBack) { Text("← Volver") }

        Text("Crear reparacion", style = MaterialTheme.typography.h6)

        TextField(value = id, onValueChange = { id = it }, label = { Text("ID (ej: r001)") })
        TextField(value = vehiculoId, onValueChange = { vehiculoId = it }, label = { Text("ID del vehiculo") })
        TextField(value = clienteId, onValueChange = { clienteId = it }, label = { Text("DNI del cliente") })
        TextField(value = fecha, onValueChange = { fecha = it }, label = { Text("Fecha inicio (yyyy-mm-dd)") })
        TextField(value = averia, onValueChange = { averia = it }, label = { Text("Descripcion de la averia") })
        TextField(value = costoPiezas, onValueChange = { costoPiezas = it }, label = { Text("Costo piezas") })
        TextField(value = costoMano, onValueChange = { costoMano = it }, label = { Text("Costo mano de obra") })
        TextField(value = km, onValueChange = { km = it }, label = { Text("Kilometros de entrada") })

        Button(onClick = {
            mensaje = viewModel.agregarReparacion(id, vehiculoId, clienteId, fecha, averia,
                costoPiezas.toDoubleOrNull() ?: 0.0, costoMano.toDoubleOrNull() ?: 0.0, km.toIntOrNull() ?: 0)
            if (!mensaje.startsWith("Error")) {
                id = ""; vehiculoId = ""; clienteId = ""; fecha = ""
                averia = ""; costoPiezas = ""; costoMano = ""; km = ""
            }
        }) { Text("Crear") }

        if (mensaje.isNotEmpty()) Text(mensaje)

        Spacer(Modifier.height(16.dp))

        Text("Reparaciones:", style = MaterialTheme.typography.h6)
        viewModel.servicios.filterIsInstance<models.Reparacion>().forEach {
            Text("${it.id} - ${it.averia} | ${it.calcularCosto()}€")
        }
    }
}