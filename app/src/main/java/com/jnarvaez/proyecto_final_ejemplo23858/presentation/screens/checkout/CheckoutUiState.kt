package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.checkout

import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.ItemCarrito

data class CheckoutUiState(
    val items: List<ItemCarrito> = emptyList(),
    val nombreRecojo: String = "Carlos Mendoza",
    val metodoPagoSeleccionado: String = "Yape / Plin",
    val subtotal: Double = 0.0,
    val costoEnvase: Double = 1.00,
    val total: Double = 0.0,
    val estaCargando: Boolean = false
)
