package com.example.planificadordeestudio

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetalleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Se reciben los datos enviados desde la fila tocada
        val ramo = intent.getStringExtra("ramo")
        val tipo = intent.getStringExtra("tipo")
        val fecha = intent.getStringExtra("fecha")
        val horas = intent.getIntExtra("horas", 0)

        val txtRamo = findViewById<TextView>(R.id.txtDetalleTitulo)
        val txtTipo = findViewById<TextView>(R.id.txtDetalleMateria)
        val txtFecha = findViewById<TextView>(R.id.txtDetalleFecha)
        val txtHoras = findViewById<TextView>(R.id.txtDetalleNotas)

        txtRamo.text = ramo
        txtTipo.text = "Tipo: $tipo"
        txtFecha.text = "Fecha: $fecha"
        txtHoras.text = "Horas estudiadas: $horas"
    }

    fun btnMarcarCompletadaOnClick(view: View)
    {
        Toast.makeText(this, "Evaluación completada", Toast.LENGTH_SHORT).show()
        finish()
    }

    fun btnEliminarOnClick(view: View)
    {
        Toast.makeText(this, "Evaluación eliminada", Toast.LENGTH_SHORT).show()
        finish()
    }

    fun btnVolverOnClick(view: View)
    {
        finish()
    }
}
