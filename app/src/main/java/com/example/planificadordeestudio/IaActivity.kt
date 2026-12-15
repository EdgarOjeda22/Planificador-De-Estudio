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
import androidx.lifecycle.lifecycleScope
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch

class IaActivity : AppCompatActivity() {

    // Modelo de Gemini (Firebase AI Logic), el nombre viene de strings.xml
    private val modelo by lazy {
        Firebase.ai(backend = GenerativeBackend.googleAI())
            .generativeModel(getString(R.string.ia_modelo))
    }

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

        val uid = FirebaseAuth.getInstance().currentUser?.uid
        if (uid == null)
        {
            txtRespuesta.text = getString(R.string.ia_sin_sesion)
            return
        }

        // Se lee la opción elegida en el RadioGroup
        val rbElegido = findViewById<RadioButton>(rgTipoAyuda.checkedRadioButtonId)
        val opcion = rbElegido.text.toString()

        txtRespuesta.text = getString(R.string.ia_pensando)

        // Primero se leen las evaluaciones del usuario desde Firestore
        FirebaseFirestore.getInstance()
            .collection("usuarios").document(uid)
            .collection("evaluaciones")
            .orderBy("ramo")
            .get()
            .addOnCompleteListener { task ->
                // Si la lectura falló se avisa y no se sigue
                if (!task.isSuccessful)
                {
                    txtRespuesta.text = getString(R.string.ia_error) + ": " + task.exception?.message
                    return@addOnCompleteListener
                }

                // Si no hay evaluaciones no se llama a Gemini
                val documentos = task.result.documents
                if (documentos.isEmpty())
                {
                    txtRespuesta.text = getString(R.string.ia_sin_registros)
                    return@addOnCompleteListener
                }

                // Se arma un texto con las evaluaciones para dárselo a la IA
                var listaTexto = ""
                for (doc in documentos)
                {
                    val eva = Evaluacion.desdeDocumento(doc)
                    val estado = if (eva.completada) "completada" else "pendiente"
                    listaTexto += "- ${eva.ramo} (${eva.tipo}, ${eva.fecha}, " +
                            "${eva.horasEstudiadas} h estudiadas, $estado)\n"
                }

                // La instrucción está en strings.xml: %1$s = la petición, %2$s = los registros
                val prompt = getString(R.string.ia_instruccion, "$opcion sobre: $pregunta", listaTexto)

                // Se llama a Gemini dentro de una corrutina
                lifecycleScope.launch {
                    try {
                        val respuesta = modelo.generateContent(prompt)
                        txtRespuesta.text = respuesta.text ?: getString(R.string.ia_error)
                    } catch (e: Exception)
                    {
                        txtRespuesta.text = getString(R.string.ia_error) + ": " + e.message
                    }
                }
            }
    }
}
