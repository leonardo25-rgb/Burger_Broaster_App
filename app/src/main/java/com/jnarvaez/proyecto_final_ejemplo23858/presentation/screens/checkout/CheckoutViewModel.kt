package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.checkout

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Pedido
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.AuthRepository
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.PedidoRepository
import com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase.CrearPedidoUseCase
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
class CheckoutViewModel @Inject constructor(
    private val pedidoRepository: PedidoRepository,
    private val authRepository: AuthRepository,
    private val crearPedidoUseCase: CrearPedidoUseCase,
    private val eventBus: UiEventBus
) : ViewModel() {

    private val _state = MutableStateFlow(CheckoutUiState())
    val state = _state.asStateFlow()

    init {
        cargarBandeja()
    }

    fun cargarBandeja() {
        val items = pedidoRepository.getCarrito()
        val sub = items.sumOf { it.subtotal }
        val envase = if (items.isNotEmpty()) 1.00 else 0.0
        viewModelScope.launch {
            val usuarioActual = authRepository.obtenerUsuarioActual()
            val predeterminado = authRepository.obtenerMetodosPago()
                .getOrNull()
                ?.firstOrNull { it.esPredeterminado }
                ?: authRepository.obtenerMetodosPago().getOrNull()?.firstOrNull()

            val metodoDefault = when (predeterminado?.tipo) {
                "YAPE" -> "Yape / Plin"
                "TARJETA" -> "Tarjeta débito / crédito"
                else -> _state.value.metodoPagoSeleccionado
            }

            _state.update {
                it.copy(
                    items = items,
                    nombreRecojo = usuarioActual?.nombreCompleto?.takeIf { nombre -> nombre.isNotBlank() } ?: it.nombreRecojo,
                    metodoPagoSeleccionado = metodoDefault,
                    subtotal = sub,
                    costoEnvase = envase,
                    total = sub + envase
                )
            }
        }
    }

    fun onNombreRecojoChange(value: String) {
        _state.update { it.copy(nombreRecojo = value) }
    }

    fun onMetodoPagoSelect(metodo: String) {
        _state.update { it.copy(metodoPagoSeleccionado = metodo) }
    }

    fun confirmarPedido(onSuccess: () -> Unit) {
        val current = _state.value
        if (current.nombreRecojo.isBlank()) {
            viewModelScope.launch {
                eventBus.lanzarEvento(UiEvent.mostrarSnackbar("Ingresa el nombre para llamado en mostrador", SnackbarTipo.ERROR))
            }
            return
        }
        if (current.items.isEmpty()) {
            viewModelScope.launch {
                eventBus.lanzarEvento(UiEvent.mostrarSnackbar("Tu bandeja está vacía", SnackbarTipo.WARNING))
            }
            return
        }

        val nuevoPedido = Pedido(
            codigoRecojo = "#B-075",
            nombreCliente = current.nombreRecojo,
            sede = "Sede Miraflores (Av. Larco 812)",
            items = current.items,
            metodoPago = current.metodoPagoSeleccionado,
            detallePago = "Verificado en app",
            subtotal = current.subtotal,
            costoEnvase = current.costoEnvase,
            total = current.total,
            estado = "EN_COCINA",
            horaCreacion = "20:05",
            tiempoEspera = "12 - 18 min"
        )

        viewModelScope.launch {
            _state.update { it.copy(estaCargando = true) }
            crearPedidoUseCase(nuevoPedido)
                .onSuccess { pedido ->
                    _state.update { it.copy(estaCargando = false) }
                    eventBus.lanzarEvento(UiEvent.mostrarSnackbar("Pedido ${pedido.codigoRecojo} enviado a cocina", SnackbarTipo.SUCCESS))
                    onSuccess()
                }
                .onFailure {
                    _state.update { it.copy(estaCargando = false) }
                }
        }
    }
}