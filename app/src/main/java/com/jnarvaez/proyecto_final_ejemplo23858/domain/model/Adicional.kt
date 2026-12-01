package com.jnarvaez.proyecto_final_ejemplo23858.domain.model

data class Adicional(
    val id: String,
    val nombre: String,
    val precio: Double,
    val cantidad: Int = 0
)
