package com.jnarvaez.proyecto_final_ejemplo23858.domain.model

data class MetodoPago(
    val id: String = "",
    val tipo: String = "YAPE",
    val titulo: String = "",
    val detalle: String = "",
    val esPredeterminado: Boolean = false
)