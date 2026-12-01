package com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase

import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Producto
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.ProductoRepository
import javax.inject.Inject

class ActualizarProductoUseCase @Inject constructor(private val repository: ProductoRepository) {
    suspend operator fun invoke(id: String, producto: Producto): Result<Unit> =
        repository.actualizarProducto(id, producto)
}