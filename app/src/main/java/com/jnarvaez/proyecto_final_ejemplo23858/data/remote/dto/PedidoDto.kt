package com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto

import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Pedido

data class PedidoDto(
    val id: String?,
    val codigoRecojo: String?,
    val nombreCliente: String?,
    val sede: String?,
    val metodoPago: String?,
    val detallePago: String?,
    val subtotal: Double?,
    val costoEnvase: Double?,
    val total: Double?,
    val estado: String?,
    val horaCreacion: String?,
    val tiempoEspera: String?
) {
    fun toDomain(): Pedido {
        return Pedido(
            id = id.orEmpty(),
            codigoRecojo = codigoRecojo.orEmpty(),
            nombreCliente = nombreCliente.orEmpty(),
            sede = sede.orEmpty(),
            items = emptyList(),
            metodoPago = metodoPago.orEmpty(),
            detallePago = detallePago.orEmpty(),
            subtotal = subtotal ?: 0.0,
            costoEnvase = costoEnvase ?: 1.0,
            total = total ?: 0.0,
            estado = estado ?: "NUEVO",
            horaCreacion = horaCreacion.orEmpty(),
            tiempoEspera = tiempoEspera ?: "12-18 min"
        )
    }
}