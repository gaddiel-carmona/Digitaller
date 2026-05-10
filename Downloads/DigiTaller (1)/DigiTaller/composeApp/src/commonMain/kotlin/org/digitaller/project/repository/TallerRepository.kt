package org.digitaller.project.repository

import org.digitaller.project.models.*

/**
 * ESte es el repositorio de los datos del taller
 * y gestiona el almacenamiento de clientes, vehículos y servicios.
 */
class TallerRepository {

    private val clientes: MutableList<Cliente> = mutableListOf()
    private val vehiculos: MutableList<Vehiculo> = mutableListOf()
    private val servicios: MutableList<Servicio> = mutableListOf()
    /**
     * Aquí uarda un nuevo cliente en el repositorio
     * @param cliente cliente a guardar
     * @return true si se ha guardado correctamente, false si ya existía un cliente con el mismo id
     */
    fun saveCliente(cliente: Cliente): Boolean {
        if (clientes.find { it.id == cliente.id } != null) return false
        clientes.add(cliente)
        return true
    }

    /**
     * Aquí devuelve los clientes ya registrados
     *
     * @return la ista de [Cliente].
     */
    fun findAllClientes(): List<Cliente> = clientes

    /**
     * aqui podemos eliminar a un clinete por su id
     *
     * @param id ID del cliente al que queremos eliminar
     */
    fun deleteCliente(id: String) {
        clientes.removeIf { it.id == id }
    }

    /**
     * Aquí guarda un nuevo vehículo en el repositorio.
     *
     * @param vehiculo el vehiculo al que queremos guardar
     * @return true si se ha guardado correctamente, false si ya existía un vehículo con el mismo id
     */
    fun saveVehiculo(vehiculo: Vehiculo): Boolean {
        if (vehiculos.find { it.id == vehiculo.id } != null) return false
        vehiculos.add(vehiculo)
        return true
    }

    /**
     * Retorna todos los vehículos que ya hemos registrados
     *
     * @return la lista de [Vehiculo].
     */
    fun findAllVehiculos(): List<Vehiculo> = vehiculos

    /**
     * aqui elimina un vehículo por su id
     *
     * @param id ID del vehículo al que queremos eliminar
     */
    fun deleteVehiculo(id: String) {
        vehiculos.removeIf { it.id == id }
    }
    /**
     * Aquí lo que se guarda es el servicio en el repositorio
     *
     * @param servicio el servicio que vamos a guardar
     * @return true si se ha guardado correctamente, false si el vehículo q esta asociado no existe.
     */
    fun saveServicio(servicio: Servicio): Boolean {
        if (vehiculos.find { it.id == servicio.vehiculoId } == null) return false
        servicios.add(servicio)
        return true
    }

    /**
     * devuelve los vehiculos que están asociados
     *
     * @return La lista de [Servicio].
     */
    fun findAllServicios(): List<Servicio> = servicios

    /**
     * Elimina un servicio por su id
     *
     * @param id ID del servicio que queremos eliminar
     */
    fun deleteServicio(id: String) {
        servicios.removeIf { it.id == id }
    }
}