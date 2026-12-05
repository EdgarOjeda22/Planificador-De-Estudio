package com.example.planificadordeestudio

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Si ya hay una sesión abierta, va directo a la Lista
        val auth = FirebaseAuth.getInstance()
        if (auth.currentUser != null) {
            val intent = Intent(this, ListaActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    fun btnIngresarOnClick(view: View)
    {
        //region Variables
        val edtCorreo = findViewById<EditText>(R.id.edtCorreo)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val correo = edtCorreo.text.toString().trim()
        val clave = edtPassword.text.toString()
        //endregion

        //region Validaciones
        if (correo.isEmpty())
        {
            edtCorreo.error = "Ingresa tu correo"
            edtCorreo.requestFocus()
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches())
        {
            edtCorreo.error = "El correo no tiene un formato válido"
            edtCorreo.requestFocus()
            return
        }
        if (clave.length < 6 || clave.length > 10)
        {
            edtPassword.error = "La clave debe tener entre 6 y 10 caracteres"
            edtPassword.requestFocus()
            return
        }
        //endregion

        // Con los campos válidos se revisa la cuenta en Firebase
        val auth = FirebaseAuth.getInstance()
        auth.signInWithEmailAndPassword(correo, clave)
            .addOnCompleteListener(this) { entregado ->
                if (entregado.isSuccessful)
                {
                    Toast.makeText(this, "Bienvenido/a $correo", Toast.LENGTH_LONG).show()
                    val intent = Intent(this, ListaActivity::class.java)
                    startActivity(intent)
                    finish()
                } else {
                    // Clave incorrecta o cuenta inexistente: se queda en el Login
                    Toast.makeText(this, "Correo o clave incorrectos", Toast.LENGTH_LONG).show()
                }
            }
    }

    fun txtIrRegistroOnClick(view: View)
    {
        val intent = Intent(this, RegistroActivity::class.java)
        startActivity(intent)
    }
}
