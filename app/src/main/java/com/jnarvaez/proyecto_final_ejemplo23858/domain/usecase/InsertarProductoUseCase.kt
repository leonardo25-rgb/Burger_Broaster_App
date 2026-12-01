package com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase

import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Producto
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.ProductoRepository
import javax.inject.Inject

class InsertarProductoUseCase @Inject constructor(private val repository: ProductoRepository) {
    suspend operator fun invoke(producto: Producto): Result<Unit> = repository.insertarProducto(producto)
}