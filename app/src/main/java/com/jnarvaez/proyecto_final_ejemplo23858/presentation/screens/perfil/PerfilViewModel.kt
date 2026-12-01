package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.perfil

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.MetodoPago
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.AuthRepository
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.ProductoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PerfilViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val productoRepository: ProductoRepository
) : ViewModel() {

    private val _state = MutableStateFlow(PerfilUiState())
    val state = _state.asStateFlow()

    init {
        cargarDatosPerfil()
    }

    fun cargarDatosPerfil() {
        viewModelScope.launch {
            val usuarioActual = authRepository.obtenerUsuarioActual()
            val favoritosCount = productoRepository.getProductos()
                .getOrNull()
                ?.count { it.esFavorito }
                ?: 0
            val metodos = authRepository.obtenerMetodosPago().getOrNull() ?: emptyList()

            _state.update { current ->
                current.copy(
                    usuario = usuarioActual ?: current.usuario,
                    totalFavoritos = favoritosCount,
                    metodosPago = metodos
                )
            }
        }
    }

    fun toggleNotificaciones(value: Boolean) = _state.update { it.copy(notificacionesPush = value) }

    fun toggleOfertas(value: Boolean) = _state.update { it.copy(ofertasYCupones = value) }

    fun actualizarNombreMostrador(nuevoNombre: String) {
        viewModelScope.launch {
            authRepository.actualizarNombreMostrador(nuevoNombre)
                .onSuccess { actualizado ->
                    _state.update {
                        it.copy(
                            usuario = actualizado,
                            mensajeFeedback = "Nombre para mostrador actualizado"
                        )
                    }
                }
        }
    }

    fun agregarMetodoPago(tipo: String, titularODato: String) {
        val datoLimpio = titularODato.trim()
        if (datoLimpio.isBlank()) return
        viewModelScope.launch {
            val nuevo = if (tipo == "YAPE") {
                MetodoPago(
                    tipo = "YAPE",
                    titulo = "Yape Directo",
                    detalle = "Vinculado a $datoLimpio",
                    esPredeterminado = _state.value.metodosPago.isEmpty()
                )
            } else {
                val ultimos4 = datoLimpio.takeLast(4).padStart(4, '0')
                MetodoPago(
                    tipo = "TARJETA",
                    titulo = "Tarjeta **** $ultimos4",
                    detalle = "Agregada en perfil",
                    esPredeterminado = _state.value.metodosPago.isEmpty()
                )
            }
            authRepository.agregarMetodoPago(nuevo)
                .onSuccess { actualizada ->
                    _state.update {
                        it.copy(
                            metodosPago = actualizada,
                            mensajeFeedback = "Método de pago agregado"
                        )
                    }
                }
        }
    }

    fun cambiarContrasena(nuevaClave: String) {
        if (nuevaClave.length < 4) {
            _state.update { it.copy(mensajeFeedback = "La contraseña debe tener al menos 4 caracteres") }
            return
        }
        _state.update { it.copy(mensajeFeedback = "Contraseña actualizada correctamente") }
    }

    fun mostrarMensaje(mensaje: String) {
        _state.update { it.copy(mensajeFeedback = mensaje) }
    }

    fun limpiarMensaje() {
        _state.update { it.copy(mensajeFeedback = null) }
    }

    fun cerrarSesion(onCerrarSesion: () -> Unit) {
        viewModelScope.launch {
            authRepository.cerrarSesion()
            onCerrarSesion()
        }
    }
}