package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.pedidos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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
class PedidosViewModel @Inject constructor(
    private val getPedidosUseCase: GetPedidosUseCase,
    private val eventBus: UiEventBus
) : ViewModel() {

    private val _state = MutableStateFlow(PedidosUiState())
    val state = _state.asStateFlow()

    init {
        cargarPedidos()
    }

    fun cargarPedidos() {
        viewModelScope.launch {
            _state.update { it.copy(estaCargando = true) }
            getPedidosUseCase()
                .onSuccess { lista ->
                    val activo = lista.firstOrNull { it.estado != "ENTREGADO" }
                    val historial = lista.filter { it.estado == "ENTREGADO" }
                    _state.update {
                        it.copy(
                            pedidoActivo = activo,
                            historialPedidos = historial,
                            estaCargando = false
                        )
                    }
                }
                .onFailure {
                    _state.update { it.copy(estaCargando = false) }
                }
        }
    }

    fun onTabChange(index: Int) = _state.update { it.copy(tabActivo = index) }
    fun toggleDetalle() = _state.update { it.copy(detalleExpandido = !it.detalleExpandido) }

    fun descargarTicket() {
        viewModelScope.launch {
            eventBus.lanzarEvento(UiEvent.mostrarSnackbar("Ticket descargado en tu galería", SnackbarTipo.SUCCESS))
        }
    }
}