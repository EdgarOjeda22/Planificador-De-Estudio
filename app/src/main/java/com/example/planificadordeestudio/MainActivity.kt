package com.example.planificadordeestudio

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
    }

    // Lee lo que el usuario escribió en el Login
    fun btnIngresarOnClick(view: View) {
        val edtCorreo = findViewById<EditText>(R.id.edtCorreo)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val btnIngresar = findViewById<Button>(R.id.btnIngresar)

        val correo = edtCorreo.text.toString().trim() // trim quita espacios al inicio y final
        val clave = edtPassword.text.toString()       // la clave se lee tal cual
    }

    // Abre Registro. Login queda detrás para poder volver
    fun btnIrRegistroOnClick(view: View) {
        val intent = Intent(this, RegistroActivity::class.java)
        startActivity(intent)
    }
}
