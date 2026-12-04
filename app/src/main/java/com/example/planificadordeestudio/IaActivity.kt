package com.example.planificadordeestudio

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class IaActivity : AppCompatActivity() {

    // Componentes de la pantalla
    lateinit var edtPreguntaIa: EditText
    lateinit var rgTipoAyuda: RadioGroup
    lateinit var txtRespuestaIa: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ia)

        edtPreguntaIa = findViewById(R.id.edtPreguntaIa)
        rgTipoAyuda = findViewById(R.id.rgTipoAyuda)
        txtRespuestaIa = findViewById(R.id.txtRespuestaIa)
    }

    // Botón "Preguntar a la IA": no pregunta con el campo vacío
    fun preguntar(view: View) {
        val pregunta = edtPreguntaIa.text.toString().trim()

        if (pregunta.isEmpty()) {
            edtPreguntaIa.error = "Escribe tu pregunta o el tema"
            edtPreguntaIa.requestFocus()
            return
        }

        // Se lee la opción elegida en el RadioGroup
        val opcion = findViewById<RadioButton>(rgTipoAyuda.checkedRadioButtonId).text.toString()

        // Respuesta de ejemplo (la IA real se conecta en la unidad 3)
        txtRespuestaIa.text = "$opcion sobre \"$pregunta\": repasa los conceptos principales, " +
                "haz un esquema y practica con 3 preguntas de prueba."
    }

    // X: cierra la IA y vuelve a la Lista
    fun cerrarIa(view: View) {
        finish()
    }
}
