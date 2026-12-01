package com.jnarvaez.proyecto_final_ejemplo23858.domain.model

data class Pedido(
    val id: String = "",
    val codigoRecojo: String,
    val nombreCliente: String,
    val sede: String,
    val items: List<ItemCarrito>,
    val metodoPago: String,
    val detallePago: String,
    val subtotal: Double,
    val costoEnvase: Double = 1.00,
    val total: Double,
    val estado: String,
    val horaCreacion: String,
    val tiempoEspera: String
)