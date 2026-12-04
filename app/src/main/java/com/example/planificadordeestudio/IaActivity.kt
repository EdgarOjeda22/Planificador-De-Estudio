package com.example.planificadordeestudio

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class IaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ia)
    }

    // X: cierra la IA y vuelve a la Lista
    fun cerrarIa(view: View) {
        finish()
    }
}
