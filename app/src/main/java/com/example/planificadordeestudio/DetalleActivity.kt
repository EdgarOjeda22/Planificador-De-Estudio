package com.example.planificadordeestudio

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        // Se reciben los datos enviados desde la Lista
        val ramo = intent.getStringExtra("ramo")
        val tipo = intent.getStringExtra("tipo")
        val fecha = intent.getStringExtra("fecha")
        val horas = intent.getIntExtra("horas", 0)

        // Se muestran en la pantalla
        findViewById<TextView>(R.id.txtDetalleTitulo).text = ramo
        findViewById<TextView>(R.id.txtDetalleMateria).text = "Tipo: $tipo"
        findViewById<TextView>(R.id.txtDetalleFecha).text = "Fecha: $fecha"
        findViewById<TextView>(R.id.txtDetalleNotas).text = "Horas estudiadas: $horas"
    }

    // "Marcar como completada": mensaje y vuelve a la Lista
    fun marcarCompletada(view: View) {
        Toast.makeText(this, "Evaluación completada", Toast.LENGTH_SHORT).show()
        finish()
    }

    // "Editar": abre la pantalla Agregar
    fun editar(view: View) {
        startActivity(Intent(this, AgregarActivity::class.java))
    }

    // "Eliminar": mensaje y vuelve a la Lista
    fun eliminar(view: View) {
        Toast.makeText(this, "Evaluación eliminada", Toast.LENGTH_SHORT).show()
        finish()
    }
}
