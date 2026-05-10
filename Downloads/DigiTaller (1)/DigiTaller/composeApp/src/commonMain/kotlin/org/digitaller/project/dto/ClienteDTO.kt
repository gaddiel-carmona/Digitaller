package org.digitaller.project.dto

data class ClienteDTO(
    val id: String,
    val nombre: String,
    val apellidos: String,
    val telefono: String,
    val email: String,
    val direccion: String,
    val fechaRegistro: String
)