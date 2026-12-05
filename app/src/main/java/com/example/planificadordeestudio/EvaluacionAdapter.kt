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

        // Botón +1 h: suma una hora solo a esta fila y muestra el número nuevo
        holder.btnSumarHora.setOnClickListener {
            evaluacion.horasEstudiadas = evaluacion.horasEstudiadas + 1
            holder.txtHoras.text = "Horas estudiadas: ${evaluacion.horasEstudiadas}"
        }

        // Botón -1 h: resta una hora, sin bajar de 0
        holder.btnRestarHora.setOnClickListener {
            if (evaluacion.horasEstudiadas > 0)
            {
                evaluacion.horasEstudiadas = evaluacion.horasEstudiadas - 1
                holder.txtHoras.text = "Horas estudiadas: ${evaluacion.horasEstudiadas}"
            }
        }

        // Tocar la fila completa: abre el Detalle indicando qué posición se tocó
        holder.itemView.setOnClickListener {
            val contexto = holder.itemView.context
            val intent = Intent(contexto, DetalleActivity::class.java)
            intent.putExtra("posicion", holder.adapterPosition)
            contexto.startActivity(intent)
        }
    }
}
