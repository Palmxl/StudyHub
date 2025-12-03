package com.sinwifi.studyhub

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.card.MaterialCardView

class DashBoardActivity : AppCompatActivity() {

    private lateinit var cardCamera: MaterialCardView
    private lateinit var cardNuevaTarea: MaterialCardView
    private lateinit var cardCrearQuiz: MaterialCardView
    private lateinit var cardEstadisticas: MaterialCardView

    // Nuevas tarjetas
    private lateinit var cardVerApuntes: MaterialCardView
    private lateinit var cardEscanearApuntes: MaterialCardView
    private lateinit var cardDetallesTareas: MaterialCardView
    private lateinit var cardLugaresEstudio: MaterialCardView // Nueva tarjeta

    private val CAMERA_REQUEST_CODE = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dash_board)

        // Referencias
        cardVerApuntes = findViewById(R.id.cardVerapuntes) // Escanear apunte
        cardNuevaTarea = findViewById(R.id.cardNewTask)
        cardCrearQuiz = findViewById(R.id.cardCreateQuiz)
        cardEstadisticas = findViewById(R.id.cardStats)
        cardLugaresEstudio = findViewById(R.id.cardStudyPlaces)

        // Click listeners
        cardVerApuntes.setOnClickListener {
            startActivity(Intent(this, VerApuntesActivity::class.java))
        }

        cardNuevaTarea.setOnClickListener {
            startActivity(Intent(this, NuevaTareaActivity::class.java))
        }

        cardCrearQuiz.setOnClickListener {
            startActivity(Intent(this, CrearQuizActivity::class.java))
        }

        cardEstadisticas.setOnClickListener {
            startActivity(Intent(this, EstadisticasActivity::class.java))
        }

        cardLugaresEstudio.setOnClickListener {
            startActivity(Intent(this, Mapa::class.java))
        }
    }


    private fun checkCameraPermissionAndOpen() {
        val permission = Manifest.permission.CAMERA
        if (ContextCompat.checkSelfPermission(this, permission) == PackageManager.PERMISSION_GRANTED) {
            openCamera()
        } else {
            requestPermissions(arrayOf(permission), CAMERA_REQUEST_CODE)
        }
    }

    private fun openCamera() {
        val capture = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        if (capture.resolveActivity(packageManager) != null) {
            startActivity(capture)
            return
        }

        val cameraApp = Intent(MediaStore.INTENT_ACTION_STILL_IMAGE_CAMERA)
        if (cameraApp.resolveActivity(packageManager) != null) {
            startActivity(cameraApp)
        } else {
            Toast.makeText(this, "No hay aplicación de cámara disponible", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == CAMERA_REQUEST_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openCamera()
            } else {
                Toast.makeText(this, "Permiso de cámara denegado", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
