package com.example.planificadordeestudio

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth

class ListaActivity : AppCompatActivity() {

    // La lista se guarda aquí para que el Detalle pueda eliminar o marcar una evaluación
    companion object {
        val evaluaciones = mutableListOf(
            Evaluacion("Aplicaciones Móviles para IoT", "Prueba", "Lunes 07/12", 3),
            Evaluacion("Base de Datos", "Tarea", "Martes 08/12", 1),
            Evaluacion("Inglés Técnico", "Exposición", "Miércoles 09/12", 2),
            Evaluacion("Redes Inalámbricas", "Certamen", "Jueves 10/12", 0),
            Evaluacion("Programación Orientada a Objetos", "Examen", "Viernes 11/12", 4),
            Evaluacion("Ciberseguridad", "Prueba", "Lunes 14/12", 1)
        )
    }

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

    // Al volver del Detalle se redibuja la lista (por si se eliminó o completó algo)
    override fun onResume() {
        super.onResume()
        adaptador.notifyDataSetChanged()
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
