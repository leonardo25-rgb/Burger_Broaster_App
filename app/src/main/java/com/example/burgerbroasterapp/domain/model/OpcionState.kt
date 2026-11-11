package com.example.burgerbroasterapp.domain.model

import androidx.compose.runtime.Immutable

@Immutable
data class OpcionState(
    val id: String,
    val emoji: String,
    val nombre: String,
    val descripcion: String,
    val seleccionada: Boolean,
    val esPicante: Boolean = false,
    val esRedonda: Boolean = false
)