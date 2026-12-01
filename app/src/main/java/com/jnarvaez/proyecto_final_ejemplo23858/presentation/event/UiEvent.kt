package com.jnarvaez.proyecto_final_ejemplo23858.presentation.event

import com.jnarvaez.proyecto_final_ejemplo23858.presentation.common.SnackbarTipo

interface UiEvent {
    data class mostrarSnackbar(val mensaje: String, val tipo: SnackbarTipo) : UiEvent
}