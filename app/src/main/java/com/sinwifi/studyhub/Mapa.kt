package com.sinwifi.studyhub

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import org.osmdroid.api.IMapController
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.Polyline
import org.osmdroid.views.overlay.mylocation.GpsMyLocationProvider
import org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay
import org.osmdroid.bonuspack.routing.OSRMRoadManager
import org.osmdroid.bonuspack.routing.Road
import org.osmdroid.bonuspack.routing.RoadManager

class Mapa : AppCompatActivity() {

    private lateinit var map: MapView
    private lateinit var controller: IMapController
    private lateinit var myLocationOverlay: MyLocationNewOverlay
    private var userLocation: GeoPoint? = null
    private var ruta: Polyline? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Configuration.getInstance().userAgentValue = packageName
        setContentView(R.layout.activity_mapa)

        map = findViewById(R.id.map)
        map.setTileSource(TileSourceFactory.MAPNIK)
        map.setMultiTouchControls(true)

        controller = map.controller
        controller.setZoom(17.0)

        setupUserLocation()
    }

    private fun setupUserLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), 1)
            return
        }

        myLocationOverlay = MyLocationNewOverlay(GpsMyLocationProvider(this), map)
        myLocationOverlay.enableMyLocation()
        myLocationOverlay.enableFollowLocation()
        map.overlays.add(myLocationOverlay)

        myLocationOverlay.runOnFirstFix {
            runOnUiThread {
                userLocation = myLocationOverlay.myLocation
                controller.setCenter(userLocation)
                agregarLugaresDeEstudio()
            }
        }
    }

    private fun agregarLugaresDeEstudio() {
        val lugares = listOf(
            Pair(" Biblioteca General", GeoPoint(4.628892499918809, -74.06465935836161)),
            Pair(" Facultad de Ingeniería", GeoPoint(4.627340873120816, -74.06398769137337)),
            Pair(" Aulas Jorge Hoyos", GeoPoint(4.627785601533905, -74.06496234517346)),
            Pair(" Cafeteria Central", GeoPoint(4.628214349175227, -74.06471603333068))
        )

        for ((nombre, punto) in lugares) {
            val marker = Marker(map)
            marker.position = punto
            marker.title = nombre
            marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
            marker.setOnMarkerClickListener { _, _ ->
                trazarRutaMasCorta(punto)
                true
            }
            map.overlays.add(marker)
        }

        map.invalidate()
    }

    private fun trazarRutaMasCorta(destino: GeoPoint) {
        if (userLocation == null) {
            Toast.makeText(this, "Ubicación no disponible aún", Toast.LENGTH_SHORT).show()
            return
        }

        ruta?.let { map.overlays.remove(it) }

        Thread {
            try {
                val roadManager = OSRMRoadManager(this, packageName)
                roadManager.setMean(OSRMRoadManager.MEAN_BY_FOOT) // 🚶‍♂️ usar senderos peatonales

                val waypoints = arrayListOf(userLocation!!, destino)

                val roads: Array<Road> = roadManager.getRoads(waypoints)
                val mejorRuta = roads.minByOrNull { it.mLength } ?: roads.first()

                runOnUiThread {
                    if (mejorRuta.mStatus == Road.STATUS_OK) {
                        ruta = RoadManager.buildRoadOverlay(mejorRuta).apply {
                            outlinePaint.color = android.graphics.Color.BLUE
                            outlinePaint.strokeWidth = 10f
                        }
                        map.overlays.add(ruta)
                        map.invalidate()

                        val distanciaKm = String.format("%.2f", mejorRuta.mLength)
                        Toast.makeText(
                            this,
                            "Ruta más corta: $distanciaKm km",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        Toast.makeText(this, "No se pudo trazar la ruta", Toast.LENGTH_SHORT).show()
                    }
                }
            } catch (e: Exception) {
                runOnUiThread {
                    Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
                }
                e.printStackTrace()
            }
        }.start()
    }

    override fun onResume() {
        super.onResume()
        map.onResume()
    }

    override fun onPause() {
        super.onPause()
        map.onPause()
    }
}
