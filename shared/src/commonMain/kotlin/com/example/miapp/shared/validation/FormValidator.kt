package com.example.miapp.shared.validation

sealed class ValidationResult {
    object Valid : ValidationResult()
    data class Invalid(val message: String) : ValidationResult()
}

class FormValidator {
    fun validateEmail(email: String): ValidationResult {
        if (email.isEmpty()) {
            return ValidationResult.Invalid("El email es requerido")
        }
        if (!email.contains("@") || !email.contains(".")) {
            return ValidationResult.Invalid("Email inválido")
        }
        return ValidationResult.Valid
    }

    fun validateName(name: String): ValidationResult {
        if (name.isEmpty()) {
            return ValidationResult.Invalid("El nombre es requerido")
        }
        return ValidationResult.Valid
    }

    fun validateMessage(message: String): ValidationResult {
        if (message.isEmpty()) {
            return ValidationResult.Invalid("El mensaje es requerido")
        }
        return ValidationResult.Valid
    }
}
