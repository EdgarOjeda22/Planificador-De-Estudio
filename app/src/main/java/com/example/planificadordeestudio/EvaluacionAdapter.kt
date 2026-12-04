package com.example.planificadordeestudio

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// El adaptador recibe la lista y arma una fila (item_evaluacion) por cada evaluación
class EvaluacionAdapter(private val evaluaciones: List<Evaluacion>) :
    RecyclerView.Adapter<EvaluacionAdapter.EvaluacionViewHolder>() {

    // El ViewHolder guarda los componentes de una fila
    class EvaluacionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtRamo: TextView = itemView.findViewById(R.id.txtRamo)
        val txtTipoFecha: TextView = itemView.findViewById(R.id.txtTipoFecha)
        val txtHoras: TextView = itemView.findViewById(R.id.txtHoras)
        val btnSumarHora: Button = itemView.findViewById(R.id.btnSumarHora)
    }

    // Crea la vista de una fila a partir del XML
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EvaluacionViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_evaluacion, parent, false)
        return EvaluacionViewHolder(vista)
    }

    // Llena la fila con los datos de la evaluación en esa posición
    override fun onBindViewHolder(holder: EvaluacionViewHolder, position: Int) {
        val evaluacion = evaluaciones[position]
        holder.txtRamo.text = evaluacion.ramo
        holder.txtTipoFecha.text = "${evaluacion.tipo} · ${evaluacion.fecha}"
        holder.txtHoras.text = "Horas estudiadas: ${evaluacion.horasEstudiadas}"

        // Botón +1 h: suma una hora solo a esta fila y la redibuja
        holder.btnSumarHora.setOnClickListener {
            evaluacion.horasEstudiadas++
            notifyItemChanged(holder.adapterPosition)
        }

        // Tocar la fila completa: abre el Detalle con todos sus datos
        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetalleActivity::class.java)
            intent.putExtra("ramo", evaluacion.ramo)
            intent.putExtra("tipo", evaluacion.tipo)
            intent.putExtra("fecha", evaluacion.fecha)
            intent.putExtra("horas", evaluacion.horasEstudiadas)
            holder.itemView.context.startActivity(intent)
        }
    }

    // Cantidad de filas
    override fun getItemCount(): Int = evaluaciones.size
}
