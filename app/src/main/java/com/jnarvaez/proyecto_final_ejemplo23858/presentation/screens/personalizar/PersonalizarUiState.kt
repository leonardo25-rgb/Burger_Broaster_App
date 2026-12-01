package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.personalizar

import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Adicional
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Crema
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Producto

data class PersonalizarUiState(
    val producto: Producto? = null,
    val cremas: List<Crema> = emptyList(),
    val adicionales: List<Adicional> = emptyList(),
    val instrucciones: String = "",
    val totalCalculado: Double = 0.0,
    val estaCargando: Boolean = false
)
