package org.digitaller.project.repository

/**
 * esto es la interfaz del repositorio, aquí se puede ver lo que se ha guradado
 * tambien definimos las opreciones que hemos hecho aquí
 *
 * @param T es el tipo de entidad que gestiona el repositorio
 */
interface Repository<T> {
    fun save(item: T)
    fun findAll(): List<T>
    fun delete(id: String)
}