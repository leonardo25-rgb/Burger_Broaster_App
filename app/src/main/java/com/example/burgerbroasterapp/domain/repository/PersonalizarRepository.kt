package com.example.burgerbroasterapp.domain.repository

import com.example.burgerbroasterapp.domain.model.PersonalizacionProducto
import kotlinx.coroutines.flow.Flow

interface PersonalizarRepository {
    fun getPersonalizacionProducto(productoId: String): Flow<PersonalizacionProducto>
}