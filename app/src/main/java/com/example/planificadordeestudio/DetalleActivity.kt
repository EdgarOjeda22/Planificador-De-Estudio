package com.example.planificadordeestudio

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetalleActivity : AppCompatActivity() {

    // Posición de la evaluación tocada en la lista
    private var posicion = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Se recibe la posición y se busca la evaluación en la lista
        posicion = intent.getIntExtra("posicion", -1)
        if (posicion < 0 || posicion >= ListaActivity.evaluaciones.size)
        {
            finish()
            return
        }
        val evaluacion = ListaActivity.evaluaciones[posicion]

        val txtRamo = findViewById<TextView>(R.id.txtDetalleTitulo)
        val txtTipo = findViewById<TextView>(R.id.txtDetalleMateria)
        val txtFecha = findViewById<TextView>(R.id.txtDetalleFecha)
        val txtHoras = findViewById<TextView>(R.id.txtDetalleNotas)
        val btnMarcar = findViewById<Button>(R.id.btnMarcarCompletada)

        txtRamo.text = evaluacion.ramo
        txtTipo.text = "Tipo: ${evaluacion.tipo}"
        txtFecha.text = "Fecha: ${evaluacion.fecha}"
        txtHoras.text = "Horas estudiadas: ${evaluacion.horasEstudiadas}"

        // Si ya está completada, el botón permite volver a dejarla pendiente
        if (evaluacion.completada)
        {
            btnMarcar.text = getString(R.string.btn_marcar_pendiente)
        }
    }

    fun btnMarcarCompletadaOnClick(view: View)
    {
        val evaluacion = ListaActivity.evaluaciones[posicion]
        evaluacion.completada = !evaluacion.completada
        if (evaluacion.completada)
        {
            Toast.makeText(this, "Evaluación completada", Toast.LENGTH_SHORT).show()
        } else
        {
            Toast.makeText(this, "Evaluación marcada como pendiente", Toast.LENGTH_SHORT).show()
        }
        finish()
    }

    fun btnEliminarOnClick(view: View)
    {
        ListaActivity.evaluaciones.removeAt(posicion)
        Toast.makeText(this, "Evaluación eliminada", Toast.LENGTH_SHORT).show()
        finish()
    }

    fun btnVolverOnClick(view: View)
    {
        finish()
    }
}
