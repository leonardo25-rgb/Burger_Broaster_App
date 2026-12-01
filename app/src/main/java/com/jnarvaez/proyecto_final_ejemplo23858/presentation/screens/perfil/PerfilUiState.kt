package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.perfil

import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.MetodoPago
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Usuario

data class PerfilUiState(
    val usuario: Usuario = Usuario(
        id = "USR-01",
        nombreCompleto = "Carlos Mendoza",
        celular = "+51 999 888 777",
        correo = "carlos.mendoza@email.com"
    ),
    val totalFavoritos: Int = 0,
    val notificacionesPush: Boolean = true,
    val ofertasYCupones: Boolean = true,
    val sedeRecojo: String = "Miraflores - Av. Larco 812",
    val metodosPago: List<MetodoPago> = emptyList(),
    val mensajeFeedback: String? = null
)