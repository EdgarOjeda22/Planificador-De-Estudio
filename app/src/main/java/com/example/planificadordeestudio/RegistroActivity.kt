package com.example.planificadordeestudio

import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthUserCollisionException

class RegistroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registro)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun txtVolverLoginOnClick(view: View)
    {
        finish()
    }

    fun btnRegistrarOnClick(view: View)
    {
        //region Variables
        val edtNombre = findViewById<EditText>(R.id.edtNombre)
        val edtCorreo = findViewById<EditText>(R.id.edtCorreoRegistro)
        val edtPassword = findViewById<EditText>(R.id.edtPasswordRegistro)
        val edtConfirmar = findViewById<EditText>(R.id.edtConfirmarPassword)
        val rgModalidad = findViewById<RadioGroup>(R.id.rgModalidad)
        val chkTerminos = findViewById<CheckBox>(R.id.chkTerminos)
        val rbElegido = findViewById<RadioButton>(rgModalidad.checkedRadioButtonId)

        val nombre = edtNombre.text.toString().trim()
        val correo = edtCorreo.text.toString().trim()
        val clave = edtPassword.text.toString()
        val confirmar = edtConfirmar.text.toString()
        val modalidad = rbElegido.text.toString()
        //endregion

        //region Validaciones
        if (nombre.isEmpty())
        {
            edtNombre.error = "Ingresa tu nombre"
            edtNombre.requestFocus()
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches())
        {
            edtCorreo.error = "Ingresa un correo válido"
            edtCorreo.requestFocus()
            return
        }
        if (clave.length < 6 || clave.length > 10)
        {
            edtPassword.error = "La clave debe tener entre 6 y 10 caracteres"
            edtPassword.requestFocus()
            return
        }
        if (clave != confirmar)
        {
            edtConfirmar.error = "Las claves no coinciden"
            edtConfirmar.requestFocus()
            return
        }
        if (!chkTerminos.isChecked)
        {
            Toast.makeText(this, "Debes aceptar los términos y condiciones", Toast.LENGTH_LONG).show()
            return
        }
        //endregion

        // Recién con todo validado se crea la cuenta en Firebase
        val auth = FirebaseAuth.getInstance()
        auth.createUserWithEmailAndPassword(correo, clave)
            .addOnCompleteListener(this) { entregado ->
                if (entregado.isSuccessful)
                {
                    Toast.makeText(this, "Cuenta creada $nombre, modalidad $modalidad", Toast.LENGTH_LONG).show()
                    // Firebase deja la sesión abierta al crear la cuenta: se cierra para ingresar en el Login
                    auth.signOut()
                    finish()
                } else if (entregado.exception is FirebaseAuthUserCollisionException)
                {
                    // El correo ya tiene una cuenta: se avisa en el campo correo
                    edtCorreo.error = "Este correo ya tiene una cuenta asociada"
                    edtCorreo.requestFocus()
                } else
                {
                    Toast.makeText(this, "No se pudo crear la cuenta: ${entregado.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
    }
}
