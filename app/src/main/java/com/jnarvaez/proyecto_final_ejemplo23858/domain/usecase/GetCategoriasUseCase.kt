package com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase

import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Categoria
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.CategoriaRepository
import javax.inject.Inject

class GetCategoriasUseCase @Inject constructor(private val repository: CategoriaRepository) {
    suspend operator fun invoke(): Result<List<Categoria>> = repository.getCategorias()
}