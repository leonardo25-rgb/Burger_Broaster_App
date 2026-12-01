package com.jnarvaez.proyecto_final_ejemplo23858.data.repository

import com.jnarvaez.proyecto_final_ejemplo23858.R
import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.api.CategoriaApiService
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Categoria
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.CategoriaRepository
import javax.inject.Inject

class CategoriaRepositoryImpl @Inject constructor(
    private val apiService: CategoriaApiService
) : CategoriaRepository {

    private fun resolverIcono(nombre: String): Int {
        return when (nombre) {
            "Hamburguesas" -> R.drawable.hamburguesa_royal_clasica
            "Salchipapas" -> R.drawable.salchipapa_salvaje_mixta
            "Broaster" -> R.drawable.combo_pollo_broaster_crujiente
            else -> R.drawable.hamburguesa_royal_clasica
        }
    }

    override suspend fun getCategorias(): Result<List<Categoria>> {
        return try {
            val response = apiService.getCategorias()
            val items = response.data?.items ?: emptyList()
            val categorias = items.map { dto ->
                val nom = dto.nombre.orEmpty()
                Categoria(
                    id = dto.id.orEmpty(),
                    nombre = nom,
                    iconoRes = resolverIcono(nom)
                )
            }
            Result.success(categorias)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}