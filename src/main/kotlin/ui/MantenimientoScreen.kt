package ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import models.TipoMantenimiento
import viewModel.TallerViewModel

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

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {

        Button(onClick = onBack) { Text("← Volver") }

        Text("Crear mantenimiento", style = MaterialTheme.typography.h6)

        TextField(value = id, onValueChange = { id = it }, label = { Text("ID (ej: m001)") })
        TextField(value = vehiculoId, onValueChange = { vehiculoId = it }, label = { Text("ID del vehiculo") })
        TextField(value = clienteId, onValueChange = { clienteId = it }, label = { Text("DNI del cliente") })
        TextField(value = fecha, onValueChange = { fecha = it }, label = { Text("Fecha inicio (yyyy-mm-dd)") })
        TextField(value = tipo, onValueChange = { tipo = it }, label = { Text("Tipo (ACEITE, NEUMATICOS, FRENOS, FILTROS, CORREA)") })
        TextField(value = km, onValueChange = { km = it }, label = { Text("Kilometros del vehiculo") })
        TextField(value = intervalo, onValueChange = { intervalo = it }, label = { Text("Intervalo de km") })
        TextField(value = producto, onValueChange = { producto = it }, label = { Text("Producto utilizado") })
        TextField(value = costo, onValueChange = { costo = it }, label = { Text("Costo del producto") })

        Button(onClick = {
            val tipoMantenimiento = try {
                TipoMantenimiento.valueOf(tipo.uppercase())
            } catch (e: Exception) {
                null
            }
            if (tipoMantenimiento == null) {
                mensaje = "Error: tipo de mantenimiento no valido."
            } else {
                mensaje = viewModel.agregarMantenimiento(id, vehiculoId, clienteId, fecha, tipoMantenimiento,
                    km.toIntOrNull() ?: 0, intervalo.toIntOrNull() ?: 0, producto, costo.toDoubleOrNull() ?: 0.0)
                if (!mensaje.startsWith("Error")) {
                    id = ""; vehiculoId = ""; clienteId = ""; fecha = ""
                    tipo = "ACEITE"; km = ""; intervalo = ""; producto = ""; costo = ""
                }
            }
        }) { Text("Crear") }

        if (mensaje.isNotEmpty()) Text(mensaje)

        Spacer(Modifier.height(16.dp))

        Text("Mantenimientos:", style = MaterialTheme.typography.h6)
        viewModel.servicios.filterIsInstance<models.Mantenimiento>().forEach {
            Text("${it.id} - ${it.tipoMantenimiento.name} | ${it.calcularCosto()}€")
        }
    }
}