package com.jnarvaez.proyecto_final_ejemplo23858.domain.model

data class Usuario(
    val id: String = "",
    val nombreCompleto: String,
    val celular: String,
    val correo: String,
    val rol: String = "CLIENTE",
    val puntosBroast: Int = 380,
    val nivelClub: String = "Oro VIP",
    val totalPedidos: Int = 24
)
