package org.digitaller.project.viewmodel

import androidx.compose.runtime.mutableStateListOf
import org.digitaller.project.exceptions.MatriculaInvalida
import org.digitaller.project.models.*
import org.digitaller.project.repository.TallerRepository

/**
 * Esta clase es la que conecta la interfaz de usuario con los datos.
 * La UI no toca los datos directamente, sino que llama a las funciones
 * de aquí y este se encarga de comunicarse con el repositorio.
 */
class TallerViewModel {

    private val repository = TallerRepository()

    /** Lista de clientes que ve la UI, se actualiza sola cuando añadimos uno nuevo */
    val clientes = mutableStateListOf<Cliente>()

    /** Lista de vehículos que ve la UI y actualiza sola cuando añadimos uno nuevo. */
    val vehiculos = mutableStateListOf<Vehiculo>()

    /** Lista de servicios (reparaciones y mantenimientos) que ve la UI */
    val servicios = mutableStateListOf<Servicio>()

    /**
     * Cuando se crea el ViewModel cargamos los datos del repositorio
     * para que la UI los pueda mostrar desde el principio.
     */
    init {
        clientes.addAll(repository.findAllClientes())
        vehiculos.addAll(repository.findAllVehiculos())
        servicios.addAll(repository.findAllServicios())
    }

    /**
     * Añade un cliente nuevo, y antes comprueba que no exista ya uno
     * con el mismo DNI, y si existe, devuelve un mensaje de error
     *
     * @return Mensaje con el resultado de la operación.
     */
    fun agregarCliente(
        id: String,
        nombre: String,
        apellidos: String,
        telefono: String,
        email: String,
        direccion: String,
        fechaRegistro: String
    ): String {
        val ok = repository.saveCliente(
            Cliente(id, nombre, apellidos, telefono, email, direccion, fechaRegistro)
        )
        if (!ok) return "Error: ya existe un cliente con ese DNI."
        clientes.clear()
        clientes.addAll(repository.findAllClientes())
        return "Cliente añadido correctamente!"
    }

    /**
     * Añade un vehículo nuevo y primero valida que la matrícula tenga
     * el formato correcto
     * devuelve un mensaje de error.
     *
     * @return Mensaje con el resultado de la operación.
     */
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
        return try {
            val v = Vehiculo(id, matricula, marca, modelo, tipoVehiculo, anyoFabricacion, kilometros, clienteId)
            v.validarMatricula(matricula)
            val ok = repository.saveVehiculo(v)
            if (!ok) return "Error: ya existe un vehiculo con ese ID."
            vehiculos.clear()
            vehiculos.addAll(repository.findAllVehiculos())
            "Vehiculo añadido correctamente!"
        } catch (e: MatriculaInvalida) {
            "Error: ${e.message}"
        }
    }

    /**
     * Crea una reparación nueva para un vehículo y comprueba que el vehículo
     * exista antes de guardarla. si no existe, devuelve un mensaje de error.
     *
     * @return Mensaje con el resultado
     */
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
        val ok = repository.saveServicio(
            Reparacion(id, vehiculoId, clienteId, fechaInicio, averia,
                costoPiezas = costoPiezas, costoManoDeObra = costoManoDeObra,
                kilometrosEntrada = kilometrosEntrada)
        )
        if (!ok) return "Error: no existe el vehiculo con ese ID."
        servicios.clear()
        servicios.addAll(repository.findAllServicios())
        return "Reparacion creada correctamente!"
    }

    /**
     * Crea un mantenimiento nuevo para un vehículo y comprueba que el vehículo
     * exista antes de guardarlo. Si no existe, devuelve un mensaje de error
     *
     * @return Mensaje con el resultado
     */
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
        val ok = repository.saveServicio(
            Mantenimiento(id, vehiculoId, clienteId, fechaInicio, tipoMantenimiento,
                kilometrosVehiculo, intervaloKm, productoUtilizado, costoProducto)
        )
        if (!ok) return "Error: no existe el vehiculo con ese ID."
        servicios.clear()
        servicios.addAll(repository.findAllServicios())
        return "Mantenimiento creado correctamente!"
    }
}