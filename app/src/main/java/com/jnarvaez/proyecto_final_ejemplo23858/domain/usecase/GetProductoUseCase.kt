package com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase

import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Producto
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.ProductoRepository
import javax.inject.Inject

class GetProductoUseCase @Inject constructor(private val repository: ProductoRepository) {
    suspend operator fun invoke(id: String): Result<Producto> = repository.getProductoById(id)
}