package com.example.miapp

import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.miapp.databinding.ActivityFormBinding

class FormActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFormBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSubmit.setOnClickListener {
            if (validateForm()) {
                showConfirmation()
            }
        }
    }

    private fun validateForm(): Boolean {
        var isValid = true

        // Validar nombre
        val name = binding.nameEditText.text.toString()
        if (name.isEmpty()) {
            binding.nameInputLayout.error = "El nombre es requerido"
            isValid = false
        } else {
            binding.nameInputLayout.error = null
        }

        // Validar email
        val email = binding.emailEditText.text.toString()
        if (email.isEmpty()) {
            binding.emailInputLayout.error = "El email es requerido"
            isValid = false
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.emailInputLayout.error = "Email inválido"
            isValid = false
        } else {
            binding.emailInputLayout.error = null
        }

        // Validar mensaje
        val message = binding.messageEditText.text.toString()
        if (message.isEmpty()) {
            binding.messageInputLayout.error = "El mensaje es requerido"
            isValid = false
        } else {
            binding.messageInputLayout.error = null
        }

        return isValid
    }

    private fun showConfirmation() {
        val name = binding.nameEditText.text.toString()
        val email = binding.emailEditText.text.toString()
        val message = binding.messageEditText.text.toString()

        // Mostrar confirmación en TextView
        binding.confirmationTextView.apply {
            text = """
                Datos enviados:
                Nombre: $name
                Email: $email
                Mensaje: $message
            """.trimIndent()
            visibility = View.VISIBLE
        }

        // También mostrar un Toast
        Toast.makeText(this, "Formulario enviado exitosamente", Toast.LENGTH_SHORT).show()
    }
}
