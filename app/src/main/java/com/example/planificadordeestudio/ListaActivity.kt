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
