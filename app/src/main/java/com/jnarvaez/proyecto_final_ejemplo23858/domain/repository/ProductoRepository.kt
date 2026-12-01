package com.jnarvaez.proyecto_final_ejemplo23858.domain.repository

import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Producto

interface ProductoRepository {
    suspend fun getProductos(): Result<List<Producto>>
    suspend fun getProductoById(id: String): Result<Producto>
    suspend fun insertarProducto(producto: Producto): Result<Unit>
    suspend fun actualizarProducto(id: String, producto: Producto): Result<Unit>
    suspend fun eliminarProducto(id: String): Result<Unit>
    suspend fun toggleFavorito(id: String): Result<Unit>
    suspend fun toggleDisponibilidad(id: String, disponible: Boolean): Result<Unit>
}