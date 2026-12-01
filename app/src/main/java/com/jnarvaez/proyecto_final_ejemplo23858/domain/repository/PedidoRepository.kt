package com.jnarvaez.proyecto_final_ejemplo23858.domain.repository

import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.ConfiguracionLocal
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.ItemCarrito
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Pedido

interface PedidoRepository {
    fun getCarrito(): List<ItemCarrito>
    fun agregarAlCarrito(item: ItemCarrito)
    fun limpiarCarrito()
    suspend fun crearPedido(pedido: Pedido): Result<Pedido>
    suspend fun getPedidos(): Result<List<Pedido>>
    suspend fun actualizarEstadoPedido(id: String, nuevoEstado: String): Result<Unit>
    suspend fun getConfiguracionLocal(): Result<ConfiguracionLocal>
    suspend fun guardarConfiguracionLocal(config: ConfiguracionLocal): Result<Unit>
}