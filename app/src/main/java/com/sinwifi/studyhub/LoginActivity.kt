package com.sinwifi.studyhub

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity


class LoginActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val btnLoginSubmit = findViewById<Button>(R.id.btnLogin)

        btnLoginSubmit.setOnClickListener {
            // Aquí podria ir las validaciones de usuario
            val intent = Intent(this, DashBoardActivity::class.java)
            startActivity(intent)
        }
    }
}
