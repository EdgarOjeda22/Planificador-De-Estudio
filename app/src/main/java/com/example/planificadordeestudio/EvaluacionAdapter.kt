package com.example.planificadordeestudio

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

// El adaptador recibe la lista y arma una fila (item_evaluacion) por cada evaluación
class EvaluacionAdapter(private val evaluaciones: List<Evaluacion>) :
    RecyclerView.Adapter<EvaluacionAdapter.FilaViewHolder>()
{
    // El ViewHolder guarda los componentes de una fila
    class FilaViewHolder(view: View) : RecyclerView.ViewHolder(view)
    {
        val txtRamo: TextView = view.findViewById(R.id.txtRamo)
        val txtTipoFecha: TextView = view.findViewById(R.id.txtTipoFecha)
        val txtHoras: TextView = view.findViewById(R.id.txtHoras)
        val txtEstado: TextView = view.findViewById(R.id.txtEstado)
        val btnSumarHora: Button = view.findViewById(R.id.btnSumarHora)
        val btnRestarHora: Button = view.findViewById(R.id.btnRestarHora)
    }

    // Crea la vista de una fila a partir del XML
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FilaViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_evaluacion, parent, false)
        return FilaViewHolder(view)
    }

    // Cantidad de filas
    override fun getItemCount(): Int {
        return evaluaciones.size
    }

    // Llena la fila con los datos de la evaluación en esa posición
    override fun onBindViewHolder(holder: FilaViewHolder, position: Int) {
        val evaluacion = evaluaciones[position]
        holder.txtRamo.text = evaluacion.ramo
        holder.txtTipoFecha.text = "${evaluacion.tipo} · ${evaluacion.fecha}"
        holder.txtHoras.text = "Horas estudiadas: ${evaluacion.horasEstudiadas}"

        // Si está completada se muestra el aviso; si no, el texto queda oculto
        if (evaluacion.completada)
        {
            holder.txtEstado.text = "✔ Completada"
            holder.txtEstado.visibility = View.VISIBLE
        } else
        {
            holder.txtEstado.visibility = View.GONE
        }

        // Botón +1 h: suma una hora y la guarda en Firestore
        holder.btnSumarHora.setOnClickListener {
            guardarHoras(holder, evaluacion, evaluacion.horasEstudiadas + 1)
        }

        // Botón -1 h: resta una hora (sin bajar de 0) y la guarda en Firestore
        holder.btnRestarHora.setOnClickListener {
            if (evaluacion.horasEstudiadas > 0)
            {
                guardarHoras(holder, evaluacion, evaluacion.horasEstudiadas - 1)
            }
        }

        // Tocar la fila completa: abre el Detalle mandando el id del documento
        holder.itemView.setOnClickListener {
            val contexto = holder.itemView.context
            val intent = Intent(contexto, DetalleActivity::class.java)
            intent.putExtra("id", evaluacion.id)
            contexto.startActivity(intent)
        }
    }

    // Guarda las horas nuevas con update() y, si sale bien, actualiza el número en pantalla
    private fun guardarHoras(holder: FilaViewHolder, evaluacion: Evaluacion, nuevasHoras: Long)
    {
        val contexto = holder.itemView.context
        val uid = FirebaseAuth.getInstance().currentUser?.uid
        if (uid == null)
        {
            Toast.makeText(contexto, "No hay sesión iniciada", Toast.LENGTH_SHORT).show()
            return
        }

        FirebaseFirestore.getInstance()
            .collection("usuarios").document(uid)
            .collection("evaluaciones").document(evaluacion.id)
            .update("horas_estudiadas", nuevasHoras)
            .addOnSuccessListener {
                evaluacion.horasEstudiadas = nuevasHoras
                holder.txtHoras.text = "Horas estudiadas: ${evaluacion.horasEstudiadas}"
            }
            .addOnFailureListener { e ->
                Toast.makeText(contexto, "Error al guardar: ${e.message}", Toast.LENGTH_LONG).show()
            }
    }
}
