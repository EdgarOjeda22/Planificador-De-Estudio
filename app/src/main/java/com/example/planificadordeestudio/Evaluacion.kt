package com.example.planificadordeestudio

// Modelo de una evaluación del planificador.
// horasEstudiadas es var porque los botones +1 h y -1 h de la fila la cambian.
// completada es var porque el Detalle la marca como completada o pendiente.
data class Evaluacion(
    val ramo: String,
    val tipo: String,
    val fecha: String,
    var horasEstudiadas: Int,
    var completada: Boolean = false
)
