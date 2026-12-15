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
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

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

    // Valida el formulario y guarda la evaluación en Firestore con add()
    fun btnGuardarOnClick(view: View)
    {
        val edtRamo = findViewById<EditText>(R.id.edtRamo)
        val spnTipo = findViewById<Spinner>(R.id.spnTipo)
        val edtFecha = findViewById<EditText>(R.id.edtFecha)
        val edtHoras = findViewById<EditText>(R.id.edtHoras)

        val ramo = edtRamo.text.toString().trim()
        val tipo = spnTipo.selectedItem.toString()
        val fecha = edtFecha.text.toString().trim()
        val horasTexto = edtHoras.text.toString().trim()

        // Validaciones
        if (ramo.isEmpty())
        {
            edtRamo.error = "Escribe el ramo"
            edtRamo.requestFocus()
            return
        }
        if (fecha.isEmpty())
        {
            edtFecha.error = "Escribe la fecha"
            edtFecha.requestFocus()
            return
        }
        val horas = horasTexto.toLongOrNull()
        if (horas == null || horas < 0)
        {
            edtHoras.error = "Escribe las horas (0 o más)"
            edtHoras.requestFocus()
            return
        }

        val uid = FirebaseAuth.getInstance().currentUser?.uid
        if (uid == null)
        {
            Toast.makeText(this, "No hay sesión iniciada", Toast.LENGTH_SHORT).show()
            return
        }

        // Los datos que se guardan en el documento
        val evaluacion = hashMapOf(
            "ramo" to ramo,
            "tipo" to tipo,
            "fecha" to fecha,
            "horas_estudiadas" to horas,
            "completada" to false
        )

        FirebaseFirestore.getInstance()
            .collection("usuarios").document(uid)
            .collection("evaluaciones")
            .add(evaluacion)
            .addOnSuccessListener {
                Toast.makeText(this, "Evaluación guardada", Toast.LENGTH_SHORT).show()
                finish()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error al guardar: ${e.message}", Toast.LENGTH_LONG).show()
            }
    }

    fun btnVolverOnClick(view: View)
    {
        finish()
    }
}
