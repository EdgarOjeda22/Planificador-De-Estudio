package com.example.planificadordeestudio

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class RegistroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)
    }

    // Cierra Registro y vuelve al Login
    fun txtVolverLoginOnClick(view: View) {
        finish()
    }
}
