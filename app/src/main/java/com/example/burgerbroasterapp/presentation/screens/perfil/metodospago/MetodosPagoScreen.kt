package com.example.burgerbroasterapp.presentation.screens.perfil.metodospago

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
    val logoResId: Int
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
        MetodoPagoItem("Yape", "", R.drawable.yape),
        MetodoPagoItem("Plin", "", R.drawable.plin),
        MetodoPagoItem("Tarjeta", "Paga con tarjeta de crédito o débito", R.drawable.tarjetas)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fondo)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Text(
            text = "Métodos de Pago",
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

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = metodo.nombre,
                                color = TextoPrincipal,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )

                            if (metodo.descripcion.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = metodo.descripcion,
                                    color = TextoSecundario,
                                    fontSize = 12.sp
                                )
                            }
                        }

                        Box {

                            IconButton(
                                onClick = {
                                    menusAbiertos = menusAbiertos + metodo.nombre
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.MoreVert,
                                    contentDescription = "Opciones",
                                    tint = TextoPrincipal
                                )
                            }

                            DropdownMenu(
                                expanded = metodo.nombre in menusAbiertos,
                                onDismissRequest = {
                                    menusAbiertos = menusAbiertos - metodo.nombre
                                }
                            ) {
                                DropdownMenuItem(
                                    text = {
                                        Text("Eliminar")
                                    },
                                    onClick = {
                                        metodos = metodos.filterNot {
                                            it.nombre == metodo.nombre
                                        }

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
            onClick = {
                mostrarDialogo = true
            },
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
            onDismissRequest = {
                mostrarDialogo = false
            },
            containerColor = Superficie,

            title = {
                Text(
                    text = "Selecciona un método",
                    color = TextoPrincipal,
                    fontWeight = FontWeight.Bold
                )
            },

            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {

                    opcionesPago.forEach { opcion ->

                        var yaAgregado = false

                        metodos.forEach { metodo ->
                            if (metodo.nombre == opcion.nombre) {
                                yaAgregado = true
                            }
                        }

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = Fondo),
                            onClick = {
                                if (!yaAgregado) {
                                    metodos = metodos + MetodoPagoItem(
                                        nombre = opcion.nombre,
                                        descripcion = opcion.descripcion,
                                        logoResId = opcion.logoResId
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
                                    painter = painterResource(id = opcion.logoResId),
                                    contentDescription = opcion.nombre,
                                    modifier = Modifier.size(42.dp),
                                    contentScale = ContentScale.Fit
                                )

                                Spacer(modifier = Modifier.width(14.dp))

                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Text(
                                        text = opcion.nombre,
                                        color = TextoPrincipal,
                                        fontWeight = FontWeight.Bold
                                    )

                                    if (yaAgregado) {
                                        Text(
                                            text = "Ya agregado",
                                            color = TextoSecundario,
                                            fontSize = 12.sp
                                        )
                                    } else if (opcion.descripcion.isNotEmpty()) {
                                        Text(
                                            text = opcion.descripcion,
                                            color = TextoSecundario,
                                            fontSize = 12.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            },

            confirmButton = {
                TextButton(
                    onClick = {
                        mostrarDialogo = false
                    }
                ) {
                    Text(
                        text = "Cerrar",
                        color = Amarillo
                    )
                }
            }
        )
    }
}
