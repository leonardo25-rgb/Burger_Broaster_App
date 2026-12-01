package com.jnarvaez.proyecto_final_ejemplo23858.domain.usecase

import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Usuario
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.AuthRepository
import javax.inject.Inject

class RegistrarUsuarioUseCase @Inject constructor(private val repository: AuthRepository) {
    suspend operator fun invoke(usuario: Usuario, clave: String): Result<Usuario> =
        repository.registrarUsuario(usuario, clave)
}