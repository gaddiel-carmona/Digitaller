package ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import viewModel.TallerViewModel

@Composable
fun ClienteScreen(viewModel: TallerViewModel, onBack: () -> Unit) {

    var id by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {

        Button(onClick = onBack) { Text("← Volver") }

        Text("Añadir cliente", style = MaterialTheme.typography.h6)

        TextField(value = id, onValueChange = { id = it }, label = { Text("DNI") })
        TextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") })
        TextField(value = apellidos, onValueChange = { apellidos = it }, label = { Text("Apellidos") })
        TextField(value = telefono, onValueChange = { telefono = it }, label = { Text("Telefono") })
        TextField(value = email, onValueChange = { email = it }, label = { Text("Email") })
        TextField(value = direccion, onValueChange = { direccion = it }, label = { Text("Direccion") })
        TextField(value = fecha, onValueChange = { fecha = it }, label = { Text("Fecha registro (yyyy-mm-dd)") })

        Button(onClick = {
            mensaje = viewModel.agregarCliente(id, nombre, apellidos, telefono, email, direccion, fecha)
            if (!mensaje.startsWith("Error")) {
                id = ""; nombre = ""; apellidos = ""; telefono = ""
                email = ""; direccion = ""; fecha = ""
            }
        }) { Text("Añadir") }

        if (mensaje.isNotEmpty()) Text(mensaje)

        Spacer(Modifier.height(16.dp))

        Text("Clientes registrados:", style = MaterialTheme.typography.h6)
        viewModel.clientes.forEach { Text("${it.id} - ${it.nombreCompleto()} | ${it.telefono}") }
    }
}