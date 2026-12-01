package com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto

data class ActualizarMetodosPagoRequestDto(
    val correo: String? = null,
    val metodosPago: List<MetodoPagoDto>
)