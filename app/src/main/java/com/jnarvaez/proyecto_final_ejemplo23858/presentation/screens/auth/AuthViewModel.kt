package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Usuario
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.AuthRepository
import com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase.IniciarSesionUseCase
import com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase.RegistrarUsuarioUseCase
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.common.SnackbarTipo
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.event.UiEvent
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.event.UiEventBus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val iniciarSesionUseCase: IniciarSesionUseCase,
    private val registrarUsuarioUseCase: RegistrarUsuarioUseCase,
    private val authRepository: AuthRepository,
    private val eventBus: UiEventBus
) : ViewModel() {

    private val _authState = MutableStateFlow(AuthUiState())
    val authState = _authState.asStateFlow()

    fun onCorreoOCelularChange(value: String) = _authState.update { it.copy(correoOCelular = value) }
    fun onClaveLoginChange(value: String) = _authState.update { it.copy(claveLogin = value) }
    fun toggleClaveLoginVisible() = _authState.update { it.copy(claveLoginVisible = !it.claveLoginVisible) }

    fun onNombreCompletoChange(value: String) = _authState.update { it.copy(nombreCompleto = value) }
    fun onCelularRegistroChange(value: String) = _authState.update { it.copy(celularRegistro = value) }
    fun onCorreoRegistroChange(value: String) = _authState.update { it.copy(correoRegistro = value) }
    fun onClaveRegistroChange(value: String) = _authState.update { it.copy(claveRegistro = value) }
    fun toggleClaveRegistroVisible() = _authState.update { it.copy(claveRegistroVisible = !it.claveRegistroVisible) }
    fun onAceptaTerminosChange(value: Boolean) = _authState.update { it.copy(aceptaTerminos = value) }

    fun abrirSelectorOAuth(proveedor: String) {
        _authState.update { it.copy(proveedorOAuthActivo = proveedor) }
    }

    fun cerrarSelectorOAuth() {
        _authState.update { it.copy(proveedorOAuthActivo = null) }
    }

    fun confirmarCuentaOAuth(
        nombre: String,
        correo: String,
        proveedor: String,
        onClienteSuccess: () -> Unit
    ) {
        _authState.update { it.copy(proveedorOAuthActivo = null, estaCargando = true) }
        viewModelScope.launch {
            delay(700)
            val usuarioOAuth = Usuario(
                nombreCompleto = nombre,
                celular = "999 888 777",
                correo = correo
            )
            registrarUsuarioUseCase(usuarioOAuth, "oauth_${proveedor.lowercase()}")
                .onSuccess {
                    _authState.update { it.copy(estaCargando = false) }
                    eventBus.lanzarEvento(
                        UiEvent.mostrarSnackbar("Conectado con $proveedor ($correo)", SnackbarTipo.SUCCESS)
                    )
                    onClienteSuccess()
                }
                .onFailure {
                    _authState.update { it.copy(estaCargando = false) }
                }
        }
    }

    fun iniciarSesion(onClienteSuccess: () -> Unit, onAdminSuccess: () -> Unit) {
        val state = _authState.value
        if (state.correoOCelular.isBlank() || state.claveLogin.isBlank()) {
            viewModelScope.launch {
                eventBus.lanzarEvento(UiEvent.mostrarSnackbar("Completa correo y contraseña", SnackbarTipo.ERROR))
            }
            return
        }

        viewModelScope.launch {
            _authState.update { it.copy(estaCargando = true) }
            iniciarSesionUseCase(state.correoOCelular, state.claveLogin)
                .onSuccess { usuario ->
                    _authState.update { it.copy(estaCargando = false) }
                    eventBus.lanzarEvento(UiEvent.mostrarSnackbar("Bienvenido ${usuario.nombreCompleto}", SnackbarTipo.SUCCESS))
                    if (usuario.rol == "ADMIN") {
                        onAdminSuccess()
                    } else {
                        onClienteSuccess()
                    }
                }
                .onFailure { error ->
                    _authState.update { it.copy(estaCargando = false) }
                    eventBus.lanzarEvento(UiEvent.mostrarSnackbar(error.message ?: "Error al iniciar sesión", SnackbarTipo.ERROR))
                }
        }
    }

    fun continuarComoInvitado(onClienteSuccess: () -> Unit) {
        viewModelScope.launch {
            _authState.update { it.copy(estaCargando = true) }
            authRepository.continuarComoInvitado()
                .onSuccess {
                    _authState.update { it.copy(estaCargando = false) }
                    onClienteSuccess()
                }
                .onFailure {
                    _authState.update { it.copy(estaCargando = false) }
                }
        }
    }

    fun registrarCuenta(onRegistroSuccess: () -> Unit) {
        val state = _authState.value
        if (state.nombreCompleto.isBlank() || state.celularRegistro.isBlank() || state.correoRegistro.isBlank() || state.claveRegistro.length < 8) {
            viewModelScope.launch {
                eventBus.lanzarEvento(UiEvent.mostrarSnackbar("Completa todos los campos (mínimo 8 caracteres)", SnackbarTipo.ERROR))
            }
            return
        }
        if (!state.aceptaTerminos) {
            viewModelScope.launch {
                eventBus.lanzarEvento(UiEvent.mostrarSnackbar("Debes aceptar los Términos y Condiciones", SnackbarTipo.WARNING))
            }
            return
        }

        val nuevoUsuario = Usuario(
            nombreCompleto = state.nombreCompleto,
            celular = state.celularRegistro,
            correo = state.correoRegistro
        )

        viewModelScope.launch {
            _authState.update { it.copy(estaCargando = true) }
            registrarUsuarioUseCase(nuevoUsuario, state.claveRegistro)
                .onSuccess {
                    _authState.update { it.copy(estaCargando = false) }
                    eventBus.lanzarEvento(UiEvent.mostrarSnackbar("Cuenta creada con éxito", SnackbarTipo.SUCCESS))
                    onRegistroSuccess()
                }
                .onFailure { error ->
                    _authState.update { it.copy(estaCargando = false) }
                    eventBus.lanzarEvento(UiEvent.mostrarSnackbar(error.message ?: "Error al registrar", SnackbarTipo.ERROR))
                }
        }
    }
}