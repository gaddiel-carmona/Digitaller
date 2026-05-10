package org.digitaller.project.models

import org.digitaller.project.exceptions.DniInvalido

/**
 * representa un cliente del taller
 *
 * @property id DNI del cliente lo utilizo como el identificador único.
 * @property nombre es el nombre del cliente
 * @property apellidos los apellidos del cliente.
 * @property telefono el número de teléfono de contacto.
 * @property email el correo
 * @property direccion La direccion del cliente
 * @property fechaRegistro Y la fecha en la que se registró .
 */
class Cliente(
    val id: String,
    var nombre: String,
    var apellidos: String,
    var telefono: String,
    var email: String,
    var direccion: String,
    val fechaRegistro: String
) {
    /**
     * Devuelve el nombre completo del cliente
     *
     * @return es la cadena del nombre junto con los apellidos
     */
    fun nombreCompleto(): String {
        return nombre + " " + apellidos
    }

    /**
     * @return Devuelve el nombre completo y teléfono.
     */
    fun mostrarInfo(): String {
        return "Cliente: " + nombreCompleto() + " | Tel: " + telefono
    }

    /**
     * aquí valida el DNI
     *
     * @param id DNI a validar
     * @return true si el DNI es válido
     * @throws DniInvalido si el formato no es correcto
     */
    fun validarDni(id: String): Boolean {
        val regex = "\\d{8}[ABCDEFGHIJKLMNOPQRSTUVWXYZ]{1}".toRegex()
        if (!regex.matches(id)) {
            throw DniInvalido("DNI Invalido")
        }
        return true
    }
}