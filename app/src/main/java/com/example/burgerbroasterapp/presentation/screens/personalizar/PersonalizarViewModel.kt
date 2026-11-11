package com.example.burgerbroasterapp.presentation.screens.personalizar

import androidx.lifecycle.ViewModel
import com.example.burgerbroasterapp.data.repository.obtenerConfiguracionProducto
import com.example.burgerbroasterapp.data.repository.obtenerCremasBase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class PersonalizarViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(PersonalizarUiState())
    val uiState: StateFlow<PersonalizarUiState> = _uiState.asStateFlow()

    fun cargarProducto(productoId: String) {
        val config = obtenerConfiguracionProducto(productoId)
        val cremas = obtenerCremasBase()

        _uiState.update { currentState ->
            currentState.copy(
                config = config,
                opcionUnicaSeleccionada = config.opcionUnicaDefecto,
                ingredientesState = config.ingredientes,
                cremasState = cremas,
                adicionalesState = config.adicionales,
                isLoading = false
            )
        }
    }

    fun incrementarCantidad() {
        _uiState.update { it.copy(cantidadProducto = it.cantidadProducto + 1) }
    }

    fun decrementarCantidad() {
        _uiState.update {
            if (it.cantidadProducto > 1) it.copy(cantidadProducto = it.cantidadProducto - 1) else it
        }
    }

    fun seleccionarOpcionUnica(opcionNombre: String) {
        _uiState.update { it.copy(opcionUnicaSeleccionada = opcionNombre) }
    }

    fun toggleIngrediente(id: String) {
        _uiState.update { currentState ->
            val actualizados = currentState.ingredientesState.map {
                if (it.id == id) it.copy(seleccionada = !it.seleccionada) else it
            }
            currentState.copy(ingredientesState = actualizados)
        }
    }

    fun toggleCrema(id: String) {
        _uiState.update { currentState ->
            val actualizadas = currentState.cremasState.map {
                if (it.id == id) it.copy(seleccionada = !it.seleccionada) else it
            }
            currentState.copy(cremasState = actualizadas)
        }
    }

    fun incrementarAdicional(id: String) {
        _uiState.update { currentState ->
            val actualizados = currentState.adicionalesState.map {
                if (it.id == id) it.copy(cantidad = it.cantidad + 1) else it
            }
            currentState.copy(adicionalesState = actualizados)
        }
    }

    fun decrementarAdicional(id: String) {
        _uiState.update { currentState ->
            val actualizados = currentState.adicionalesState.map {
                if (it.id == id && it.cantidad > 0) it.copy(cantidad = it.cantidad - 1) else it
            }
            currentState.copy(adicionalesState = actualizados)
        }
    }

    fun actualizarInstrucciones(texto: String) {
        _uiState.update { it.copy(textoInstrucciones = texto) }
    }
}