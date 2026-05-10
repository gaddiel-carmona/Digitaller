package org.digitaller.project.models

import org.digitaller.project.exceptions.MatriculaInvalida
/**
 * representa un vehículo registrado en el taller
 * Almacena los datos del vehículo y lo vincula a su  propietario
 */

class Vehiculo(
    val id: String,
    val matricula: String,
    var marca: String,
    var modelo: String,
    val tipoVehiculo: String,
    val anyoFabricacion: Int,
    var kilometros: Int,
    val clienteId: String
) {
    fun descripcion(): String {
        return marca + " " + modelo + " - " + matricula
    }

    fun actualizarKilometros(nuevosKm: Int) {
        kilometros = nuevosKm
    }

    fun mostrarInfo(): String {
        return "Vehiculo: " + descripcion() + " | " + kilometros + " km"
    }

    fun validarMatricula(matricula: String): Boolean {
        val regex = "\\d{4}[BCDFGHJKLMNPRSTVWXYZ]{3}".toRegex()
        if (!regex.matches(matricula)) {
            throw MatriculaInvalida("Matricula no valida")
        }
        return true
    }
}