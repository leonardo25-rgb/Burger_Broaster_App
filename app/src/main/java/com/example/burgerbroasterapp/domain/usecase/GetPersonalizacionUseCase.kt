package com.example.burgerbroasterapp.domain.usecase

import com.example.burgerbroasterapp.domain.model.PersonalizacionProducto
import com.example.burgerbroasterapp.domain.repository.PersonalizarRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPersonalizacionUseCase @Inject constructor(
    private val repository: PersonalizarRepository
) {
    operator fun invoke(productoId: String): Flow<PersonalizacionProducto> {
        return repository.getPersonalizacionProducto(productoId)
    }
}