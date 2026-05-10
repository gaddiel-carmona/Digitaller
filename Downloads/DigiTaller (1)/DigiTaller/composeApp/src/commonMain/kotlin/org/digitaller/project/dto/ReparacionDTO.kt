package org.digitaller.project.dto

data class ReparacionDTO(
    val id: String,
    val vehiculoId: String,
    val clienteId: String,
    val fechaInicio: String,
    val averia: String,
    val costoPiezas: Double,
    val costoManoDeObra: Double,
    val kilometrosEntrada: Int
)