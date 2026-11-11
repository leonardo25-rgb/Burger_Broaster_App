package com.example.burgerbroasterapp.domain.model

import androidx.compose.runtime.Immutable

@Immutable
data class AdicionalState(
    val id: String,
    val emoji: String,
    val nombre: String,
    val precioTexto: String,
    val precioNumerico: Double,
    val cantidad: Int
)