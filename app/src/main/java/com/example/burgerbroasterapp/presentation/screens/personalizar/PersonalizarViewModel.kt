package com.example.burgerbroasterapp.presentation.screens.personalizar

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.burgerbroasterapp.domain.usecase.GetPersonalizacionUseCase
import com.example.burgerbroasterapp.presentation.event.UiEvent
import com.example.burgerbroasterapp.presentation.event.UiEventBus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PersonalizarViewModel @Inject constructor(
    private val getPersonalizacionUseCase: GetPersonalizacionUseCase,
    private val uiEventBus: UiEventBus,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val productoId: String = savedStateHandle.get<String>("productoId") ?: "1"

    private val _uiState = MutableStateFlow(PersonalizarUiState())
    val uiState: StateFlow<PersonalizarUiState> = _uiState.asStateFlow()

    val events = uiEventBus.events

    init {
        cargarProducto(productoId)
    }

    private fun cargarProducto(productoId: String) {
        viewModelScope.launch {
            getPersonalizacionUseCase(productoId)
                .catch { e ->
                    _uiState.update { it.copy(isLoading = false, error = e.message) }
                }
                .collect { producto ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            producto = producto,
                            error = null
                        )
                    }
                }
        }
    }

    fun seleccionarPuntoCarne(id: String) {
        _uiState.update { state ->
            val actual = state.producto ?: return@update state
            state.copy(
                producto = actual.copy(
                    puntosCarne = actual.puntosCarne.map { it.copy(seleccionado = it.id == id) }
                )
            )
        }
    }

    fun alternarIngrediente(id: String) {
        _uiState.update { state ->
            val actual = state.producto ?: return@update state
            state.copy(
                producto = actual.copy(
                    ingredientes = actual.ingredientes.map {
                        if (it.id == id) it.copy(seleccionado = !it.seleccionado) else it
                    }
                )
            )
        }
    }

    fun alternarCrema(id: String) {
        _uiState.update { state ->
            val actual = state.producto ?: return@update state
            state.copy(
                producto = actual.copy(
                    cremas = actual.cremas.map {
                        if (it.id == id) it.copy(seleccionado = !it.seleccionado) else it
                    }
                )
            )
        }
    }

    fun aumentarExtra(id: String) {
        _uiState.update { state ->
            val actual = state.producto ?: return@update state
            state.copy(
                producto = actual.copy(
                    extras = actual.extras.map {
                        if (it.id == id && it.cantidad < 5) it.copy(cantidad = it.cantidad + 1) else it
                    }
                )
            )
        }
    }

    fun disminuirExtra(id: String) {
        _uiState.update { state ->
            val actual = state.producto ?: return@update state
            state.copy(
                producto = actual.copy(
                    extras = actual.extras.map {
                        if (it.id == id && it.cantidad > 0) it.copy(cantidad = it.cantidad - 1) else it
                    }
                )
            )
        }
    }

    fun aumentarCantidad() {
        _uiState.update { state ->
            if (state.cantidad < 20) state.copy(cantidad = state.cantidad + 1) else state
        }
    }

    fun disminuirCantidad() {
        _uiState.update { state ->
            if (state.cantidad > 1) state.copy(cantidad = state.cantidad - 1) else state
        }
    }

    fun actualizarInstrucciones(texto: String) {
        _uiState.update { it.copy(instruccionesEspeciales = texto) }
    }

    fun agregarAlPedido() {
        val nombreProducto = _uiState.value.producto?.nombre ?: "Producto"
        viewModelScope.launch {
            uiEventBus.emit(UiEvent.ShowSnackbar("$nombreProducto agregado a tu bandeja"))
            uiEventBus.emit(UiEvent.NavigateBack)
        }
    }
}