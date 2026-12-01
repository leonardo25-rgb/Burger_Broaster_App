package com.jnarvaez.proyecto_final_ejemplo23858.data.remote.api

import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto.ApiResponseDTO
import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto.CategoriasDataDto
import retrofit2.http.GET

interface CategoriaApiService {
    @GET("categorias")
    suspend fun getCategorias(): ApiResponseDTO<CategoriasDataDto>
}