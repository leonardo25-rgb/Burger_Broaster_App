package com.jnarvaez.proyecto_final_ejemplo23858.domain.model

data class ConfiguracionLocal(
    val localAbierto: Boolean = true,
    val sonidoActivo: Boolean = true,
    val recepcionAutomatica: Boolean = true,
    val tiempoEsperaEstimado: String = "15-20 min",
    val limitePlancha: Int = 8,
    val yapeActivo: Boolean = true,
    val efectivoActivo: Boolean = true,
    val tarjetaActivo: Boolean = true
)
