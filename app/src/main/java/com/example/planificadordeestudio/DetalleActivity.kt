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
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.DocumentReference
import com.google.firebase.firestore.FirebaseFirestore

class DetalleActivity : AppCompatActivity() {

    // Referencia al documento de esta evaluación en Firestore
    private var referencia: DocumentReference? = null

    // La evaluación leída de Firestore (null mientras carga)
    private var evaluacion: Evaluacion? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Se recibe el id del documento por Intent
        val id = intent.getStringExtra("id")
        val uid = FirebaseAuth.getInstance().currentUser?.uid
        if (id.isNullOrEmpty() || uid == null)
        {
            finish()
            return
        }

        referencia = FirebaseFirestore.getInstance()
            .collection("usuarios").document(uid)
            .collection("evaluaciones").document(id)

        // Se lee el documento y se muestran sus datos
        referencia!!.get()
            .addOnSuccessListener { doc ->
                if (!doc.exists())
                {
                    Toast.makeText(this, "La evaluación ya no existe", Toast.LENGTH_SHORT).show()
                    finish()
                    return@addOnSuccessListener
                }
                evaluacion = Evaluacion.desdeDocumento(doc)
                mostrarEvaluacion()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error al leer: ${e.message}", Toast.LENGTH_LONG).show()
                finish()
            }
    }

    // Llena los textos de la pantalla con los datos de la evaluación
    private fun mostrarEvaluacion()
    {
        val eva = evaluacion ?: return

        val txtRamo = findViewById<TextView>(R.id.txtDetalleTitulo)
        val txtTipo = findViewById<TextView>(R.id.txtDetalleMateria)
        val txtFecha = findViewById<TextView>(R.id.txtDetalleFecha)
        val txtHoras = findViewById<TextView>(R.id.txtDetalleNotas)
        val btnMarcar = findViewById<Button>(R.id.btnMarcarCompletada)

        txtRamo.text = eva.ramo
        txtTipo.text = "Tipo: ${eva.tipo}"
        txtFecha.text = "Fecha: ${eva.fecha}"
        txtHoras.text = "Horas estudiadas: ${eva.horasEstudiadas}"

        // Si ya está completada, el botón permite volver a dejarla pendiente
        if (eva.completada)
        {
            btnMarcar.text = getString(R.string.btn_marcar_pendiente)
        } else
        {
            btnMarcar.text = getString(R.string.btn_marcar_completada)
        }
    }

    fun btnMarcarCompletadaOnClick(view: View)
    {
        val eva = evaluacion
        val ref = referencia
        // Si todavía no cargó, no se hace nada
        if (eva == null || ref == null) return

        val nuevoValor = !eva.completada
        ref.update("completada", nuevoValor)
            .addOnSuccessListener {
                if (nuevoValor)
                {
                    Toast.makeText(this, "Evaluación completada", Toast.LENGTH_SHORT).show()
                } else
                {
                    Toast.makeText(this, "Evaluación marcada como pendiente", Toast.LENGTH_SHORT).show()
                }
                finish()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error al guardar: ${e.message}", Toast.LENGTH_LONG).show()
            }
    }

    fun btnEliminarOnClick(view: View)
    {
        val ref = referencia ?: return

        ref.delete()
            .addOnSuccessListener {
                Toast.makeText(this, "Evaluación eliminada", Toast.LENGTH_SHORT).show()
                finish()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error al eliminar: ${e.message}", Toast.LENGTH_LONG).show()
            }
    }

    fun btnVolverOnClick(view: View)
    {
        finish()
    }
}
