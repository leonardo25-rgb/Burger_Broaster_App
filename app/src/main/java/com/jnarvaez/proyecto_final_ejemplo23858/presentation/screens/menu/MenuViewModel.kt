package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.menu

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.ItemCarrito
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Producto
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.PedidoRepository
import com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase.GetCategoriasUseCase
import com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase.GetProductosUseCase
import com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase.ToggleFavoritoUseCase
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
class MenuViewModel @Inject constructor(
    private val getCategoriasUseCase: GetCategoriasUseCase,
    private val getProductosUseCase: GetProductosUseCase,
    private val toggleFavoritoUseCase: ToggleFavoritoUseCase,
    private val pedidoRepository: PedidoRepository,
    private val eventBus: UiEventBus
) : ViewModel() {

    private val _menuState = MutableStateFlow(MenuUiState())
    val menuState = _menuState.asStateFlow()

    init {
        cargarDatos()
    }

    fun cargarDatos() {
        viewModelScope.launch {
            _menuState.update { it.copy(estaCargando = true) }
            getCategoriasUseCase().onSuccess { cats ->
                _menuState.update { it.copy(categorias = cats) }
            }
            getProductosUseCase()
                .onSuccess { productos ->
                    val carrito = pedidoRepository.getCarrito()
                    _menuState.update { state ->
                        state.copy(
                            allProductos = productos,
                            filteredProductos = filtrar(productos, state.categoriaSeleccionada, state.query),
                            cantidadBandeja = carrito.sumOf { it.cantidad },
                            totalBandeja = carrito.sumOf { it.subtotal },
                            estaCargando = false
                        )
                    }
                }
                .onFailure { error ->
                    _menuState.update { it.copy(estaCargando = false) }
                    eventBus.lanzarEvento(UiEvent.mostrarSnackbar(error.message ?: "Error al cargar menú", SnackbarTipo.ERROR))
                }
        }
    }

    fun onCategoriaSelect(categoria: String) {
        _menuState.update { state ->
            state.copy(
                categoriaSeleccionada = categoria,
                filteredProductos = filtrar(state.allProductos, categoria, state.query)
            )
        }
    }

    fun onQueryChange(newQuery: String) {
        _menuState.update { state ->
            state.copy(
                query = newQuery,
                filteredProductos = filtrar(state.allProductos, state.categoriaSeleccionada, newQuery)
            )
        }
    }

    fun agregarRapido(producto: Producto) {
        val item = ItemCarrito(
            id = "C-${System.currentTimeMillis()}",
            producto = producto,
            cantidad = 1,
            cremasSeleccionadas = listOf("Mayonesa casera", "Ají pollero tradicional"),
            adicionalesSeleccionados = emptyList(),
            instrucciones = "",
            subtotal = producto.precio
        )
        pedidoRepository.agregarAlCarrito(item)
        val carrito = pedidoRepository.getCarrito()
        _menuState.update {
            it.copy(
                cantidadBandeja = carrito.sumOf { itemCarrito -> itemCarrito.cantidad },
                totalBandeja = carrito.sumOf { itemCarrito -> itemCarrito.subtotal }
            )
        }
        viewModelScope.launch {
            eventBus.lanzarEvento(UiEvent.mostrarSnackbar("${producto.nombre} agregado a la bandeja", SnackbarTipo.SUCCESS))
        }
    }

    fun toggleFavorito(id: String) {
        viewModelScope.launch {
            toggleFavoritoUseCase(id).onSuccess {
                cargarDatos()
            }
        }
    }

    private fun filtrar(lista: List<Producto>, categoria: String, query: String): List<Producto> {
        return lista.filter { prod ->
            val coincideCat = categoria == "Todos" || prod.categoria.equals(categoria, ignoreCase = true)
            val coincideTexto = query.isBlank() || prod.nombre.contains(query, ignoreCase = true) || prod.descripcion.contains(query, ignoreCase = true)
            coincideCat && coincideTexto
        }
    }
}