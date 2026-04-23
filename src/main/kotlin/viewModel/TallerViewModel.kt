package viewModel

import androidx.compose.runtime.mutableStateListOf
import exceptions.MatriculaInvalida
import models.*
import persistence.TallerStorage

class TallerViewModel {

    val clientes = mutableStateListOf<Cliente>()
    val vehiculos = mutableStateListOf<Vehiculo>()
    val servicios = mutableStateListOf<Servicio>()

    init {
        val datos = TallerStorage.cargarJSON()
        clientes.addAll(datos.first)
        vehiculos.addAll(datos.second)
        servicios.addAll(datos.third)
    }
    fun guardar() {
        TallerStorage.guardarJSON(clientes, vehiculos, servicios)
    }

    fun agregarCliente(
        id: String,
        nombre: String,
        apellidos: String,
        telefono: String,
        email: String,
        direccion: String,
        fechaRegistro: String
    ): String {
        if (clientes.find { it.id == id } != null) {
            return "Error: ya existe un cliente con ese DNI."
        }
        clientes.add(Cliente(id, nombre, apellidos, telefono, email, direccion, fechaRegistro))
        guardar()
        return "Cliente añadido correctamente!"
    }

    fun agregarVehiculo(
        id: String,
        matricula: String,
        marca: String,
        modelo: String,
        tipoVehiculo: String,
        anyoFabricacion: Int,
        kilometros: Int,
        clienteId: String
    ): String {
        if (vehiculos.find { it.id == id } != null) {
            return "Error: ya existe un vehiculo con ese ID."
        }
        try {
            val v = Vehiculo(id, matricula, marca, modelo, tipoVehiculo, anyoFabricacion, kilometros, clienteId)
            v.validarMatricula(matricula)
            vehiculos.add(v)
            guardar()
            return "Vehiculo añadido correctamente!"
        } catch (e: MatriculaInvalida) {
            return "Error: ${e.message}"
        }
    }

    fun agregarReparacion(
        id: String,
        vehiculoId: String,
        clienteId: String,
        fechaInicio: String,
        averia: String,
        costoPiezas: Double,
        costoManoDeObra: Double,
        kilometrosEntrada: Int
    ): String {
        if (vehiculos.find { it.id == vehiculoId } == null) {
            return "Error: no existe el vehiculo con ese ID."
        }
        servicios.add(Reparacion(id, vehiculoId, clienteId, fechaInicio, averia,
            costoPiezas = costoPiezas, costoManoDeObra = costoManoDeObra, kilometrosEntrada = kilometrosEntrada))
        guardar()
        return "Reparacion creada correctamente!"
    }

    fun agregarMantenimiento(
        id: String,
        vehiculoId: String,
        clienteId: String,
        fechaInicio: String,
        tipoMantenimiento: TipoMantenimiento,
        kilometrosVehiculo: Int,
        intervaloKm: Int,
        productoUtilizado: String,
        costoProducto: Double
    ): String {
        if (vehiculos.find { it.id == vehiculoId } == null) {
            return "Error: no existe el vehiculo con ese ID."
        }
        servicios.add(Mantenimiento(id, vehiculoId, clienteId, fechaInicio, tipoMantenimiento,
            kilometrosVehiculo, intervaloKm, productoUtilizado, costoProducto))
        guardar()
        return "Mantenimiento creado correctamente!"
    }
}