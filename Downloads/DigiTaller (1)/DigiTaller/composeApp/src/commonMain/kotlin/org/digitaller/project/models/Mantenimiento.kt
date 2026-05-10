package org.digitaller.project.models
/**
 * la clase 'mantenimiento' representa un mantenimiento prevenctivo a unn coche
 * tambien hereda de servicio y gestiona los intervalos de mantenimiento por kilómetros
 */
class Mantenimiento(
    id: String,
    vehiculoId: String,
    clienteId: String,
    fechaInicio: String,
    val tipoMantenimiento: TipoMantenimiento,
    val kilometrosVehiculo: Int,
    val intervaloKm: Int,
    val productoUtilizado: String,
    val costoProducto: Double
) : Servicio(id, vehiculoId, clienteId, fechaInicio, tipo = TipoServicio.MANTENIMIENTO) {

    override fun descripcion(): String {
        return "Mantenimiento: " + tipoMantenimiento.name + " a " + kilometrosVehiculo + " km"
    }

    override fun calcularCosto(): Double {
        return costoProducto
    }

    fun proximoMantenimientoKm(): Int {
        return kilometrosVehiculo + intervaloKm
    }

    fun necesitaMantenimiento(kilometrosActuales: Int): Boolean {
        return kilometrosActuales >= proximoMantenimientoKm()
    }
}