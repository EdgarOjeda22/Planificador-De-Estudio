package com.example.planificadordeestudio

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Recordar sesión: Firebase guarda al usuario aunque se cierre la app
        if (FirebaseAuth.getInstance().currentUser != null) {
            startActivity(Intent(this, ListaActivity::class.java))
            finish()
            return // no se carga el Login
        }

        setContentView(R.layout.activity_login)
    }

    // Lee lo que el usuario escribió en el Login
    fun btnIngresarOnClick(view: View) {
        val edtCorreo = findViewById<EditText>(R.id.edtCorreo)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val btnIngresar = findViewById<Button>(R.id.btnIngresar)

        val correo = edtCorreo.text.toString().trim() // trim quita espacios al inicio y final
        val clave = edtPassword.text.toString()       // la clave se lee tal cual

        // Si algo está mal: marca el campo, le pone el cursor y return corta la función
        if (correo.isEmpty()) {
            edtCorreo.error = "Ingresa tu correo"
            edtCorreo.requestFocus()
            return
        }
        // Patterns revisa que tenga formato de correo (algo@dominio.cl)
        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            edtCorreo.error = "El correo no es válido"
            edtCorreo.requestFocus()
            return
        }
        if (clave.length < 6) {
            edtPassword.error = "La contraseña debe tener al menos 6 caracteres"
            edtPassword.requestFocus()
            return
        }

        // Pide a Firebase iniciar sesión. La respuesta llega después, en el listener
        FirebaseAuth.getInstance().signInWithEmailAndPassword(correo, clave)
            .addOnCompleteListener(this) { tarea ->
                if (tarea.isSuccessful) {
                    Toast.makeText(this, "Bienvenido, $correo", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, ListaActivity::class.java))
                    finish() // cierra Login: con "atrás" no se vuelve a él
                } else {
                    // Clave incorrecta, cuenta inexistente o sin internet: se queda en Login
                    Toast.makeText(this, "No se pudo ingresar. Revisa tu correo, contraseña y conexión", Toast.LENGTH_LONG).show()
                }
            }
    }

    // Abre Registro. Login queda detrás para poder volver
    fun btnIrRegistroOnClick(view: View) {
        val intent = Intent(this, RegistroActivity::class.java)
        startActivity(intent)
    }
}
