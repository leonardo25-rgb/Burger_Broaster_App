package com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto

data class ApiResponseDTO<T>(
    val success: Boolean,
    val data: T,
    val timestamp: String?
)