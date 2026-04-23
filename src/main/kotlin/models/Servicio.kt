package models
//una clase abstracta sirve de base para las otras clases (la de mantenimiento y reparacion) porque como comparten cosas en comun y tambien tienen cosas diferentes, entonces en vez de repetir las similitudes, lo pone todas en servicio y reparacion y mantenimiento las heredan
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
    //obligan a que implementen esas funciones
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