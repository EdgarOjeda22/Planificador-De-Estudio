package com.example.planificadordeestudio

import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthUserCollisionException

class RegistroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)
    }

    // Lee los datos del formulario de Registro
    fun btnRegistrarOnClick(view: View) {
        val edtNombre = findViewById<EditText>(R.id.edtNombre)
        val edtCorreo = findViewById<EditText>(R.id.edtCorreoRegistro)
        val edtPassword = findViewById<EditText>(R.id.edtPasswordRegistro)
        val edtConfirmar = findViewById<EditText>(R.id.edtConfirmarPassword)
        val rgModalidad = findViewById<RadioGroup>(R.id.rgModalidad)
        val chkTerminos = findViewById<CheckBox>(R.id.chkTerminos)
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)
        // RadioButton marcado dentro del grupo (Diurna o Vespertina)
        val rbElegido = findViewById<RadioButton>(rgModalidad.checkedRadioButtonId)

        val nombre = edtNombre.text.toString().trim()
        val correo = edtCorreo.text.toString().trim()
        val clave = edtPassword.text.toString()
        val repetirClave = edtConfirmar.text.toString()
        val modalidad = rbElegido.text.toString()

        // Cada error se muestra en su campo y return detiene el registro
        if (nombre.isEmpty()) {
            edtNombre.error = "Ingresa tu nombre"
            edtNombre.requestFocus()
            return
        }
        if (correo.isEmpty()) {
            edtCorreo.error = "Ingresa tu correo"
            edtCorreo.requestFocus()
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            edtCorreo.error = "El correo no es válido"
            edtCorreo.requestFocus()
            return
        }
        // Firebase exige mínimo 6 caracteres
        if (clave.length < 6) {
            edtPassword.error = "La contraseña debe tener al menos 6 caracteres"
            edtPassword.requestFocus()
            return
        }
        if (repetirClave != clave) {
            edtConfirmar.error = "Las contraseñas no coinciden"
            edtConfirmar.requestFocus()
            return
        }
        // El CheckBox no es un campo de texto, así que se avisa con un Toast
        if (!chkTerminos.isChecked) {
            Toast.makeText(this, "Debes aceptar los términos y condiciones", Toast.LENGTH_SHORT).show()
            return
        }

        // Crea la cuenta en Firebase. La respuesta llega después, en el listener
        val auth = FirebaseAuth.getInstance()
        auth.createUserWithEmailAndPassword(correo, clave)
            .addOnCompleteListener(this) { tarea ->
                if (tarea.isSuccessful) {
                    Toast.makeText(this, "Cuenta creada, $nombre. Modalidad: $modalidad", Toast.LENGTH_LONG).show()
                    auth.signOut() // Firebase inicia sesión solo al registrar: se cierra
                    finish()       // vuelve al Login
                } else if (tarea.exception is FirebaseAuthUserCollisionException) {
                    // El correo ya está registrado
                    edtCorreo.error = "Este correo ya tiene una cuenta"
                    edtCorreo.requestFocus()
                } else {
                    // Otro error, por ejemplo sin internet
                    Toast.makeText(this, "No se pudo crear la cuenta: ${tarea.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
    }

    // Cierra Registro y vuelve al Login
    fun txtVolverLoginOnClick(view: View) {
        finish()
    }
}
