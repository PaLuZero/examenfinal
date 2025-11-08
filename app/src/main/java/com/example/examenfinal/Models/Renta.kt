package com.example.examenfinal.models

import com.google.firebase.Timestamp

data class Renta(
    val id: String = "",
    val peliculaTitulo: String = "",
    val usuarioEmail: String = "",
    val usuarioNombre: String = "",
    val fecha: Timestamp? = null
)
