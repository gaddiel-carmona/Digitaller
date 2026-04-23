package models

import exceptions.MatriculaInvalida

class Vehiculo(
    val id: String,
    val matricula: String,
    var marca: String,
    var modelo: String,
    val tipoVehiculo: String,
    val anyoFabricacion: Int,
    var kilometros: Int,
    val clienteId: String
) {
    fun descripcion(): String {
        return marca + " " + modelo + " - " + matricula
    }

    fun actualizarKilometros(nuevosKm: Int) {
        kilometros = nuevosKm
    }

    fun mostrarInfo(): String {
        return "Vehiculo: " + descripcion() + " | " + kilometros + " km"
    }
    //con está funcion podemos ver que se compruebe cuando la matricula que pongamos sea correcta, sino, saltará la excepcion
    fun validarMatricula(matricula:String): Boolean{
        val regex = "\\d{4}[BCDFGHJKLMNPRSTVWXYZ]{3}" .toRegex() //en esta regex he puesto que tiene que empezar por 4 digitos, y luego por 3 letras(en las que no pueden haber vocales)
        if (!regex.matches(matricula)){
            throw MatriculaInvalida("Matricula no valida")
        }
        return true
    }

}