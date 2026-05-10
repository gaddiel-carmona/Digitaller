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
fun ClienteScreen(viewModel: TallerViewModel, onBack: () -> Unit) {

    var id by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(onClick = onBack) { Text("← Volver") }
        Text("Añadir cliente", style = MaterialTheme.typography.h6)

        TextField(value = id, onValueChange = { id = it }, label = { Text("DNI") }, modifier = Modifier.fillMaxWidth())
        TextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") }, modifier = Modifier.fillMaxWidth())
        TextField(value = apellidos, onValueChange = { apellidos = it }, label = { Text("Apellidos") }, modifier = Modifier.fillMaxWidth())
        TextField(value = telefono, onValueChange = { telefono = it }, label = { Text("Telefono") }, modifier = Modifier.fillMaxWidth())
        TextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
        TextField(value = direccion, onValueChange = { direccion = it }, label = { Text("Direccion") }, modifier = Modifier.fillMaxWidth())
        TextField(value = fecha, onValueChange = { fecha = it }, label = { Text("Fecha registro (yyyy-mm-dd)") }, modifier = Modifier.fillMaxWidth())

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