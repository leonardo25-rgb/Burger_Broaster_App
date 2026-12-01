package com.jnarvaez.proyecto_final_ejemplo23858.data.repository

import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.api.PedidoApiService
import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto.PedidoDto
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.ConfiguracionLocal
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.ItemCarrito
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Pedido
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.PedidoRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PedidoRepositoryImpl @Inject constructor(
    private val apiService: PedidoApiService
) : PedidoRepository {

    private val carritoActual = mutableListOf<ItemCarrito>()
    private val itemsPorPedido = mutableMapOf<String, List<ItemCarrito>>()
    private var configuracionActual = ConfiguracionLocal()

    override fun getCarrito(): List<ItemCarrito> = carritoActual.toList()

    override fun agregarAlCarrito(item: ItemCarrito) {
        carritoActual.add(item)
    }

    override fun limpiarCarrito() {
        carritoActual.clear()
    }

    override suspend fun crearPedido(pedido: Pedido): Result<Pedido> {
        return try {
            val dto = PedidoDto(
                id = null,
                codigoRecojo = pedido.codigoRecojo,
                nombreCliente = pedido.nombreCliente,
                sede = pedido.sede,
                metodoPago = pedido.metodoPago,
                detallePago = pedido.detallePago,
                subtotal = pedido.subtotal,
                costoEnvase = pedido.costoEnvase,
                total = pedido.total,
                estado = pedido.estado,
                horaCreacion = pedido.horaCreacion,
                tiempoEspera = pedido.tiempoEspera
            )
            val response = apiService.crearPedido(dto)
            val creado = response.data
            if (creado != null) {
                limpiarCarrito()
                val pedidoFinal = creado.toDomain().copy(items = pedido.items)
                if (pedidoFinal.id.isNotBlank() && pedidoFinal.items.isNotEmpty()) {
                    itemsPorPedido[pedidoFinal.id] = pedidoFinal.items
                }
                if (pedidoFinal.codigoRecojo.isNotBlank() && pedidoFinal.items.isNotEmpty()) {
                    itemsPorPedido[pedidoFinal.codigoRecojo] = pedidoFinal.items
                }
                Result.success(pedidoFinal)
            } else {
                Result.failure(Exception("Error al crear pedido"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getPedidos(): Result<List<Pedido>> {
        return try {
            val response = apiService.getPedidos()
            val dtos = response.data?.items ?: emptyList()
            val pedidos = dtos.map { dto ->
                val dom = dto.toDomain()
                val respaldados = itemsPorPedido[dom.id] ?: itemsPorPedido[dom.codigoRecojo] ?: emptyList()
                dom.copy(items = respaldados)
            }.reversed()
            Result.success(pedidos)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun actualizarEstadoPedido(id: String, nuevoEstado: String): Result<Unit> {
        return try {
            apiService.actualizarEstado(id, mapOf("estado" to nuevoEstado))
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getConfiguracionLocal(): Result<ConfiguracionLocal> {
        return Result.success(configuracionActual)
    }

    override suspend fun guardarConfiguracionLocal(config: ConfiguracionLocal): Result<Unit> {
        configuracionActual = config
        return Result.success(Unit)
    }
}