package com.example.planificadordeestudio

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ListaActivity : AppCompatActivity() {

    // La lista ahora se llena con lo que hay en Firestore
    private val evaluaciones = mutableListOf<Evaluacion>()

    private lateinit var adaptador: EvaluacionAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // El RecyclerView arma una fila por cada evaluación usando el adaptador
        val rvEvaluaciones = findViewById<RecyclerView>(R.id.rvEvaluaciones)
        rvEvaluaciones.layoutManager = LinearLayoutManager(this)
        adaptador = EvaluacionAdapter(evaluaciones)
        rvEvaluaciones.adapter = adaptador
    }

    // Al volver de otra pantalla se leen de nuevo las evaluaciones (por si se agregó, eliminó o completó algo)
    override fun onResume() {
        super.onResume()
        cargarEvaluaciones()
    }

    // Lee usuarios/{uid}/evaluaciones ordenado por ramo
    private fun cargarEvaluaciones()
    {
        val uid = FirebaseAuth.getInstance().currentUser?.uid
        if (uid == null)
        {
            Toast.makeText(this, "No hay sesión iniciada", Toast.LENGTH_SHORT).show()
            return
        }

        FirebaseFirestore.getInstance()
            .collection("usuarios").document(uid)
            .collection("evaluaciones")
            .orderBy("ramo")
            .get()
            .addOnSuccessListener { resultado ->
                evaluaciones.clear()
                for (doc in resultado.documents)
                {
                    evaluaciones.add(Evaluacion.desdeDocumento(doc))
                }
                adaptador.notifyDataSetChanged()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error al leer: ${e.message}", Toast.LENGTH_LONG).show()
            }
    }

    fun btnIrAgregarOnClick(view: View)
    {
        val intent = Intent(this, AgregarActivity::class.java)
        startActivity(intent)
    }

    fun btnIrIaOnClick(view: View)
    {
        val intent = Intent(this, IaActivity::class.java)
        startActivity(intent)
    }

    // X: cierra la sesión en Firebase, vuelve al Login y cierra la Lista
    fun btnCerrarSesionOnClick(view: View)
    {
        FirebaseAuth.getInstance().signOut()
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}
