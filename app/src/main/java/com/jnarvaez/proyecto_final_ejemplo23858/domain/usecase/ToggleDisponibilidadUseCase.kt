package com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase

import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.ProductoRepository
import javax.inject.Inject

class ToggleDisponibilidadUseCase @Inject constructor(private val repository: ProductoRepository) {
    suspend operator fun invoke(id: String, disponible: Boolean): Result<Unit> =
        repository.toggleDisponibilidad(id, disponible)
}