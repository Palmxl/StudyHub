package com.sinwifi.studyhub

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class EscanearApunteActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_escanear_apunte)
        title = "Escanear Apunte"
    }
}