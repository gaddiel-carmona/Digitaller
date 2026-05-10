package org.digitaller.project.models

/**
 * Es la clase abstracta de los servicios que tiene el taller
 * defina la estrucuutra entre amntenimiento y reparacion
 */
abstract class Servicio(
    val id: String,
    val vehiculoId: String,
    val clienteId: String,
    val fechaInicio: String,
    var fechaFin: String? = null,
    var estado: EstadoServicio = EstadoServicio.PENDIENTE,
    val observaciones: String = "",
    val tipo: TipoServicio  // nuevo campo

) {
    abstract fun descripcion(): String
    abstract fun calcularCosto(): Double

    fun estaActivo(): Boolean {
        return estado == EstadoServicio.EN_CURSO
    }

    fun finalizar(fecha: String) {
        fechaFin = fecha
        estado = EstadoServicio.FINALIZADO
    }
}