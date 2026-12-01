package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.personalizar

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Adicional
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Crema
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.ItemCarrito
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.PedidoRepository
import com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase.GetProductoUseCase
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
class PersonalizarViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getProductoUseCase: GetProductoUseCase,
    private val pedidoRepository: PedidoRepository,
    private val eventBus: UiEventBus
) : ViewModel() {

    private val _state = MutableStateFlow(PersonalizarUiState())
    val state = _state.asStateFlow()
    private val productoId: String? = savedStateHandle["id"]

    init {
        cargarProducto()
    }

    private fun cargarProducto() {
        val id = productoId ?: return
        val cremasIniciales = listOf(
            Crema("CR-1", "Mayonesa casera", "Emulsionada al limón y pimienta negra", false, false),
            Crema("CR-2", "Kétchup clásico", "Tomates maduros agridulces", false, false),
            Crema("CR-3", "Ají pollero tradicional", "Con huacatay y galleta secreta", false, false),
            Crema("CR-4", "Mostaza clásica", "Sabor intenso tradicional", false, false),
            Crema("CR-5", "Crema de aceituna", "Aceituna botija peruana licuada", false, false),
            Crema("CR-6", "Tártara con finas hierbas", "Cebollita china, perejil y huevo picado", false, false),
            Crema("CR-7", "Salsa Golf", "Clásica mezcla cremosa balanceada", false, false)
        )
        val adicionalesIniciales = listOf(
            Adicional("AD-1", "Huevo frito montado", 2.50, 0),
            Adicional("AD-2", "Queso cheddar fundido", 3.00, 0),
            Adicional("AD-3", "Tocino extra crocante", 4.00, 0),
            Adicional("AD-4", "Plátano maduro frito", 2.50, 0),
            Adicional("AD-5", "Extra papas fritas", 5.00, 0)
        )

        viewModelScope.launch {
            _state.update { it.copy(estaCargando = true) }
            getProductoUseCase(id)
                .onSuccess { prod ->
                    val extra = adicionalesIniciales.sumOf { it.precio * it.cantidad }
                    _state.update {
                        it.copy(
                            producto = prod,
                            cremas = cremasIniciales,
                            adicionales = adicionalesIniciales,
                            totalCalculado = prod.precio + extra,
                            estaCargando = false
                        )
                    }
                }
                .onFailure {
                    _state.update { it.copy(estaCargando = false) }
                }
        }
    }

    fun toggleCrema(id: String) {
        _state.update { current ->
            val actualizadas = current.cremas.map {
                if (it.id == id) it.copy(seleccionada = !it.seleccionada) else it
            }
            current.copy(cremas = actualizadas)
        }
    }

    fun cambiarCantidadAdicional(id: String, delta: Int) {
        _state.update { current ->
            val actualizados = current.adicionales.map {
                if (it.id == id) it.copy(cantidad = (it.cantidad + delta).coerceAtLeast(0)) else it
            }
            val base = current.producto?.precio ?: 0.0
            val extra = actualizados.sumOf { it.precio * it.cantidad }
            current.copy(adicionales = actualizados, totalCalculado = base + extra)
        }
    }

    fun onInstruccionesChange(value: String) {
        _state.update { it.copy(instrucciones = value) }
    }

    fun agregarPersonalizado(onSuccess: () -> Unit) {
        val current = _state.value
        val producto = current.producto ?: return
        val item = ItemCarrito(
            id = "C-${System.currentTimeMillis()}",
            producto = producto,
            cantidad = 1,
            cremasSeleccionadas = current.cremas.filter { it.seleccionada }.map { it.nombre },
            adicionalesSeleccionados = current.adicionales.filter { it.cantidad > 0 },
            instrucciones = current.instrucciones,
            subtotal = current.totalCalculado
        )
        pedidoRepository.agregarAlCarrito(item)
        viewModelScope.launch {
            eventBus.lanzarEvento(UiEvent.mostrarSnackbar("${producto.nombre} personalizado agregado", SnackbarTipo.SUCCESS))
            onSuccess()
        }
    }
}