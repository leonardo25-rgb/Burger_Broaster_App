package com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto

data class PedidosDataDto(
    val items: List<PedidoDto>,
    val nextKey: String?
)
