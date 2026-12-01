package com.jnarvaez.proyecto_final_ejemplo23858.data.remote.api

import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto.ApiResponseDTO
import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto.ProductoDto
import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto.ProductoInsertarDto
import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto.ProductosDataDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ProductoApiService {
    @GET("productos")
    suspend fun getProductos(): ApiResponseDTO<ProductosDataDto>

    @GET("productos/{id}")
    suspend fun getProductoById(@Path("id") id: String): ApiResponseDTO<ProductoDto>

    @POST("productos")
    suspend fun insertarProducto(@Body producto: ProductoInsertarDto): ApiResponseDTO<ProductoDto>

    @PUT("productos/{id}")
    suspend fun actualizarProducto(@Path("id") id: String, @Body producto: ProductoInsertarDto): ApiResponseDTO<ProductoDto>

    @DELETE("productos/{id}")
    suspend fun eliminarProducto(@Path("id") id: String): Response<Unit>
}