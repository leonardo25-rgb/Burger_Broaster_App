package com.jnarvaez.proyecto_final_ejemplo23858.presentation.common

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavHostController
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.event.UiEvent
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.event.UiEventBus
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BgDark
import kotlinx.coroutines.flow.collectLatest

@Composable
fun AppScaffold(
    navHostController: NavHostController,
    eventBus: UiEventBus,
    content: @Composable (PaddingValues) -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    var snackbarTipo by remember { mutableStateOf(SnackbarTipo.DEFAULT) }

    LaunchedEffect(Unit) {
        eventBus.eventos.collectLatest { evento ->
            when (evento) {
                is UiEvent.mostrarSnackbar -> {
                    snackbarTipo = evento.tipo
                    snackbarHostState.showSnackbar(evento.mensaje)
                }
            }
        }
    }

    Scaffold(
        containerColor = BgDark,
        snackbarHost = { SnackbarCustom(hostState = snackbarHostState, tipo = snackbarTipo) },
        topBar = { AppTopBar(navHostController) },
        bottomBar = { AppBottomBar(navHostController) }
    ) { paddingValues ->
        content(paddingValues)
    }
}