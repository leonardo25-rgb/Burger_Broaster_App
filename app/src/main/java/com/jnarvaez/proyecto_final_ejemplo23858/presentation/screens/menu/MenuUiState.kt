package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.menu

import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Categoria
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Producto

data class MenuUiState(
    val categorias: List<Categoria> = emptyList(),
    val categoriaSeleccionada: String = "Todos",
    val query: String = "",
    val allProductos: List<Producto> = emptyList(),
    val filteredProductos: List<Producto> = emptyList(),
    val cantidadBandeja: Int = 2,
    val totalBandeja: Double = 35.50,
    val estaCargando: Boolean = false
)