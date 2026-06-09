package com.ucsm.autenticacion

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        findViewById<android.widget.ImageButton>(R.id.btnCerrarSesion).setOnClickListener {
            com.google.firebase.auth.FirebaseAuth.getInstance().signOut()
            startActivity(Intent(this, WelcomeActivity::class.java))
            finish()
        }

        // Pedir permiso notificaciones Android 13+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS)
                != android.content.pm.PackageManager.PERMISSION_GRANTED) {
                requestPermissions(
                    arrayOf(android.Manifest.permission.POST_NOTIFICATIONS), 101)
            }
        }

        val productos = listOf(
            Producto("Papa amarilla", R.drawable.papa_amarilla, "S/ 95.00"),
            Producto("Camote naranja", R.drawable.camote_naranja, "S/ 45.00"),
            Producto("Maíz chulpi", R.drawable.maiz_chulpi, "S/ 30.00"),
            Producto("Zanahoria", R.drawable.zanahoria, "S/ 20.00"),
            Producto("Tomate", R.drawable.tomate, "S/ 25.00"),
            Producto("Oca", R.drawable.oca, "S/ 35.00")
        )

        val rvProductos = findViewById<RecyclerView>(R.id.rvProductos)
        rvProductos.layoutManager = GridLayoutManager(this, 2)
        rvProductos.adapter = ProductoAdapter(this, productos) { producto ->
            val intent = Intent(this, ProductoActivity::class.java)
            intent.putExtra("nombre", producto.nombre)
            intent.putExtra("imagen", producto.imagen)
            startActivity(intent)
        }
    }
}