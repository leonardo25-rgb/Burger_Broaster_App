package com.example.burgerbroasterapp.domain.model

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable

@Immutable
data class ProductoConfig(
    val nombre: String,
    val tag: String,
    val precioBase: Double,
    val tiempo: String,
    val badge: String?,
    val descripcion: String,
    @DrawableRes val imagenResId: Int,
    val tituloGrupoUnico: String = "",
    val subtituloGrupoUnico: String = "",
    val opcionUnicaDefecto: String = "",
    val opcionesUnicas: List<OpcionState> = emptyList(),
    val ingredientes: List<OpcionState> = emptyList(),
    val adicionales: List<AdicionalState> = emptyList()
)
