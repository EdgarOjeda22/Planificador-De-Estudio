package com.example.planificadordeestudio

import com.google.firebase.firestore.DocumentSnapshot

// Modelo de una evaluación del planificador.
// id es el id del documento en Firestore (usuarios/{uid}/evaluaciones/{id}).
// horasEstudiadas es var porque los botones +1 h y -1 h de la fila la cambian (Long como en Firestore).
// completada es var porque el Detalle la marca como completada o pendiente.
data class Evaluacion(
    val id: String,
    val ramo: String,
    val tipo: String,
    val fecha: String,
    var horasEstudiadas: Long,
    var completada: Boolean = false
) {
    companion object {
        // Convierte un documento de Firestore en una Evaluacion
        fun desdeDocumento(doc: DocumentSnapshot): Evaluacion {
            return Evaluacion(
                id = doc.id,
                ramo = doc.getString("ramo") ?: "",
                tipo = doc.getString("tipo") ?: "",
                fecha = doc.getString("fecha") ?: "",
                horasEstudiadas = doc.getLong("horas_estudiadas") ?: 0L,
                completada = doc.getBoolean("completada") ?: false
            )
        }
    }
}
