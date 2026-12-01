package com.jnarvaez.proyecto_final_ejemplo23858.domain.repository

import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Categoria

interface CategoriaRepository {
    suspend fun getCategorias(): Result<List<Categoria>>
}