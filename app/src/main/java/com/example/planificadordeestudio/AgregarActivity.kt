package com.example.planificadordeestudio

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AgregarActivity : AppCompatActivity() {

    // Componentes de la pantalla
    lateinit var spnTipo: Spinner
    lateinit var edtBuscar: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar)

        // Se traen los componentes del XML
        spnTipo = findViewById(R.id.spnTipo)
        edtBuscar = findViewById(R.id.edtBuscar)
    }

    // Botón "Buscar": valida el campo y muestra la opción del Spinner y lo buscado
    fun buscar(view: View) {
        val tipo = spnTipo.selectedItem.toString()
        val buscado = edtBuscar.text.toString().trim()

        if (buscado.isEmpty()) {
            edtBuscar.error = "Escribe el ramo que quieres buscar"
            edtBuscar.requestFocus()
            return
        }

        Toast.makeText(this, "Buscando $tipo de $buscado", Toast.LENGTH_SHORT).show()
    }

    // Botón "Volver": cierra Agregar y regresa a la Lista
    fun volver(view: View) {
        finish()
    }
}
