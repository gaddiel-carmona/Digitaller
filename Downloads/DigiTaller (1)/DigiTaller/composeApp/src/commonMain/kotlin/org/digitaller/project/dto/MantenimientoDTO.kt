package org.digitaller.project.dto

data class MantenimientoDTO(
    val id: String,
    val vehiculoId: String,
    val clienteId: String,
    val fechaInicio: String,
    val tipoMantenimiento: String,
    val kilometrosVehiculo: Int,
    val intervaloKm: Int,
    val productoUtilizado: String,
    val costoProducto: Double
)