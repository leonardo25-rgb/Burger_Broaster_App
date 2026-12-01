package com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto

data class UsuarioDto(
    val id: String? = null,
    val nombreCompleto: String? = null,
    val celular: String? = null,
    val correo: String? = null,
    val clave: String? = null,
    val rol: String? = null,
    val proveedor: String? = null,
    val metodosPago: List<MetodoPagoDto>? = null
)

