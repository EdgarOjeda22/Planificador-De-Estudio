package com.example.planificadordeestudio

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    // Campos del Login
    lateinit var edtCorreo: EditText
    lateinit var edtPassword: EditText

    // Conexión con Firebase Authentication
    lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        edtCorreo = findViewById(R.id.edtCorreo)
        edtPassword = findViewById(R.id.edtPassword)

        auth = FirebaseAuth.getInstance()

        // Si ya hay una sesión abierta, va directo a la Lista
        if (auth.currentUser != null) {
            startActivity(Intent(this, ListaActivity::class.java))
            finish()
        }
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

        // Con los campos válidos se revisa la cuenta en Firebase
        auth.signInWithEmailAndPassword(correo, clave)
            .addOnCompleteListener { tarea ->
                if (tarea.isSuccessful) {
                    Toast.makeText(this, "Bienvenido/a $correo", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, ListaActivity::class.java))
                    finish()
                } else {
                    // Clave incorrecta o cuenta inexistente: se queda en el Login
                    Toast.makeText(this, "Correo o clave incorrectos", Toast.LENGTH_LONG).show()
                }
            }
    }

    // Texto "Regístrate": abre el Registro
    fun irARegistro(view: View) {
        startActivity(Intent(this, RegistroActivity::class.java))
    }
}
