package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.admin_pedidos

import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Pedido

data class PedidosAdminUiState(
    val localAbierto: Boolean = true,
    val sonidoActivo: Boolean = true,
    val query: String = "",
    val tabSeleccionado: String = "NUEVO",
    val allPedidos: List<Pedido> = emptyList(),
    val filteredPedidos: List<Pedido> = emptyList(),
    val estaCargando: Boolean = false
)
