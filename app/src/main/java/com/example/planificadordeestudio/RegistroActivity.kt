package com.example.planificadordeestudio

import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthUserCollisionException

class RegistroActivity : AppCompatActivity() {

    // Campos del Registro
    lateinit var edtNombre: EditText
    lateinit var edtCorreo: EditText
    lateinit var edtPassword: EditText
    lateinit var edtConfirmar: EditText
    lateinit var rgModalidad: RadioGroup
    lateinit var chkTerminos: CheckBox

    // Conexión con Firebase Authentication
    lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        edtNombre = findViewById(R.id.edtNombre)
        edtCorreo = findViewById(R.id.edtCorreoRegistro)
        edtPassword = findViewById(R.id.edtPasswordRegistro)
        edtConfirmar = findViewById(R.id.edtConfirmarPassword)
        rgModalidad = findViewById(R.id.rgModalidad)
        chkTerminos = findViewById(R.id.chkTerminos)

        auth = FirebaseAuth.getInstance()
    }

    // Botón "Registrarme": valida un error a la vez
    fun registrar(view: View) {
        val nombre = edtNombre.text.toString().trim()
        val correo = edtCorreo.text.toString().trim()
        val clave = edtPassword.text.toString()
        val confirmar = edtConfirmar.text.toString()

        if (nombre.isEmpty()) {
            edtNombre.error = "Ingresa tu nombre"
            edtNombre.requestFocus()
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            edtCorreo.error = "Ingresa un correo válido"
            edtCorreo.requestFocus()
            return
        }
        if (clave.length < 6) {
            edtPassword.error = "La clave debe tener al menos 6 caracteres"
            edtPassword.requestFocus()
            return
        }
        if (clave != confirmar) {
            edtConfirmar.error = "Las claves no coinciden"
            edtConfirmar.requestFocus()
            return
        }
        if (!chkTerminos.isChecked) {
            Toast.makeText(this, "Debes aceptar los términos y condiciones", Toast.LENGTH_SHORT).show()
            return
        }

        // Se lee la opción elegida en el RadioGroup
        val modalidad = findViewById<RadioButton>(rgModalidad.checkedRadioButtonId).text.toString()

        // Recién con todo validado se crea la cuenta en Firebase
        auth.createUserWithEmailAndPassword(correo, clave)
            .addOnCompleteListener { tarea ->
                if (tarea.isSuccessful) {
                    Toast.makeText(this, "Cuenta creada: $nombre, modalidad $modalidad", Toast.LENGTH_LONG).show()
                    // Firebase deja la sesión abierta al crear la cuenta: se cierra para que ingrese en el Login
                    auth.signOut()
                    finish()
                } else if (tarea.exception is FirebaseAuthUserCollisionException) {
                    // El correo ya tiene una cuenta: se avisa en el campo correo
                    edtCorreo.error = "Este correo ya tiene una cuenta"
                    edtCorreo.requestFocus()
                } else {
                    Toast.makeText(this, "No se pudo crear la cuenta: ${tarea.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
    }

    // Texto "¿Ya tienes cuenta? Ingresa": vuelve al Login cerrando el Registro
    fun volverAlLogin(view: View) {
        finish()
    }
}
