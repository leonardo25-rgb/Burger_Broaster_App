package com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto

import com.jnarvaez.proyecto_final_ejemplo23858.R
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Producto

data class ProductoDto(
    val id: String?,
    val nombre: String?,
    val descripcion: String?,
    val precio: Double?,
    val categoria: String?,
    val etiqueta: String?,
    val tiempoPreparacion: String?,
    val detalleCorto: String?,
    val disponible: Boolean?,
    val stock: Int?
) {
    fun toDomain(): Producto {
        val imagen = when {
            nombre?.contains("Royal", ignoreCase = true) == true -> R.drawable.hamburguesa_royal_clasica
            nombre?.contains("Smash", ignoreCase = true) == true -> R.drawable.hamburguesa_doble_smash_con_tocino
            nombre?.contains("Salvaje", ignoreCase = true) == true -> R.drawable.salchipapa_salvaje_mixta
            nombre?.contains("Porteña", ignoreCase = true) == true -> R.drawable.salchipapa_clasica_portena
            else -> R.drawable.combo_pollo_broaster_crujiente
        }
        return Producto(
            id = id.orEmpty(),
            nombre = nombre.orEmpty(),
            descripcion = descripcion.orEmpty(),
            precio = precio ?: 0.0,
            categoria = categoria.orEmpty(),
            etiqueta = etiqueta.orEmpty(),
            tiempoPreparacion = tiempoPreparacion ?: "10-15 min",
            detalleCorto = detalleCorto.orEmpty(),
            imagenRes = imagen,
            disponible = disponible ?: true,
            stock = stock ?: 20
        )
    }
}