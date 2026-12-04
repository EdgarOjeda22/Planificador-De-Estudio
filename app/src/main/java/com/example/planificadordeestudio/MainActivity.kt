package com.example.planificadordeestudio

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Campos del Login
    lateinit var edtCorreo: EditText
    lateinit var edtPassword: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        edtCorreo = findViewById(R.id.edtCorreo)
        edtPassword = findViewById(R.id.edtPassword)
    }

    // Botón "Ingresar": valida los campos antes de entrar
    fun ingresar(view: View) {
        val correo = edtCorreo.text.toString().trim()
        val clave = edtPassword.text.toString()

        if (correo.isEmpty()) {
            edtCorreo.error = "Ingresa tu correo"
            edtCorreo.requestFocus()
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            edtCorreo.error = "El correo no tiene un formato válido"
            edtCorreo.requestFocus()
            return
        }
        if (clave.length < 6) {
            edtPassword.error = "La clave debe tener al menos 6 caracteres"
            edtPassword.requestFocus()
            return
        }

        startActivity(Intent(this, ListaActivity::class.java))
        finish()
    }

    // Texto "Regístrate": abre el Registro
    fun irARegistro(view: View) {
        startActivity(Intent(this, RegistroActivity::class.java))
    }
}
