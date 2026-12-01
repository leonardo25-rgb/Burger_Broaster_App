package com.jnarvaez.proyecto_final_ejemplo23858.domain.repository

import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.MetodoPago
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Usuario

interface AuthRepository {
    suspend fun iniciarSesion(correoOCelular: String, clave: String): Result<Usuario>
    suspend fun registrarUsuario(usuario: Usuario, clave: String): Result<Usuario>
    suspend fun continuarComoInvitado(): Result<Usuario>
    suspend fun obtenerUsuarioActual(): Usuario?
    suspend fun actualizarNombreMostrador(nuevoNombre: String): Result<Usuario>
    suspend fun obtenerMetodosPago(): Result<List<MetodoPago>>
    suspend fun agregarMetodoPago(metodo: MetodoPago): Result<List<MetodoPago>>
    suspend fun cerrarSesion()
}