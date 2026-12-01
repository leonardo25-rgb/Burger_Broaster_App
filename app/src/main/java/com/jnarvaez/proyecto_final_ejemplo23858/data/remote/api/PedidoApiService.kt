package com.jnarvaez.proyecto_final_ejemplo23858.data.remote.api

import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto.ApiResponseDTO
import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto.PedidoDto
import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto.PedidosDataDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface PedidoApiService {
    @GET("pedidos")
    suspend fun getPedidos(): ApiResponseDTO<PedidosDataDto>

    @POST("pedidos")
    suspend fun crearPedido(@Body pedido: PedidoDto): ApiResponseDTO<PedidoDto>

    @PATCH("pedidos/{id}/estado")
    suspend fun actualizarEstado(@Path("id") id: String, @Body body: Map<String, String>): ApiResponseDTO<PedidoDto>
}