package com.example.planificadordeestudio

// Modelo de una evaluación del planificador.
// horasEstudiadas es var porque el botón +1 de la fila la cambia.
data class Evaluacion(
    val ramo: String,
    val tipo: String,
    val fecha: String,
    var horasEstudiadas: Int
)
