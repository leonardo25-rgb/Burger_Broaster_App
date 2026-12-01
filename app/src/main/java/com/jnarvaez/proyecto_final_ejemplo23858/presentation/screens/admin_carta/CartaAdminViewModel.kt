package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.admin_carta

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jnarvaez.proyecto_final_ejemplo23858.R
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Producto
import com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase.ActualizarProductoUseCase
import com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase.GetProductoUseCase
import com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase.GetProductosUseCase
import com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase.InsertarProductoUseCase
import com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase.ToggleDisponibilidadUseCase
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
class CartaAdminViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getProductosUseCase: GetProductosUseCase,
    private val getProductoUseCase: GetProductoUseCase,
    private val insertarProductoUseCase: InsertarProductoUseCase,
    private val actualizarProductoUseCase: ActualizarProductoUseCase,
    private val toggleDisponibilidadUseCase: ToggleDisponibilidadUseCase,
    private val eventBus: UiEventBus
) : ViewModel() {

    private val _state = MutableStateFlow(CartaAdminUiState())
    val state = _state.asStateFlow()

    init {
        cargarProductos()
        val prodId: String? = savedStateHandle["id"]
        if (!prodId.isNullOrEmpty() && prodId != "{id}") {
            _state.update { it.copy(formId = prodId, estaEditando = true) }
            cargarProductoEdicion(prodId)
        }
    }

    fun cargarProductos() {
        viewModelScope.launch {
            _state.update { it.copy(estaCargando = true) }
            getProductosUseCase()
                .onSuccess { lista ->
                    _state.update { current ->
                        current.copy(
                            allProductos = lista,
                            filteredProductos = filtrar(lista, current.categoriaSeleccionada, current.query),
                            estaCargando = false
                        )
                    }
                }
                .onFailure {
                    _state.update { it.copy(estaCargando = false) }
                }
        }
    }

    private fun cargarProductoEdicion(id: String) {
        viewModelScope.launch {
            getProductoUseCase(id).onSuccess { prod ->
                _state.update {
                    it.copy(
                        formNombre = prod.nombre,
                        formDescripcion = prod.descripcion,
                        formPrecio = prod.precio.toString(),
                        formCategoria = prod.categoria,
                        formEtiqueta = prod.etiqueta,
                        formTiempo = prod.tiempoPreparacion,
                        formStock = prod.stock.toString()
                    )
                }
            }
        }
    }

    fun onCategoriaSelect(cat: String) {
        _state.update { current ->
            current.copy(
                categoriaSeleccionada = cat,
                filteredProductos = filtrar(current.allProductos, cat, current.query)
            )
        }
    }

    fun onQueryChange(q: String) {
        _state.update { current ->
            current.copy(
                query = q,
                filteredProductos = filtrar(current.allProductos, current.categoriaSeleccionada, q)
            )
        }
    }

    fun toggleDisponibilidad(id: String, disponible: Boolean) {
        viewModelScope.launch {
            toggleDisponibilidadUseCase(id, disponible).onSuccess {
                cargarProductos()
                val msg = if (disponible) "Producto activado en carta" else "Producto marcado como agotado"
                eventBus.lanzarEvento(UiEvent.mostrarSnackbar(msg, SnackbarTipo.INFO))
            }
        }
    }

    fun onFormNombreChange(v: String) = _state.update { it.copy(formNombre = v) }
    fun onFormDescripcionChange(v: String) = _state.update { it.copy(formDescripcion = v) }
    fun onFormPrecioChange(v: String) = _state.update { it.copy(formPrecio = v) }
    fun onFormCategoriaChange(v: String) = _state.update { it.copy(formCategoria = v) }
    fun onFormStockChange(v: String) = _state.update { it.copy(formStock = v) }

    fun guardarProducto(onSuccess: () -> Unit) {
        val s = _state.value
        val precio = s.formPrecio.toDoubleOrNull()
        val stock = s.formStock.toIntOrNull() ?: 15
        if (s.formNombre.isBlank() || precio == null || precio <= 0) {
            viewModelScope.launch {
                eventBus.lanzarEvento(UiEvent.mostrarSnackbar("Completa nombre y precio válido", SnackbarTipo.ERROR))
            }
            return
        }

        val img = when (s.formCategoria) {
            "Hamburguesas" -> R.drawable.hamburguesa_royal_clasica
            "Salchipapas" -> R.drawable.salchipapa_salvaje_mixta
            else -> R.drawable.combo_pollo_broaster_crujiente
        }

        val prod = Producto(
            id = s.formId.orEmpty(),
            nombre = s.formNombre,
            descripcion = s.formDescripcion.ifBlank { "Preparado al instante con ingredientes frescos." },
            precio = precio,
            categoria = s.formCategoria,
            etiqueta = s.formEtiqueta,
            tiempoPreparacion = s.formTiempo,
            detalleCorto = "Receta casa",
            imagenRes = img,
            disponible = stock > 0,
            stock = stock
        )

        viewModelScope.launch {
            val res = if (s.estaEditando) {
                actualizarProductoUseCase(s.formId!!, prod)
            } else {
                insertarProductoUseCase(prod)
            }
            res.onSuccess {
                eventBus.lanzarEvento(UiEvent.mostrarSnackbar("Carta actualizada con éxito", SnackbarTipo.SUCCESS))
                onSuccess()
            }
        }
    }

    private fun filtrar(lista: List<Producto>, cat: String, query: String): List<Producto> {
        return lista.filter { p ->
            val matchCat = cat == "Todas" || p.categoria.equals(cat, ignoreCase = true)
            val matchText = query.isBlank() || p.nombre.contains(query, ignoreCase = true)
            matchCat && matchText
        }
    }
}