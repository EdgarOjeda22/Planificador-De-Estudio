package com.example.planificadordeestudio

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth

class ListaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        // Datos de la lista (escritos en el código)
        val evaluaciones = mutableListOf(
            Evaluacion("Aplicaciones Móviles para IoT", "Prueba", "Lunes 07/12", 3),
            Evaluacion("Base de Datos", "Tarea", "Martes 08/12", 1),
            Evaluacion("Inglés Técnico", "Exposición", "Miércoles 09/12", 2),
            Evaluacion("Redes Inalámbricas", "Certamen", "Jueves 10/12", 0),
            Evaluacion("Programación Orientada a Objetos", "Examen", "Viernes 11/12", 4),
            Evaluacion("Ciberseguridad", "Prueba", "Lunes 14/12", 1)
        )

        // El RecyclerView arma una fila por cada evaluación usando el adaptador
        val rvEvaluaciones = findViewById<RecyclerView>(R.id.rvEvaluaciones)
        rvEvaluaciones.layoutManager = LinearLayoutManager(this)
        rvEvaluaciones.adapter = EvaluacionAdapter(evaluaciones)
    }

    // Botón "+": abre la pantalla Agregar
    fun irAAgregar(view: View) {
        startActivity(Intent(this, AgregarActivity::class.java))
    }

    // Estrella: abre la pantalla de la IA
    fun irAIa(view: View) {
        startActivity(Intent(this, IaActivity::class.java))
    }

    // X: cierra la sesión en Firebase, vuelve al Login y cierra la Lista
    fun cerrarSesion(view: View) {
        FirebaseAuth.getInstance().signOut()
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
