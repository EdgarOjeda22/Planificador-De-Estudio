package com.example.planificadordeestudio

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class ListaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)
    }

    // Tocar una fila: abre el Detalle con los datos de esa fila
    fun verDetalle(view: View) {
        val intent = Intent(this, DetalleActivity::class.java)
        when (view.id) {
            R.id.fila1 -> {
                intent.putExtra("ramo", "Modelamiento IoT")
                intent.putExtra("tipo", "Prueba")
                intent.putExtra("fecha", "Hoy 19:00")
                intent.putExtra("horas", 2)
            }
            R.id.fila2 -> {
                intent.putExtra("ramo", "Base de Datos")
                intent.putExtra("tipo", "Tarea")
                intent.putExtra("fecha", "Mañana 10:00")
                intent.putExtra("horas", 1)
            }
            R.id.fila3 -> {
                intent.putExtra("ramo", "Inglés Técnico")
                intent.putExtra("tipo", "Exposición")
                intent.putExtra("fecha", "Jueves 18:30")
                intent.putExtra("horas", 0)
            }
        }
        startActivity(intent)
    }

    // Botón "+": abre la pantalla Agregar
    fun irAAgregar(view: View) {
        startActivity(Intent(this, AgregarActivity::class.java))
    }

    // Estrella: abre la pantalla de la IA
    fun irAIa(view: View) {
        startActivity(Intent(this, IaActivity::class.java))
    }

    // X: vuelve al Login y cierra la Lista
    fun cerrarSesion(view: View) {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
