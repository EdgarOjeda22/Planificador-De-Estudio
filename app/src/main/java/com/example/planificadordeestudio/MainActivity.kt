package com.example.planificadordeestudio

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
    }

    // Botón "Ingresar" (android:onClick="ingresar"): abre la Lista y cierra el Login
    fun ingresar(view: View) {
        startActivity(Intent(this, ListaActivity::class.java))
        finish()
    }

    // Texto "Regístrate" (android:onClick="irARegistro"): abre el Registro
    fun irARegistro(view: View) {
        startActivity(Intent(this, RegistroActivity::class.java))
    }
}
