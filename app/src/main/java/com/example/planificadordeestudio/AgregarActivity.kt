package com.example.planificadordeestudio

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class AgregarActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar)
    }

    // Botón "Volver": cierra Agregar y regresa a la Lista
    fun volver(view: View) {
        finish()
    }
}
