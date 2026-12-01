package com.jnarvaez.proyecto_final_ejemplo23858.data.remote.api

import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto.ActualizarMetodosPagoRequestDto
import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto.ApiResponseDTO
import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto.LoginRequestDto
import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto.UsuarioDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface UsuarioApiService {
    @POST("usuarios/registro")
    suspend fun registrarUsuario(@Body request: UsuarioDto): Response<ApiResponseDTO<UsuarioDto>>

    @POST("usuarios/login")
    suspend fun iniciarSesion(@Body request: LoginRequestDto): Response<ApiResponseDTO<UsuarioDto>>

    @PUT("usuarios/{id}/metodos-pago")
    suspend fun actualizarMetodosPago(
        @Path("id") usuarioId: String,
        @Body request: ActualizarMetodosPagoRequestDto
    ): Response<ApiResponseDTO<UsuarioDto>>
}