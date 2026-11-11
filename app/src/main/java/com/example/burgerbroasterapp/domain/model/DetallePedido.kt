package com.example.burgerbroasterapp.domain.model

data class DetallePedido(
    val id: String,
    val cantidad: Int,
    val nombre: String,
    val precio: String,
    val descripcion: String,
    val imagenResId: Int,
    val tagSalsas: String? = null,
    val adicionales: List<Pair<String, String>> = emptyList(),
    val modificacion: String? = null
)
