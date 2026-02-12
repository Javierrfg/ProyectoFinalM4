package com.example.proyectofinalm4

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ContactActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact) // Asegúrate de que este layout exista

        // Configuración simple del botón enviar
        val btnEnviar = findViewById<Button>(R.id.btnEnviar)
        btnEnviar.setOnClickListener {
            Toast.makeText(this, "Mensaje enviado", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}