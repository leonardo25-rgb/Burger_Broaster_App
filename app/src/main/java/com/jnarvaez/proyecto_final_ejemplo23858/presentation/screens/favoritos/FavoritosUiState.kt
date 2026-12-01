package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.favoritos

import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Producto

data class FavoritosUiState(
    val query: String = "",
    val categoriaSeleccionada: String = "Todos",
    val allFavoritos: List<Producto> = emptyList(),
    val filteredFavoritos: List<Producto> = emptyList(),
    val estaCargando: Boolean = false
)