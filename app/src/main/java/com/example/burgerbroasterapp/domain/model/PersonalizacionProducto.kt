package com.example.burgerbroasterapp.domain.model

data class PersonalizacionProducto(
    val id: String,
    val nombre: String,
    val subtitulo: String,
    val descripcion: String,
    val precioBase: Double,
    val tiempoPreparacion: String,
    val imagenResId: Int,
    val etiquetaUno: String,
    val etiquetaDos: String,
    val tituloSeccionPrincipal: String,
    val subtituloSeccionPrincipal: String,
    val puntosCarne: List<OpcionItem>,
    val ingredientes: List<OpcionItem>,
    val cremas: List<OpcionItem>,
    val extras: List<ExtraItem>
)

data class OpcionItem(
    val id: String,
    val nombre: String,
    val descripcion: String,
    val seleccionado: Boolean = false,
    val picante: Boolean = false
)

data class ExtraItem(
    val id: String,
    val nombre: String,
    val precio: Double,
    val cantidad: Int = 0
)