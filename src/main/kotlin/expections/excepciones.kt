package exceptions

//Con esta excepcion evitamos que pueda haber un cliente duplicado
class ClienteDuplicado(messege: String) : Exception(messege)
//En esta por si no encontramos el vehiculo(por si el vehiculo no está registrado )
class VehiculoNoEncontrado(messege: String) : Exception(messege)
//Aquí por si la matricula no tiene el formato adecuado
class MatriculaInvalida(messege: String) : Exception(messege)
//
class DniInvalido(messege: String) : Exception(messege)