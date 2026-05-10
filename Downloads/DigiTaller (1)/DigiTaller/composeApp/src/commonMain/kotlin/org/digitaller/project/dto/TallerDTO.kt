package org.digitaller.project.dto

data class TallerDTO(
    val clientes: List<ClienteDTO>,
    val vehiculos: List<VehiculoDTO>,
    val reparaciones: List<ReparacionDTO>,
    val mantenimientos: List<MantenimientoDTO>
)