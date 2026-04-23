package models
import exceptions.DniInvalido

class Cliente(
    val id: String,
    var nombre: String,
    var apellidos: String,
    var telefono: String,
    var email: String,
    var direccion: String,
    val fechaRegistro: String
) {
    fun nombreCompleto(): String {
        return nombre + " " + apellidos
    }

    fun mostrarInfo(): String {
        return "Cliente: " + nombreCompleto() + " | Tel: " + telefono
    }
    fun validarDni(id: String): Boolean {
        val regex = "\\d{8}[ABCDEFGHIJKLMNOPQRSTUVWXYZ]{1}]".toRegex()
        if (!regex.matches(input = id)) {
            throw DniInvalido(messege = "DNI Invalido")
        }
        return true
    }



}