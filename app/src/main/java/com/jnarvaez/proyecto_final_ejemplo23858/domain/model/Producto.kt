package com.jnarvaez.proyecto_final_ejemplo23858.domain.model

data class Producto(
    val id: String = "",
    val nombre: String,
    val descripcion: String,
    val precio: Double,
    val categoria: String,
    val etiqueta: String,
    val tiempoPreparacion: String,
    val detalleCorto: String,
    val imagenRes: Int,
    val disponible: Boolean = true,
    val stock: Int = 20,
    val esFavorito: Boolean = false
)
