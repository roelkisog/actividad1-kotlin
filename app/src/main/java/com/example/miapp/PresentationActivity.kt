package com.example.miapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.miapp.databinding.ActivityPresentationBinding

class PresentationActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPresentationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPresentationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configurar datos de presentación
        binding.nameTextView.text = "Juan Pérez"
        binding.ageTextView.text = "25 años"
        binding.descriptionTextView.text = "Desarrollador Android apasionado por la tecnología"

        // Configurar el botón para ir al formulario
        binding.btnGoToForm.setOnClickListener {
            val intent = Intent(this, FormActivity::class.java)
            startActivity(intent)
        }
    }
}
