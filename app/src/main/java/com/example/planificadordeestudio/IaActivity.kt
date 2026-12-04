package com.example.planificadordeestudio

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class IaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ia)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun btnCerrarIaOnClick(view: View)
    {
        finish()
    }

    fun btnPreguntarIaOnClick(view: View)
    {
        val edtPregunta = findViewById<EditText>(R.id.edtPreguntaIa)
        val rgTipoAyuda = findViewById<RadioGroup>(R.id.rgTipoAyuda)
        val txtRespuesta = findViewById<TextView>(R.id.txtRespuestaIa)
        val pregunta = edtPregunta.text.toString().trim()

        if (pregunta.isEmpty())
        {
            edtPregunta.error = "Escribe tu pregunta o el tema"
            edtPregunta.requestFocus()
            return
        }

        // Se lee la opción elegida en el RadioGroup
        val rbElegido = findViewById<RadioButton>(rgTipoAyuda.checkedRadioButtonId)
        val opcion = rbElegido.text.toString()

        // Respuesta de ejemplo (la IA real se conecta en la unidad 3)
        txtRespuesta.text = "$opcion sobre: $pregunta"
    }
}
