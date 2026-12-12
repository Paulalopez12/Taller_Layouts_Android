package com.example.apppau

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        irVentanaHome()
        irPerfil()
        irNoticia()
        irLogin()
        irInsignia()
        irCalculadora()

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { vista, insets ->
            val barras = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )
            vista.setPadding(
                barras.left, barras.top,
                barras.right, barras.bottom
            )
            insets
        }
    }

    fun irVentanaHome() {
        val boton = findViewById<Button>(R.id.btnHome)
        boton.setOnClickListener {
            val destino = Intent(this, HOME::class.java)
            startActivity(destino)
        }
    }

    fun irPerfil() {
        val boton = findViewById<Button>(R.id.btnPerfil)
        boton.setOnClickListener {
            val destino = Intent(this, PerfilActivity::class.java)
            startActivity(destino)
        }
    }

    fun irNoticia() {
        val boton = findViewById<Button>(R.id.btnNoticia)
        boton.setOnClickListener {
            val destino = Intent(this, NoticiaActivity::class.java)
            startActivity(destino)
        }
    }

    fun irLogin() {
        val boton = findViewById<Button>(R.id.btnLogin)
        boton.setOnClickListener {
            val destino = Intent(this, LoginActivity::class.java)
            startActivity(destino)
        }
    }

    fun irInsignia() {
        val boton = findViewById<Button>(R.id.btnInsignia)
        boton.setOnClickListener {
            val destino = Intent(this, InsigniaActivity::class.java)
            startActivity(destino)
        }
    }

    fun irCalculadora() {
        val boton = findViewById<Button>(R.id.btnCalculadora)
        boton.setOnClickListener {
            val destino = Intent(this, CalculadoraActivity::class.java)
            startActivity(destino)
        }
    }
}