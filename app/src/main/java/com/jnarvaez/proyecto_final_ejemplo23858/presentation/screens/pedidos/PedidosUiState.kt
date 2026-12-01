package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.pedidos

import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Pedido

data class PedidosUiState(
    val tabActivo: Int = 0,
    val pedidoActivo: Pedido? = null,
    val historialPedidos: List<Pedido> = emptyList(),
    val detalleExpandido: Boolean = false,
    val estaCargando: Boolean = false
)
