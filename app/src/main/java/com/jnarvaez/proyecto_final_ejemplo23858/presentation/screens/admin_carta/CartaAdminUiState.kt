package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.admin_carta

import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Producto

data class CartaAdminUiState(
    val query: String = "",
    val categoriaSeleccionada: String = "Todas",
    val allProductos: List<Producto> = emptyList(),
    val filteredProductos: List<Producto> = emptyList(),
    val estaCargando: Boolean = false,
    val formId: String? = null,
    val formNombre: String = "",
    val formDescripcion: String = "",
    val formPrecio: String = "",
    val formCategoria: String = "Hamburguesas",
    val formEtiqueta: String = "Favorito",
    val formTiempo: String = "10-12 min",
    val formStock: String = "20",
    val estaEditando: Boolean = false
)