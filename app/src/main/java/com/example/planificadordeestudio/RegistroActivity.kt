package com.example.planificadordeestudio

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import androidx.appcompat.app.AppCompatActivity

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
    }

    // Cierra Registro y vuelve al Login
    fun txtVolverLoginOnClick(view: View) {
        finish()
    }
}
