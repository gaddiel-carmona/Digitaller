package persistence

import com.google.gson.GsonBuilder
import com.google.gson.Gson
import dto.*
import models.*
import java.io.File

object TallerStorage {

    private const val FILE_NAME = "taller.json"

    fun guardarJSON(
        clientes: MutableList<Cliente>,
        vehiculos: MutableList<Vehiculo>,
        servicios: MutableList<Servicio>
    ) {
        val gson = GsonBuilder().setPrettyPrinting().create()

        val clientesDTO = clientes.map {
            ClienteDTO(it.id, it.nombre, it.apellidos, it.telefono, it.email, it.direccion, it.fechaRegistro)
        }

        val vehiculosDTO = vehiculos.map {
            VehiculoDTO(it.id, it.matricula, it.marca, it.modelo, it.tipoVehiculo, it.anyoFabricacion, it.kilometros, it.clienteId)
        }

        val reparacionesDTO = servicios.filterIsInstance<Reparacion>().map {
            ReparacionDTO(it.id, it.vehiculoId, it.clienteId, it.fechaInicio, it.averia, it.costoPiezas, it.costoManoDeObra, it.kilometrosEntrada)
        }

        val mantenimientosDTO = servicios.filterIsInstance<Mantenimiento>().map {
            MantenimientoDTO(it.id, it.vehiculoId, it.clienteId, it.fechaInicio, it.tipoMantenimiento.name, it.kilometrosVehiculo, it.intervaloKm, it.productoUtilizado, it.costoProducto)
        }

        val dto = TallerDTO(clientesDTO, vehiculosDTO, reparacionesDTO, mantenimientosDTO)

        File(FILE_NAME).writeText(gson.toJson(dto))
    }

    fun cargarJSON(): Triple<MutableList<Cliente>, MutableList<Vehiculo>, MutableList<Servicio>> {
        val file = File(FILE_NAME)

        val clientes: MutableList<Cliente> = mutableListOf()
        val vehiculos: MutableList<Vehiculo> = mutableListOf()
        val servicios: MutableList<Servicio> = mutableListOf()

        if (!file.exists()) return Triple(clientes, vehiculos, servicios)

        try {
            val gson = Gson()
            val dto = gson.fromJson(file.readText(), TallerDTO::class.java)

            // cargar clientes
            dto.clientes.forEach {
                clientes.add(Cliente(it.id, it.nombre, it.apellidos, it.telefono, it.email, it.direccion, it.fechaRegistro))
            }

            // cargar vehiculos
            dto.vehiculos.forEach {
                vehiculos.add(Vehiculo(it.id, it.matricula, it.marca, it.modelo, it.tipoVehiculo, it.anyoFabricacion, it.kilometros, it.clienteId))
            }

            // cargar reparaciones
            dto.reparaciones.forEach {
                servicios.add(Reparacion(it.id, it.vehiculoId, it.clienteId, it.fechaInicio, it.averia,
                    costoPiezas = it.costoPiezas, costoManoDeObra = it.costoManoDeObra, kilometrosEntrada = it.kilometrosEntrada))
            }
            // cargar mantenimientos
            dto.mantenimientos.forEach {
                servicios.add(Mantenimiento(it.id, it.vehiculoId, it.clienteId, it.fechaInicio,
                    TipoMantenimiento.valueOf(it.tipoMantenimiento), it.kilometrosVehiculo,
                    it.intervaloKm, it.productoUtilizado, it.costoProducto))
            }

        } catch (e: Exception) {
            println("Error al cargar el fichero JSON: ${e.message}")
        }

        return Triple(clientes, vehiculos, servicios)
    }
}