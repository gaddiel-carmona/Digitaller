package models

// un enum es una lista fija de opciones que solo pueden tener valores conccretos, sin ellos tendríaq usar un string y podría poner cualqueier
enum class EstadoServicio {
    PENDIENTE,  //son constantes
    EN_CURSO,
    FINALIZADO,
    CANCELADO
}
