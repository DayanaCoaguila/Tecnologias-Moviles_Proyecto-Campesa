package com.ucsm.autenticacion

import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProductoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_producto)

        val nombre = intent.getStringExtra("nombre") ?: "Producto"
        val imagen = intent.getIntExtra("imagen", R.drawable.papa_amarilla)

        findViewById<TextView>(R.id.tvNombreDetalle).text = nombre
        findViewById<ImageView>(R.id.imgProductoDetalle).setImageResource(imagen)

        findViewById<ImageButton>(R.id.btnVolver).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnAgregarCarrito).setOnClickListener {
            finish()
        }
    }
}