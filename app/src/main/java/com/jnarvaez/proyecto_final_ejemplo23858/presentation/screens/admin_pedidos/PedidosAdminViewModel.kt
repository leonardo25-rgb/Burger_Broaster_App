package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.admin_pedidos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Pedido
import com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase.ActualizarEstadoPedidoUseCase
import com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase.GetPedidosUseCase
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.common.SnackbarTipo
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.event.UiEvent
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.event.UiEventBus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PedidosAdminViewModel @Inject constructor(
    private val getPedidosUseCase: GetPedidosUseCase,
    private val actualizarEstadoPedidoUseCase: ActualizarEstadoPedidoUseCase,
    private val eventBus: UiEventBus
) : ViewModel() {

    private val _state = MutableStateFlow(PedidosAdminUiState())
    val state = _state.asStateFlow()

    init {
        cargarPedidos()
    }

    fun cargarPedidos() {
        viewModelScope.launch {
            _state.update { it.copy(estaCargando = true) }
            getPedidosUseCase()
                .onSuccess { lista ->
                    _state.update { current ->
                        current.copy(
                            allPedidos = lista,
                            filteredPedidos = filtrar(lista, current.tabSeleccionado, current.query),
                            estaCargando = false
                        )
                    }
                }
                .onFailure {
                    _state.update { it.copy(estaCargando = false) }
                }
        }
    }

    fun toggleLocalAbierto(abierto: Boolean) = _state.update { it.copy(localAbierto = abierto) }
    fun toggleSonido() = _state.update { it.copy(sonidoActivo = !it.sonidoActivo) }

    fun onTabSelect(tab: String) {
        _state.update { current ->
            current.copy(
                tabSeleccionado = tab,
                filteredPedidos = filtrar(current.allPedidos, tab, current.query)
            )
        }
    }

    fun onQueryChange(q: String) {
        _state.update { current ->
            current.copy(
                query = q,
                filteredPedidos = filtrar(current.allPedidos, current.tabSeleccionado, q)
            )
        }
    }

    fun avanzarEstado(id: String, nuevoEstado: String) {
        viewModelScope.launch {
            actualizarEstadoPedidoUseCase(id, nuevoEstado)
                .onSuccess {
                    cargarPedidos()
                    eventBus.lanzarEvento(UiEvent.mostrarSnackbar("Pedido actualizado a $nuevoEstado", SnackbarTipo.SUCCESS))
                }
        }
    }

    private fun filtrar(lista: List<Pedido>, tab: String, query: String): List<Pedido> {
        return lista.filter { ped ->
            val matchEstado = if (tab == "TODOS") true else ped.estado == tab
            val matchTexto = query.isBlank() ||
                    ped.codigoRecojo.contains(query, ignoreCase = true) ||
                    ped.nombreCliente.contains(query, ignoreCase = true)
            matchEstado && matchTexto
        }
    }
}