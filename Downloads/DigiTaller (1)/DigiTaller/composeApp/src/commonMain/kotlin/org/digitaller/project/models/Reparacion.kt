package org.digitaller.project.models

/**
 * Representa una reparación que ha sido realizada a un vehiculo
 * Hereda de servicio y añade los datos específicos de una avería
 */
class Reparacion(
    id: String,
    vehiculoId: String,
    clienteId: String,
    fechaInicio: String,
    val averia: String,
    val piezasSustituidas: MutableList<String> = mutableListOf(),
    var costoPiezas: Double = 0.0,
    var costoManoDeObra: Double = 0.0,
    val garantiaDias: Int = 365,
    val kilometrosEntrada: Int
) : Servicio(id, vehiculoId, clienteId, fechaInicio, tipo = TipoServicio.REPARACION) {

    override fun descripcion(): String {
        return "Reparacion: " + averia
    }

    override fun calcularCosto(): Double {
        return costoPiezas + costoManoDeObra
    }

    fun agregarPieza(pieza: String) {
        piezasSustituidas.add(pieza)
    }

    fun eliminarPieza(pieza: String) {
        piezasSustituidas.remove(pieza)
    }
}