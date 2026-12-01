package com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase

import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.PedidoRepository
import javax.inject.Inject

class ActualizarEstadoPedidoUseCase @Inject constructor(private val repository: PedidoRepository) {
    suspend operator fun invoke(id: String, nuevoEstado: String): Result<Unit> =
        repository.actualizarEstadoPedido(id, nuevoEstado)
}