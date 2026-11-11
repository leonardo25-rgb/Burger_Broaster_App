package com.example.burgerbroasterapp.presentation.screens.estado

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.RoomService
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.burgerbroasterapp.presentation.common.HistorialPedidoCard
import com.example.burgerbroasterapp.ui.theme.CreamSand
import com.example.burgerbroasterapp.ui.theme.DarkBackground
import com.example.burgerbroasterapp.ui.theme.PrimaryYellow
import com.example.burgerbroasterapp.ui.theme.SurfaceDark
import com.example.burgerbroasterapp.ui.theme.TertiaryOrange
import com.example.burgerbroasterapp.ui.theme.VibrantCoral

@Composable
fun EstadoPedidoScreen(
    codigo: String = "#B-073",
    cliente: String = "Carlos Mendoza",
    espera: String = "8 - 12 min",
    pasoActual: Int = 2,
    productos: List<String> = listOf(
        "1x Hamburguesa Royal Clásica",
        "1x Combo 1/4 Pollo Broaster Crujiente"
    ),
    onDescargarTicket: () -> Unit = {},
    onAyuda: () -> Unit = {}
) {
    // Estado para controlar las pestañas internas: 0 = Pedido Activo, 1 = Historial Anterior
    var pestaniaSeleccionada by remember { mutableIntStateOf(0) }
    var expandidoDetalle by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
            .padding(top = 16.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Selector de pestañas internas dinámico (Punto visible solo en la pestaña activa)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(SurfaceDark)
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            // Pestaña 0: Pedido Activo (1)
            Button(
                onClick = { pestaniaSeleccionada = 0 },
                modifier = Modifier.weight(1f).height(42.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (pestaniaSeleccionada == 0) PrimaryYellow else Color.Transparent,
                    contentColor = if (pestaniaSeleccionada == 0) Color.Black else Color.Gray
                ),
                contentPadding = PaddingValues(horizontal = 8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (pestaniaSeleccionada == 0) {
                        Surface(
                            color = Color.Black,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.size(8.dp) // Tamaño del punto ajustado
                        ) {}
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                    Text(
                        text = "Pedido Activo (1)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }

            // Pestaña 1: Historial Anterior
            Button(
                onClick = { pestaniaSeleccionada = 1 },
                modifier = Modifier.weight(1f).height(42.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (pestaniaSeleccionada == 1) PrimaryYellow else Color.Transparent,
                    contentColor = if (pestaniaSeleccionada == 1) Color.Black else Color.Gray
                ),
                contentPadding = PaddingValues(horizontal = 8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (pestaniaSeleccionada == 1) {
                        Surface(
                            color = Color.Black,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.size(8.dp) // Tamaño del punto ajustado
                        ) {}
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                    Text(
                        text = "Historial Anterior",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }

        // 2. Contenido condicional según la pestaña seleccionada
        if (pestaniaSeleccionada == 0) {
            // --- VISTA DE PEDIDO ACTIVO ---
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = SurfaceDark),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column {
                            Text("TU CÓDIGO DE RECOJO", color = TertiaryOrange, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            Text(codigo, color = CreamSand, fontSize = 38.sp, fontWeight = FontWeight.ExtraBold)
                        }
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(TertiaryOrange.copy(alpha = 0.2f))
                                .padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = TertiaryOrange,
                                shape = RoundedCornerShape(50),
                                modifier = Modifier.size(6.dp)
                            ) {}
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "EN PREPARACIÓN",
                                color = TertiaryOrange,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    // Cliente y espera
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(DarkBackground)
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier.size(38.dp).clip(CircleShape).background(PrimaryYellow.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Person, contentDescription = null, tint = PrimaryYellow)
                            }
                            Spacer(Modifier.width(10.dp))
                            Column {
                                Text("Cliente", color = Color.Gray, fontSize = 12.sp)
                                Text(cliente, color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(horizontalAlignment = Alignment.End) {
                                Text("Espera aprox.", color = Color.Gray, fontSize = 12.sp)
                                Text(espera, color = PrimaryYellow, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                            }
                            Spacer(Modifier.width(10.dp))
                            Box(
                                modifier = Modifier.size(38.dp).clip(CircleShape).background(PrimaryYellow.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Schedule, contentDescription = null, tint = PrimaryYellow)
                            }
                        }
                    }

                    // Progreso en cocina
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("PROGRESO EN COCINA", color = Color.Gray, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Text("Paso $pasoActual de 3", color = PrimaryYellow, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }

                    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
                        // Paso 1
                        Column(modifier = Modifier.width(72.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                modifier = Modifier.size(46.dp).clip(CircleShape).background(if (1 < pasoActual) PrimaryYellow else TertiaryOrange),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Check, contentDescription = null, tint = Color.Black)
                            }
                            Spacer(Modifier.height(6.dp))
                            Text("Recibido", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            Text("19:42", color = Color.Gray, fontSize = 12.sp)
                        }
                        Box(modifier = Modifier.weight(1f).padding(top = 22.dp).height(2.dp).background(if (pasoActual > 1) PrimaryYellow else Color(0xFF3A3A3A)))

                        // Paso 2
                        Column(modifier = Modifier.width(72.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                modifier = Modifier.size(46.dp).clip(CircleShape).background(if (pasoActual == 2) TertiaryOrange else Color(0xFF3A3A3A)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Restaurant, contentDescription = null, tint = if (2 <= pasoActual) Color.Black else Color.Gray)
                            }
                            Spacer(Modifier.height(6.dp))
                            Text("En sartén", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            Text("19:44", color = PrimaryYellow, fontSize = 12.sp)
                        }
                        Box(modifier = Modifier.weight(1f).padding(top = 22.dp).height(2.dp).background(if (pasoActual > 2) PrimaryYellow else Color(0xFF3A3A3A)))

                        // Paso 3
                        Column(modifier = Modifier.width(72.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                modifier = Modifier.size(46.dp).clip(CircleShape).background(Color(0xFF3A3A3A)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.RoomService, contentDescription = null, tint = Color.Gray)
                            }
                            Spacer(Modifier.height(6.dp))
                            Text("¡Listo!", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            Text("Pendiente", color = Color.Gray, fontSize = 12.sp)
                        }
                    }

                    HorizontalDivider(color = Color.Gray.copy(alpha = 0.3f))

                    // Detalle desplegable con icono de hamburguesa a la izquierda
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { expandidoDetalle = !expandidoDetalle },
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Fastfood, // Icono de hamburguesa/comida rápida
                                contentDescription = null,
                                tint = PrimaryYellow,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = "Ver detalle del pedido (${productos.size} productos)",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }

                        Icon(
                            imageVector = if (expandidoDetalle) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                            contentDescription = null,
                            tint = Color.Gray
                        )
                    }
                    if (expandidoDetalle) {
                        Column(
                            modifier = Modifier.padding(top = 4.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            productos.forEach { Text("• $it", color = Color.Gray, fontSize = 13.sp) }
                        }
                    }
                }
            }

            // Tarjeta de Instrucciones
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = SurfaceDark),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
                    Box(
                        modifier = Modifier.size(38.dp).clip(CircleShape).background(PrimaryYellow.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Campaign, contentDescription = null, tint = PrimaryYellow)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("¿Cómo recoger tu orden?", color = Color.White, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "Cuando tu código $codigo aparezca en pantalla o tu estado marque \"¡Listo!\", " +
                                    "acércate al mostrador central con tu nombre para retirar tu pedido recién salido del fuego.",
                            color = CreamSand,
                            fontSize = 13.sp
                        )
                    }
                }
            }

            // Botones de acción inferiores
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onDescargarTicket,
                    modifier = Modifier.weight(1f).height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SurfaceDark, contentColor = Color.White)
                ) {
                    Icon(Icons.Default.Receipt, contentDescription = null, modifier = Modifier.size(18.dp), tint = CreamSand)
                    Spacer(Modifier.width(6.dp))
                    Text("Descargar Ticket", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }

                Button(
                    onClick = onAyuda,
                    modifier = Modifier.weight(1f).height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SurfaceDark, contentColor = Color.White)
                ) {
                    Icon(Icons.Default.SupportAgent, contentDescription = null, modifier = Modifier.size(18.dp), tint = VibrantCoral)
                    Spacer(Modifier.width(6.dp))
                    Text("Ayuda / Soporte", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
            }
        } else {
            // --- VISTA DE HISTORIAL ANTERIOR ---
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                HistorialPedidoCard(
                    codigo = "#A-108",
                    productos = "2x Broaster Pierna Gigante",
                    precio = "S/ 36.00",
                    fechaEstado = "Ayer, 20:15 hrs • Entregado en Mostrador",
                    onRepetirPedido = {}
                )

                HistorialPedidoCard(
                    codigo = "#A-042",
                    productos = "1x Salchipapa Clásica + Gaseosa",
                    precio = "S/ 18.50",
                    fechaEstado = "14 Feb 2025 • Entregado",
                    onRepetirPedido = {}
                )
            }
        }
    }
}