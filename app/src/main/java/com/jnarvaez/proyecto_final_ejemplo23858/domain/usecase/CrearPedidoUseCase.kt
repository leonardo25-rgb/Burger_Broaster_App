package com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase

import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Pedido
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.PedidoRepository
import javax.inject.Inject

class CrearPedidoUseCase @Inject constructor(private val repository: PedidoRepository) {
    suspend operator fun invoke(pedido: Pedido): Result<Pedido> = repository.crearPedido(pedido)
}