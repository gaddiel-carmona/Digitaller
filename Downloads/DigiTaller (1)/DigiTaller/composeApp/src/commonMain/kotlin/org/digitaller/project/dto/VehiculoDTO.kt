package org.digitaller.project.dto

data class VehiculoDTO(
    val id: String,
    val matricula: String,
    val marca: String,
    val modelo: String,
    val tipoVehiculo: String,
    val anyoFabricacion: Int,
    val kilometros: Int,
    val clienteId: String
)