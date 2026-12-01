package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.favoritos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.ItemCarrito
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Producto
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.PedidoRepository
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
class FavoritosViewModel @Inject constructor(
    private val getProductosUseCase: GetProductosUseCase,
    private val toggleFavoritoUseCase: ToggleFavoritoUseCase,
    private val pedidoRepository: PedidoRepository,
    private val eventBus: UiEventBus
) : ViewModel() {

    private val _state = MutableStateFlow(FavoritosUiState())
    val state = _state.asStateFlow()

    init {
        cargarFavoritos()
    }

    fun cargarFavoritos() {
        viewModelScope.launch {
            _state.update { it.copy(estaCargando = true) }
            getProductosUseCase()
                .onSuccess { productos ->
                    val favs = productos.filter { it.esFavorito }
                    _state.update { state ->
                        state.copy(
                            allFavoritos = favs,
                            filteredFavoritos = filtrar(favs, state.categoriaSeleccionada, state.query),
                            estaCargando = false
                        )
                    }
                }
                .onFailure {
                    _state.update { it.copy(estaCargando = false) }
                }
        }
    }

    fun onCategoriaSelect(cat: String) {
        _state.update { state ->
            state.copy(
                categoriaSeleccionada = cat,
                filteredFavoritos = filtrar(state.allFavoritos, cat, state.query)
            )
        }
    }

    fun onQueryChange(q: String) {
        _state.update { state ->
            state.copy(
                query = q,
                filteredFavoritos = filtrar(state.allFavoritos, state.categoriaSeleccionada, q)
            )
        }
    }

    fun quitarFavorito(id: String) {
        viewModelScope.launch {
            toggleFavoritoUseCase(id).onSuccess {
                cargarFavoritos()
                eventBus.lanzarEvento(UiEvent.mostrarSnackbar("Eliminado de favoritos", SnackbarTipo.INFO))
            }
        }
    }

    fun agregarRapido(producto: Producto) {
        pedidoRepository.agregarAlCarrito(
            ItemCarrito(
                id = "C-${System.currentTimeMillis()}",
                producto = producto,
                cantidad = 1,
                cremasSeleccionadas = listOf("Mayonesa casera", "Ají pollero tradicional"),
                adicionalesSeleccionados = emptyList(),
                instrucciones = "",
                subtotal = producto.precio
            )
        )
        viewModelScope.launch {
            eventBus.lanzarEvento(UiEvent.mostrarSnackbar("${producto.nombre} agregado a la bandeja", SnackbarTipo.SUCCESS))
        }
    }

    private fun filtrar(lista: List<Producto>, categoria: String, query: String): List<Producto> {
        return lista.filter { prod ->
            val matchCat = categoria == "Todos" || prod.categoria.equals(categoria, ignoreCase = true)
            val matchText = query.isBlank() || prod.nombre.contains(query, ignoreCase = true)
            matchCat && matchText
        }
    }
}