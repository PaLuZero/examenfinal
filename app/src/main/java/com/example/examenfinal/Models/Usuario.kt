package com.example.examenfinal.models

data class Usuario(
    val id: String = "",
    val nombre: String = "",
    val edad: String = "",
    val tarjeta: String = "",
    val email: String = "",
    val password: String = "",
    val rol: String = "cliente",
    val fotoBase64: String? = null
)
