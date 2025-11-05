package com.example.miapp.shared.model

data class UserInfo(
    val name: String,
    val age: Int,
    val description: String
)

data class ContactForm(
    val name: String = "",
    val email: String = "",
    val message: String = ""
)
