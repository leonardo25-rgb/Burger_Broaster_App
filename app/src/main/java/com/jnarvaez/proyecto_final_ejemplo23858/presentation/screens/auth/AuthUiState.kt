package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.auth

data class AuthUiState(
    val correoOCelular: String = "",
    val claveLogin: String = "",
    val claveLoginVisible: Boolean = false,
    val nombreCompleto: String = "",
    val celularRegistro: String = "",
    val correoRegistro: String = "",
    val claveRegistro: String = "",
    val claveRegistroVisible: Boolean = false,
    val aceptaTerminos: Boolean = false,
    val estaCargando: Boolean = false,
    val proveedorOAuthActivo: String? = null
)