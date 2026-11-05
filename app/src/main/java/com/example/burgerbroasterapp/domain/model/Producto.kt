package com.example.burgerbroasterapp.domain.model

data class Producto(
    val id: String,
    val nombre: String,
    val descripcion: String,
    val precio: String,
    val tiempoPreparacion: String,
    val tagDetalle: String,
    val badgeEtiqueta: String? = null,
    val imagenResId: Int
)