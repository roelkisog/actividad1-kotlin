package com.example.miapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.miapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    // Usando View Binding para acceder a las vistas
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inicializar el binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configurar el click listener del botón
        binding.btnGoToPresentation.setOnClickListener {
            // Crear un Intent explícito para ir a PresentationActivity
            val intent = Intent(this, PresentationActivity::class.java)
            startActivity(intent)
        }
    }
}
