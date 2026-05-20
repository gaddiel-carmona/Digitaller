package org.digitaller.project.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import org.digitaller.project.exceptions.MatriculaInvalida
import org.digitaller.project.models.*
import org.digitaller.project.repository.ApiRepository

/**
 * TallerViewModel connecta la interfície d'usuari amb les dades remotes.
 *
 * En aquest commit (9), el ViewModel ja no utilitza TallerRepository (local),
 * sinó l'ApiRepository, que fa peticions HTTP a l'API REST.
 *
 * La UI no sap d'on venen les dades.
 * El ViewModel no sap com funciona l'API per dins.
 *
 * Flux: UI → ViewModel → ApiRepository → API REST → MongoDB
 */
class TallerViewModel : ViewModel() {

    /** Repository remot que es comunica amb l'API REST */
    private val repository = ApiRepository()

    /** Llista de clients observable per la UI */
    val clientes = mutableStateListOf<Cliente>()

    /** Llista de vehicles observable per la UI */
    val vehiculos = mutableStateListOf<Vehiculo>()

    /** Llista de serveis (reparacions i manteniments) observable per la UI */
    val servicios = mutableStateListOf<Servicio>()

    /** Indica si s'estan carregant dades (per mostrar un indicador a la UI) */
    var isLoading = androidx.compose.runtime.mutableStateOf(false)

    /**
     * En crear el ViewModel, es carreguen les dades de l'API de forma asíncrona.
     * Això evita bloquejar la interfície d'usuari mentre arriben les dades.
     */
    init {
        carregarDades()
    }

    /**
     * Carrega totes les dades de l'API REST de forma concurrent.
     * S'executa en una corrutina per no bloquejar la UI.
     */
    fun carregarDades() {
        viewModelScope.launch {
            isLoading.value = true
            val clientesRemots = repository.findAllClientes()
            val vehiculosRemots = repository.findAllVehiculos()
            val reparacionsRemotes = repository.findAllReparaciones()
            val mantenimentsRemots = repository.findAllMantenimientos()

            clientes.clear()
            clientes.addAll(clientesRemots)

            vehiculos.clear()
            vehiculos.addAll(vehiculosRemots)

            servicios.clear()
            servicios.addAll(reparacionsRemotes)
            servicios.addAll(mantenimentsRemots)

            isLoading.value = false
        }
    }

    /**
     * Afegeix un nou client a l'API REST.
     * S'executa de forma asíncrona per no bloquejar la UI.
     *
     * @return Missatge amb el resultat de l'operació.
     */
    fun agregarCliente(
        id: String,
        nombre: String,
        apellidos: String,
        telefono: String,
        email: String,
        direccion: String,
        fechaRegistro: String,
        onResult: (String) -> Unit
    ) {
        viewModelScope.launch {
            val ok = repository.saveCliente(
                Cliente(id, nombre, apellidos, telefono, email, direccion, fechaRegistro)
            )
            if (!ok) {
                onResult("Error: ja existeix un client amb aquest DNI o l'API no respon.")
            } else {
                clientes.clear()
                clientes.addAll(repository.findAllClientes())
                onResult("Client afegit correctament!")
            }
        }
    }

    /**
     * Afegeix un nou vehicle a l'API REST.
     * Valida la matrícula abans d'enviar-la.
     *
     * @return Missatge amb el resultat de l'operació.
     */
    fun agregarVehiculo(
        id: String,
        matricula: String,
        marca: String,
        modelo: String,
        tipoVehiculo: String,
        anyoFabricacion: Int,
        kilometros: Int,
        clienteId: String,
        onResult: (String) -> Unit
    ) {
        viewModelScope.launch {
            try {
                val v = Vehiculo(id, matricula, marca, modelo, tipoVehiculo, anyoFabricacion, kilometros, clienteId)
                v.validarMatricula(matricula)
                val ok = repository.saveVehiculo(v)
                if (!ok) {
                    onResult("Error: ja existeix un vehicle amb aquest ID o l'API no respon.")
                } else {
                    vehiculos.clear()
                    vehiculos.addAll(repository.findAllVehiculos())
                    onResult("Vehicle afegit correctament!")
                }
            } catch (e: MatriculaInvalida) {
                onResult("Error: ${e.message}")
            }
        }
    }

    /**
     * Crea una nova reparació a l'API REST.
     *
     * @return Missatge amb el resultat de l'operació.
     */
    fun agregarReparacion(
        id: String,
        vehiculoId: String,
        clienteId: String,
        fechaInicio: String,
        averia: String,
        costoPiezas: Double,
        costoManoDeObra: Double,
        kilometrosEntrada: Int,
        onResult: (String) -> Unit
    ) {
        viewModelScope.launch {
            val ok = repository.saveReparacion(
                Reparacion(
                    id, vehiculoId, clienteId, fechaInicio, averia,
                    costoPiezas = costoPiezas,
                    costoManoDeObra = costoManoDeObra,
                    kilometrosEntrada = kilometrosEntrada
                )
            )
            if (!ok) {
                onResult("Error: no s'ha pogut crear la reparació o l'API no respon.")
            } else {
                val reparaciones = repository.findAllReparaciones()
                val mantenimientos = servicios.filterIsInstance<Mantenimiento>()
                servicios.clear()
                servicios.addAll(reparaciones)
                servicios.addAll(mantenimientos)
                onResult("Reparació creada correctament!")
            }
        }
    }

    /**
     * Crea un nou manteniment a l'API REST.
     *
     * @return Missatge amb el resultat de l'operació.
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
        costoProducto: Double,
        onResult: (String) -> Unit
    ) {
        viewModelScope.launch {
            val ok = repository.saveMantenimiento(
                Mantenimiento(
                    id, vehiculoId, clienteId, fechaInicio, tipoMantenimiento,
                    kilometrosVehiculo, intervaloKm, productoUtilizado, costoProducto
                )
            )
            if (!ok) {
                onResult("Error: no s'ha pogut crear el manteniment o l'API no respon.")
            } else {
                val reparaciones = servicios.filterIsInstance<Reparacion>()
                val mantenimientos = repository.findAllMantenimientos()
                servicios.clear()
                servicios.addAll(reparaciones)
                servicios.addAll(mantenimientos)
                onResult("Manteniment creat correctament!")
            }
        }
    }
}
