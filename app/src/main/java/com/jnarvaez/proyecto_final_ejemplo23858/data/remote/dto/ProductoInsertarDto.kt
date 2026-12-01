package com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto

data class ProductoInsertarDto(
    val nombre: String,
    val descripcion: String,
    val precio: Double,
    val categoria: String,
    val etiqueta: String,
    val tiempoPreparacion: String,
    val detalleCorto: String,
    val disponible: Boolean,
    val stock: Int
)