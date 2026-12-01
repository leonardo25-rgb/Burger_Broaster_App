package com.jnarvaez.proyecto_final_ejemplo23858.domain.model

data class Crema(
    val id: String,
    val nombre: String,
    val descripcion: String,
    val esPicante: Boolean = false,
    val seleccionada: Boolean = false
)
