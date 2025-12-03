package com.sinwifi.studyhub

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val btnRegisterSubmit = findViewById<Button>(R.id.btnRegister)

        btnRegisterSubmit.setOnClickListener {
            // Aquí guardariamos los datos en la BD
            // Por ahora, simplemente cierra la pantalla y regresa al login
            finish()
        }
    }
}
