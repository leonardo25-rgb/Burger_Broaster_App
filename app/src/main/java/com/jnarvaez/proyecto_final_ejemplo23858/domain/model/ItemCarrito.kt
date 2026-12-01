package com.jnarvaez.proyecto_final_ejemplo23858.domain.model

data class ItemCarrito(
    val id: String,
    val producto: Producto,
    val cantidad: Int,
    val cremasSeleccionadas: List<String>,
    val adicionalesSeleccionados: List<Adicional>,
    val instrucciones: String,
    val subtotal: Double
)
