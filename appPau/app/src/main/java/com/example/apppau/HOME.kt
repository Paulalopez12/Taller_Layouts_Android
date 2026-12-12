package com.example.apppau

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HOME : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        Regresar()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { vista, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }
    }

    private fun Regresar() {
        val btnReturn = findViewById<Button>(R.id.btnreturnhome)

        btnReturn.setOnClickListener {
            val destino = Intent(this, MainActivity::class.java)
            destino.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(destino)
        }
    }
}