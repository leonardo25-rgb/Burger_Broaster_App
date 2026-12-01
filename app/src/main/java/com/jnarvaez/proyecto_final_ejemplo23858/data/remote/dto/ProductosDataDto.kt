package com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto

data class ProductosDataDto(
    val items: List<ProductoDto>,
    val nextKey: String?
)