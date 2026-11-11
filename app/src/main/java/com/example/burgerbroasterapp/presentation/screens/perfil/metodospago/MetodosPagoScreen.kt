package com.example.burgerbroasterapp.presentation.screens.perfil.metodospago

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.burgerbroasterapp.R

private val Fondo = Color(0xFF121212)
private val Superficie = Color(0xFF242424)
private val Amarillo = Color(0xFFFFC107)
private val TextoPrincipal = Color.White
private val TextoSecundario = Color(0xFFBDBDBD)

private data class MetodoPagoItem(
    val nombre: String,
    val descripcion: String,
    @param:DrawableRes val logoResId: Int,
    val activo: Boolean = false
)

@Composable
fun MetodosPagoScreen() {
    var mostrarDialogo by remember { mutableStateOf(false) }

    var metodos by remember {
        mutableStateOf(emptyList<MetodoPagoItem>())
    }

    var menusAbiertos by remember {
        mutableStateOf(emptySet<String>())
    }

    val opcionesPago = listOf(
        Triple("Yape", R.drawable.yape, "Paga usando tu aplicación Yape"),
        Triple("Plin", R.drawable.plin, "Paga usando tu aplicación Plin"),
        Triple("Tarjeta", R.drawable.tarjetas, "Paga con tarjeta de crédito o débito")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fondo)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Text(
            text = "Tus Métodos de Pago",
            color = TextoPrincipal,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(15.dp))

        if (metodos.isEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Superficie)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Todavía no tienes métodos de pago",
                        color = TextoPrincipal,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Agrega Yape, Plin o una tarjeta para comenzar.",
                        color = TextoSecundario,
                        fontSize = 13.sp
                    )
                }
            }
        } else {
            metodos.forEach { metodo ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Superficie)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(15.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = metodo.logoResId),
                            contentDescription = metodo.nombre,
                            modifier = Modifier.size(48.dp),
                            contentScale = ContentScale.Fit
                        )

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = metodo.nombre,
                                color = TextoPrincipal,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = metodo.descripcion,
                                color = TextoSecundario,
                                fontSize = 12.sp
                            )
                            Spacer(modifier = Modifier.height(5.dp))
                            Text(
                                text = if (metodo.activo) "Activo" else "Inactivo",
                                color = if (metodo.activo) Amarillo else TextoSecundario,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Box {
                            IconButton(
                                onClick = { menusAbiertos = menusAbiertos + metodo.nombre }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.MoreVert,
                                    contentDescription = "Opciones",
                                    tint = TextoPrincipal
                                )
                            }

                            DropdownMenu(
                                expanded = metodo.nombre in menusAbiertos,
                                onDismissRequest = { menusAbiertos = menusAbiertos - metodo.nombre }
                            ) {
                                DropdownMenuItem(
                                    text = { Text(if (metodo.activo) "Desactivar" else "Activar") },
                                    onClick = {
                                        metodos = metodos.map {
                                            it.copy(activo = it.nombre == metodo.nombre && !metodo.activo)
                                        }
                                        menusAbiertos = menusAbiertos - metodo.nombre
                                    }
                                )
                                DropdownMenuItem(
                                    text = { Text("Eliminar") },
                                    onClick = {
                                        metodos = metodos.filterNot { it.nombre == metodo.nombre }
                                        menusAbiertos = menusAbiertos - metodo.nombre
                                    }
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Button(
            onClick = { mostrarDialogo = true },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Amarillo,
                contentColor = Color.Black
            )
        ) {
            Text(
                text = "Agregar Método de Pago",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }

    if (mostrarDialogo) {
        AlertDialog(
            onDismissRequest = { mostrarDialogo = false },
            containerColor = Superficie,
            title = {
                Text(
                    text = "Selecciona un método",
                    color = TextoPrincipal,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    opcionesPago.forEach { opcion ->
                        val yaAgregado = metodos.any { it.nombre == opcion.first }

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = Fondo),
                            onClick = {
                                if (!yaAgregado) {
                                    val activarEste = metodos.none { it.activo }
                                    metodos = metodos + MetodoPagoItem(
                                        nombre = opcion.first,
                                        descripcion = opcion.third,
                                        logoResId = opcion.second,
                                        activo = activarEste
                                    )
                                }
                                mostrarDialogo = false
                            }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Image(
                                    painter = painterResource(id = opcion.second),
                                    contentDescription = opcion.first,
                                    modifier = Modifier.size(42.dp),
                                    contentScale = ContentScale.Fit
                                )
                                Spacer(modifier = Modifier.width(14.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = opcion.first,
                                        color = TextoPrincipal,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = if (yaAgregado) "Ya agregado" else opcion.third,
                                        color = TextoSecundario,
                                        fontSize = 12.sp
                                    )
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { mostrarDialogo = false }) {
                    Text(text = "Cerrar", color = Amarillo)
                }
            }
        )
    }
}