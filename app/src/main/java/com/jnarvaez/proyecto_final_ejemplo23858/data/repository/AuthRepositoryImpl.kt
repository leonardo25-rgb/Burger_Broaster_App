package com.jnarvaez.proyecto_final_ejemplo23858.data.repository

import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.api.UsuarioApiService
import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto.ActualizarMetodosPagoRequestDto
import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto.LoginRequestDto
import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto.MetodoPagoDto
import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.dto.UsuarioDto
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.MetodoPago
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Usuario
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.AuthRepository
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val apiService: UsuarioApiService
) : AuthRepository {

    private var usuarioActual: Usuario? = null
    private val metodosPorUsuario = mutableMapOf<String, MutableList<MetodoPago>>()

    private fun claveUsuario(usuario: Usuario?): String {
        if (usuario == null) return "DEFAULT"
        return usuario.correo.ifBlank { usuario.id.ifBlank { "DEFAULT" } }
    }

    private fun MetodoPagoDto.toDomain(): MetodoPago {
        return MetodoPago(
            id = id ?: UUID.randomUUID().toString(),
            tipo = tipo ?: "YAPE",
            titulo = titulo ?: "",
            detalle = detalle ?: "",
            esPredeterminado = esPredeterminado ?: false
        )
    }

    private fun MetodoPago.toDto(): MetodoPagoDto {
        return MetodoPagoDto(
            id = id,
            tipo = tipo,
            titulo = titulo,
            detalle = detalle,
            esPredeterminado = esPredeterminado
        )
    }

    private fun UsuarioDto.toDomain(): Usuario {
        return Usuario(
            id = id ?: "",
            nombreCompleto = nombreCompleto ?: "Cliente",
            celular = celular ?: "",
            correo = correo ?: "",
            rol = rol ?: "CLIENTE"
        )
    }

    override suspend fun obtenerUsuarioActual(): Usuario? = usuarioActual

    override suspend fun actualizarNombreMostrador(nuevoNombre: String): Result<Usuario> {
        val actual = usuarioActual ?: return Result.failure(Exception("No hay sesión activa"))
        val limpio = nuevoNombre.trim()
        if (limpio.isBlank()) return Result.failure(Exception("Nombre vacío"))
        val actualizado = actual.copy(nombreCompleto = limpio)
        usuarioActual = actualizado
        return Result.success(actualizado)
    }

    override suspend fun obtenerMetodosPago(): Result<List<MetodoPago>> {
        val clave = claveUsuario(usuarioActual)
        return Result.success(metodosPorUsuario[clave]?.toList() ?: emptyList())
    }

    override suspend fun agregarMetodoPago(metodo: MetodoPago): Result<List<MetodoPago>> {
        val actual = usuarioActual ?: return Result.failure(Exception("No hay sesión activa"))
        val clave = claveUsuario(actual)
        val lista = metodosPorUsuario.getOrPut(clave) { mutableListOf() }
        val esPrimero = lista.isEmpty()
        val nuevo = metodo.copy(
            id = metodo.id.ifBlank { UUID.randomUUID().toString() },
            esPredeterminado = esPrimero || metodo.esPredeterminado
        )
        if (nuevo.esPredeterminado) {
            for (i in lista.indices) {
                lista[i] = lista[i].copy(esPredeterminado = false)
            }
        }
        val propuesta = lista + nuevo

        return try {
            val request = ActualizarMetodosPagoRequestDto(
                correo = actual.correo,
                metodosPago = propuesta.map { it.toDto() }
            )
            val response = apiService.actualizarMetodosPago(actual.id, request)
            val remotos = response.body()?.data?.metodosPago?.map { it.toDomain() }
            if (response.isSuccessful && remotos != null) {
                lista.clear()
                lista.addAll(remotos)
                Result.success(lista.toList())
            } else {
                lista.clear()
                lista.addAll(propuesta)
                Result.success(lista.toList())
            }
        } catch (e: Exception) {
            lista.clear()
            lista.addAll(propuesta)
            Result.success(lista.toList())
        }
    }

    override suspend fun iniciarSesion(correoOCelular: String, clave: String): Result<Usuario> {
        return try {
            val response = apiService.iniciarSesion(LoginRequestDto(correoOCelular, clave))
            val dto = response.body()?.data
            if (response.isSuccessful && dto != null) {
                val usuario = dto.toDomain()
                usuarioActual = usuario
                val metodosRemotos = dto.metodosPago?.map { it.toDomain() } ?: emptyList()
                metodosPorUsuario[claveUsuario(usuario)] = metodosRemotos.toMutableList()
                Result.success(usuario)
            } else {
                val mensaje = when (response.code()) {
                    404 -> "Usuario no encontrado. Regístrate primero."
                    401 -> "Contraseña incorrecta"
                    else -> "Error al iniciar sesión (${response.code()})"
                }
                Result.failure(Exception(mensaje))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Sin conexión con el servidor AWS"))
        }
    }

    override suspend fun registrarUsuario(usuario: Usuario, clave: String): Result<Usuario> {
        return try {
            val proveedor = when {
                clave.startsWith("oauth_google") -> "GOOGLE"
                clave.startsWith("oauth_apple") -> "APPLE"
                else -> "LOCAL"
            }
            val request = UsuarioDto(
                nombreCompleto = usuario.nombreCompleto,
                celular = usuario.celular,
                correo = usuario.correo,
                clave = clave,
                proveedor = proveedor
            )
            val response = apiService.registrarUsuario(request)
            val dto = response.body()?.data
            if (response.isSuccessful && dto != null) {
                val creado = dto.toDomain()
                usuarioActual = creado
                val metodosRemotos = dto.metodosPago?.map { it.toDomain() } ?: emptyList()
                metodosPorUsuario[claveUsuario(creado)] = metodosRemotos.toMutableList()
                Result.success(creado)
            } else {
                val mensaje = if (response.code() == 400) {
                    "Este correo ya está registrado"
                } else {
                    "Error al registrar cuenta (${response.code()})"
                }
                Result.failure(Exception(mensaje))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Sin conexión con el servidor AWS"))
        }
    }

    override suspend fun continuarComoInvitado(): Result<Usuario> {
        val invitado = Usuario(
            id = "USR-INVITADO",
            nombreCompleto = "Invitado Burger",
            celular = "999 000 000",
            correo = "invitado@burger.pe",
            rol = "CLIENTE"
        )
        usuarioActual = invitado
        return Result.success(invitado)
    }

    override suspend fun cerrarSesion() {
        usuarioActual = null
    }
}