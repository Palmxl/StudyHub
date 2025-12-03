package com.sinwifi.studyhub

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class DetallesTareaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalles_tarea)
        title = "Detalle de la tarea"

        // Si quieres recibir datos (id, nombre) los leerías así:
        // val taskName = intent.getStringExtra("taskName")
        // findViewById<TextView>(R.id.tvDetalleNombre).text = taskName
    }
}