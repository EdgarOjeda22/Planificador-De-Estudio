package com.example.planificadordeestudio

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AgregarActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_agregar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun btnBuscarOnClick(view: View)
    {
        val edtBuscar = findViewById<EditText>(R.id.edtBuscar)
        val spnTipo = findViewById<Spinner>(R.id.spnTipo)
        val busqueda = edtBuscar.text.toString().trim()
        val tipo = spnTipo.selectedItem.toString()

        if (busqueda.isEmpty())
        {
            edtBuscar.error = "Escribe el ramo que quieres buscar"
            edtBuscar.requestFocus()
            return
        }

        Toast.makeText(this, "$tipo: $busqueda", Toast.LENGTH_SHORT).show()
    }

    fun btnVolverOnClick(view: View)
    {
        finish()
    }
}
