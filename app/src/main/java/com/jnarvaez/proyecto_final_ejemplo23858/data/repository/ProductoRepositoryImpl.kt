package com.jnarvaez.proyecto_final_ejemplo23858.data.repository

import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.api.ProductoApiService
import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto.ProductoInsertarDto
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Producto
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.ProductoRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductoRepositoryImpl @Inject constructor(
    private val apiService: ProductoApiService
) : ProductoRepository {

    private val favoritosIds = mutableSetOf<String>()

    private fun Producto.toInsertarDto(): ProductoInsertarDto {
        return ProductoInsertarDto(
            nombre = nombre,
            descripcion = descripcion,
            precio = precio,
            categoria = categoria,
            etiqueta = etiqueta,
            tiempoPreparacion = tiempoPreparacion,
            detalleCorto = detalleCorto,
            disponible = disponible,
            stock = stock
        )
    }

    override suspend fun getProductos(): Result<List<Producto>> {
        return try {
            val response = apiService.getProductos()
            val items = response.data?.items ?: emptyList()
            val lista = items.map { dto ->
                val prod = dto.toDomain()
                prod.copy(esFavorito = favoritosIds.contains(prod.id))
            }
            Result.success(lista)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getProductoById(id: String): Result<Producto> {
        return try {
            val response = apiService.getProductoById(id)
            val dto = response.data
            if (dto != null) {
                val prod = dto.toDomain()
                Result.success(prod.copy(esFavorito = favoritosIds.contains(prod.id)))
            } else {
                Result.failure(Exception("Producto no encontrado"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun insertarProducto(producto: Producto): Result<Unit> {
        return try {
            apiService.insertarProducto(producto.toInsertarDto())
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun actualizarProducto(id: String, producto: Producto): Result<Unit> {
        return try {
            apiService.actualizarProducto(id, producto.toInsertarDto())
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun eliminarProducto(id: String): Result<Unit> {
        return try {
            val response = apiService.eliminarProducto(id)
            if (response.isSuccessful) {
                favoritosIds.remove(id)
                Result.success(Unit)
            } else {
                Result.failure(Exception("Error al eliminar producto: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun toggleFavorito(id: String): Result<Unit> {
        if (favoritosIds.contains(id)) {
            favoritosIds.remove(id)
        } else {
            favoritosIds.add(id)
        }
        return Result.success(Unit)
    }

    override suspend fun toggleDisponibilidad(id: String, disponible: Boolean): Result<Unit> {
        return try {
            val actual = getProductoById(id).getOrNull()
                ?: return Result.failure(Exception("Producto no encontrado"))
            actualizarProducto(id, actual.copy(disponible = disponible))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}