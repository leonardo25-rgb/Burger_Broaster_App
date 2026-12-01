package com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto

import com.jnarvaez.proyecto_final_ejemplo23858.R
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Categoria

data class CategoriaDto(
    val id: String?,
    val nombre: String?
) {
    fun toDomain(): Categoria {
        val icono = when (nombre?.lowercase()) {
            "hamburguesas" -> R.drawable.ic_burger
            "salchipapas" -> R.drawable.ic_fries
            "broaster" -> R.drawable.ic_restaurant
            else -> R.drawable.ic_store
        }
        return Categoria(
            id = id.orEmpty(),
            nombre = nombre.orEmpty(),
            iconoRes = icono
        )
    }
}