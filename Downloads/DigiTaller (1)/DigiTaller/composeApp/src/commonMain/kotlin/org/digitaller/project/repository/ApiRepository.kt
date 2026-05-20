package org.digitaller.project.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.digitaller.project.dto.*
import org.digitaller.project.models.*
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL
import org.json.JSONArray
import org.json.JSONObject

/**
 * ApiRepository és la implementació remota del patró Repository.
 *
 * S'encarrega de:
 * - Fer peticions HTTP a l'API REST.
 * - Convertir les respostes JSON a objectes Kotlin.
 * - Retornar les dades al ViewModel.
 *
 * La UI no sap que les dades venen d'una API.
 * El ViewModel tampoc coneix els detalls HTTP.
 *
 * Flux: UI → ViewModel → ApiRepository → API REST → MongoDB
 *
 * @param baseUrl URL base de l'API REST. Per defecte apunta a l'emulador Android.
 */
class ApiRepository(
    private val baseUrl: String = "http://10.0.2.2:3000"
) {

    // ─────────────────────────────────────────────
    // CLIENTS
    // ─────────────────────────────────────────────

    /**
     * Obté tots els clients des de l'API REST.
     *
     * @return Llista de [Cliente] o llista buida si hi ha error.
     */
    suspend fun findAllClientes(): List<Cliente> = withContext(Dispatchers.IO) {
        try {
            val json = get("$baseUrl/clientes")
            val array = JSONArray(json)
            List(array.length()) { i ->
                val obj = array.getJSONObject(i)
                Cliente(
                    id = obj.getString("id"),
                    nombre = obj.getString("nombre"),
                    apellidos = obj.getString("apellidos"),
                    telefono = obj.optString("telefono", ""),
                    email = obj.optString("email", ""),
                    direccion = obj.optString("direccion", ""),
                    fechaRegistro = obj.optString("fechaRegistro", "")
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    /**
     * Envia un nou client a l'API REST per guardar-lo a MongoDB.
     *
     * @param cliente El client a guardar.
     * @return true si s'ha creat correctament, false si hi ha hagut error.
     */
    suspend fun saveCliente(cliente: Cliente): Boolean = withContext(Dispatchers.IO) {
        try {
            val body = JSONObject().apply {
                put("id", cliente.id)
                put("nombre", cliente.nombre)
                put("apellidos", cliente.apellidos)
                put("telefono", cliente.telefono)
                put("email", cliente.email)
                put("direccion", cliente.direccion)
                put("fechaRegistro", cliente.fechaRegistro)
            }.toString()
            val code = post("$baseUrl/clientes", body)
            code == 201
        } catch (e: Exception) {
            false
        }
    }

    // ─────────────────────────────────────────────
    // VEHICLES
    // ─────────────────────────────────────────────

    /**
     * Obté tots els vehicles des de l'API REST.
     *
     * @return Llista de [Vehiculo] o llista buida si hi ha error.
     */
    suspend fun findAllVehiculos(): List<Vehiculo> = withContext(Dispatchers.IO) {
        try {
            val json = get("$baseUrl/vehiculos")
            val array = JSONArray(json)
            List(array.length()) { i ->
                val obj = array.getJSONObject(i)
                Vehiculo(
                    id = obj.getString("id"),
                    matricula = obj.getString("matricula"),
                    marca = obj.getString("marca"),
                    modelo = obj.getString("modelo"),
                    tipoVehiculo = obj.optString("tipoVehiculo", ""),
                    anyoFabricacion = obj.optInt("anyoFabricacion", 0),
                    kilometros = obj.optInt("kilometros", 0),
                    clienteId = obj.optString("clienteId", "")
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    /**
     * Envia un nou vehicle a l'API REST per guardar-lo a MongoDB.
     *
     * @param vehiculo El vehicle a guardar.
     * @return true si s'ha creat correctament, false si hi ha hagut error.
     */
    suspend fun saveVehiculo(vehiculo: Vehiculo): Boolean = withContext(Dispatchers.IO) {
        try {
            val body = JSONObject().apply {
                put("id", vehiculo.id)
                put("matricula", vehiculo.matricula)
                put("marca", vehiculo.marca)
                put("modelo", vehiculo.modelo)
                put("tipoVehiculo", vehiculo.tipoVehiculo)
                put("anyoFabricacion", vehiculo.anyoFabricacion)
                put("kilometros", vehiculo.kilometros)
                put("clienteId", vehiculo.clienteId)
            }.toString()
            val code = post("$baseUrl/vehiculos", body)
            code == 201
        } catch (e: Exception) {
            false
        }
    }

    // ─────────────────────────────────────────────
    // REPARACIONS
    // ─────────────────────────────────────────────

    /**
     * Obté totes les reparacions des de l'API REST.
     *
     * @return Llista de [Reparacion] o llista buida si hi ha error.
     */
    suspend fun findAllReparaciones(): List<Reparacion> = withContext(Dispatchers.IO) {
        try {
            val json = get("$baseUrl/reparaciones")
            val array = JSONArray(json)
            List(array.length()) { i ->
                val obj = array.getJSONObject(i)
                Reparacion(
                    id = obj.getString("id"),
                    vehiculoId = obj.getString("vehiculoId"),
                    clienteId = obj.optString("clienteId", ""),
                    fechaInicio = obj.optString("fechaInicio", ""),
                    averia = obj.getString("averia"),
                    costoPiezas = obj.optDouble("costoPiezas", 0.0),
                    costoManoDeObra = obj.optDouble("costoManoDeObra", 0.0),
                    kilometrosEntrada = obj.optInt("kilometrosEntrada", 0)
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    /**
     * Envia una nova reparació a l'API REST per guardar-la a MongoDB.
     *
     * @param reparacion La reparació a guardar.
     * @return true si s'ha creat correctament, false si hi ha hagut error.
     */
    suspend fun saveReparacion(reparacion: Reparacion): Boolean = withContext(Dispatchers.IO) {
        try {
            val body = JSONObject().apply {
                put("id", reparacion.id)
                put("vehiculoId", reparacion.vehiculoId)
                put("clienteId", reparacion.clienteId)
                put("fechaInicio", reparacion.fechaInicio)
                put("averia", reparacion.averia)
                put("costoPiezas", reparacion.costoPiezas)
                put("costoManoDeObra", reparacion.costoManoDeObra)
                put("kilometrosEntrada", reparacion.kilometrosEntrada)
            }.toString()
            val code = post("$baseUrl/reparaciones", body)
            code == 201
        } catch (e: Exception) {
            false
        }
    }

    // ─────────────────────────────────────────────
    // MANTENIMENTS
    // ─────────────────────────────────────────────

    /**
     * Obté tots els manteniments des de l'API REST.
     *
     * @return Llista de [Mantenimiento] o llista buida si hi ha error.
     */
    suspend fun findAllMantenimientos(): List<Mantenimiento> = withContext(Dispatchers.IO) {
        try {
            val json = get("$baseUrl/mantenimientos")
            val array = JSONArray(json)
            List(array.length()) { i ->
                val obj = array.getJSONObject(i)
                val tipoStr = obj.optString("tipoMantenimiento", "ACEITE")
                val tipo = try {
                    TipoMantenimiento.valueOf(tipoStr)
                } catch (e: Exception) {
                    TipoMantenimiento.ACEITE
                }
                Mantenimiento(
                    id = obj.getString("id"),
                    vehiculoId = obj.getString("vehiculoId"),
                    clienteId = obj.optString("clienteId", ""),
                    fechaInicio = obj.optString("fechaInicio", ""),
                    tipoMantenimiento = tipo,
                    kilometrosVehiculo = obj.optInt("kilometrosVehiculo", 0),
                    intervaloKm = obj.optInt("intervaloKm", 0),
                    productoUtilizado = obj.optString("productoUtilizado", ""),
                    costoProducto = obj.optDouble("costoProducto", 0.0)
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    /**
     * Envia un nou manteniment a l'API REST per guardar-lo a MongoDB.
     *
     * @param mantenimiento El manteniment a guardar.
     * @return true si s'ha creat correctament, false si hi ha hagut error.
     */
    suspend fun saveMantenimiento(mantenimiento: Mantenimiento): Boolean = withContext(Dispatchers.IO) {
        try {
            val body = JSONObject().apply {
                put("id", mantenimiento.id)
                put("vehiculoId", mantenimiento.vehiculoId)
                put("clienteId", mantenimiento.clienteId)
                put("fechaInicio", mantenimiento.fechaInicio)
                put("tipoMantenimiento", mantenimiento.tipoMantenimiento.name)
                put("kilometrosVehiculo", mantenimiento.kilometrosVehiculo)
                put("intervaloKm", mantenimiento.intervaloKm)
                put("productoUtilizado", mantenimiento.productoUtilizado)
                put("costoProducto", mantenimiento.costoProducto)
            }.toString()
            val code = post("$baseUrl/mantenimientos", body)
            code == 201
        } catch (e: Exception) {
            false
        }
    }

    // ─────────────────────────────────────────────
    // HELPERS HTTP privats
    // ─────────────────────────────────────────────

    /**
     * Fa una petició HTTP GET i retorna el cos de la resposta com a String.
     *
     * @param url URL de l'endpoint.
     * @return Cos de la resposta JSON.
     */
    private fun get(url: String): String {
        val connection = URL(url).openConnection() as HttpURLConnection
        connection.requestMethod = "GET"
        connection.connectTimeout = 5000
        connection.readTimeout = 5000
        return connection.inputStream.bufferedReader().use { it.readText() }
    }

    /**
     * Fa una petició HTTP POST amb un cos JSON i retorna el codi de resposta.
     *
     * @param url URL de l'endpoint.
     * @param body Cos JSON en format String.
     * @return Codi de resposta HTTP (per exemple 201 si s'ha creat correctament).
     */
    private fun post(url: String, body: String): Int {
        val connection = URL(url).openConnection() as HttpURLConnection
        connection.requestMethod = "POST"
        connection.setRequestProperty("Content-Type", "application/json")
        connection.doOutput = true
        connection.connectTimeout = 5000
        connection.readTimeout = 5000
        OutputStreamWriter(connection.outputStream).use { it.write(body) }
        return connection.responseCode
    }
}