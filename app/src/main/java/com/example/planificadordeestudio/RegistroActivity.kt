package com.example.planificadordeestudio

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class RegistroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)
    }

    // Botón "Registrarme": por ahora vuelve al Login
    fun registrar(view: View) {
        finish()
    }

    // Texto "¿Ya tienes cuenta? Ingresa": vuelve al Login cerrando el Registro
    fun volverAlLogin(view: View) {
        finish()
    }
}
