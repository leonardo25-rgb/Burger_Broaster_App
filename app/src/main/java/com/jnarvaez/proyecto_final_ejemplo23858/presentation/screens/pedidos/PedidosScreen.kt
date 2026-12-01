package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.pedidos

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.PersonOutline
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.RoomService
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.common.CargandoScreen
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.common.MetaBadge
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BgDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BorderDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.CardDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.CardSurfaceDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.GreenSuccess
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextPrimary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextSecondary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.YellowLight
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.YellowPrimary
import java.util.Locale

@Composable
fun PedidosScreen(
    onRepetirPedido: () -> Unit,
    viewModel: PedidosViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.cargarPedidos()
    }

    if (state.estaCargando) {
        CargandoScreen()
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BgDark)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = CardDark,
                border = BorderStroke(1.dp, BorderDark),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(modifier = Modifier.padding(4.dp)) {
                    val tabs = listOf("• Pedido Activo (1)", "Historial de Pedidos")
                    tabs.forEachIndexed { index, titulo ->
                        val activo = state.tabActivo == index
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (activo) YellowPrimary else CardDark,
                            modifier = Modifier
                                .weight(1f)
                                .clickable { viewModel.onTabChange(index) }
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(vertical = 10.dp)
                            ) {
                                Text(
                                    text = titulo,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (activo) BgDark else TextSecondary
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = CardDark,
                border = BorderStroke(1.dp, BorderDark),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.NotificationsActive, contentDescription = null, tint = YellowPrimary, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Notificaciones activadas: Te avisaremos...",
                        fontSize = 12.sp,
                        color = TextPrimary,
                        modifier = Modifier.weight(1f)
                    )
                    Text(text = "Configurar", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = YellowPrimary)
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            state.pedidoActivo?.let { pedido ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CardDark),
                    border = BorderStroke(1.dp, BorderDark),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column {
                                Text(text = "TU CÓDIGO DE RECOJO", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TextSecondary)
                                Text(text = pedido.codigoRecojo, fontSize = 32.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                            }
                            MetaBadge(
                                text = "EN PREPARACIÓN",
                                backgroundColor = YellowPrimary.copy(alpha = 0.25f),
                                textColor = YellowPrimary
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = CardSurfaceDark,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.PersonOutline, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Column {
                                        Text(text = "Cliente", fontSize = 10.sp, color = TextSecondary)
                                        Text(text = pedido.nombreCliente, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                                    }
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.AccessTime, contentDescription = null, tint = YellowPrimary, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Column(horizontalAlignment = Alignment.End) {
                                        Text(text = "Espera aprox.", fontSize = 10.sp, color = TextSecondary)
                                        Text(text = pedido.tiempoEspera, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = YellowPrimary)
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "PROGRESO EN COCINA", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextSecondary)
                            Text(text = "Paso 2 de 3", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = YellowPrimary)
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceAround,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(38.dp)
                                        .background(YellowPrimary, CircleShape)
                                ) {
                                    Icon(Icons.Default.Check, contentDescription = null, tint = BgDark, modifier = Modifier.size(20.dp))
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(text = "Recibido", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                                Text(text = pedido.horaCreacion, fontSize = 10.sp, color = TextSecondary)
                            }

                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(44.dp)
                                        .background(YellowLight.copy(alpha = 0.25f), CircleShape)
                                ) {
                                    Icon(Icons.Default.Restaurant, contentDescription = null, tint = YellowLight, modifier = Modifier.size(22.dp))
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(text = "En sartén", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = YellowLight)
                                Text(text = "19:44", fontSize = 10.sp, color = YellowLight)
                            }

                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(38.dp)
                                        .background(CardSurfaceDark, CircleShape)
                                ) {
                                    Icon(Icons.Default.RoomService, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(18.dp))
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(text = "¡Listo!", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextSecondary)
                                Text(text = "Pendiente", fontSize = 10.sp, color = TextSecondary)
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                        HorizontalDivider(color = BorderDark)
                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { viewModel.toggleDetalle() },
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Ver detalle del pedido (${pedido.items.size} productos)",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                            Icon(
                                imageVector = if (state.detalleExpandido) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                contentDescription = null,
                                tint = TextSecondary
                            )
                        }

                        if (state.detalleExpandido) {
                            Spacer(modifier = Modifier.height(8.dp))
                            pedido.items.forEach { item ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 3.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(text = "${item.cantidad}x ${item.producto.nombre}", fontSize = 12.sp, color = TextSecondary)
                                    Text(
                                        text = String.format(Locale.US, "S/ %.2f", item.subtotal),
                                        fontSize = 12.sp,
                                        color = YellowPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = CardDark),
                border = BorderStroke(1.dp, BorderDark),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(36.dp)
                            .background(YellowPrimary.copy(alpha = 0.2f), CircleShape)
                    ) {
                        Icon(Icons.Default.Campaign, contentDescription = null, tint = YellowPrimary, modifier = Modifier.size(18.dp))
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(text = "¿Cómo recoger tu orden?", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Cuando tu código #B-073 aparezca en pantalla o tu estado marque \"¡Listo!\", acércate al mostrador central con tu nombre para retirar tu pedido recién salido del fuego.",
                            fontSize = 12.sp,
                            color = TextSecondary,
                            lineHeight = 16.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = viewModel::descargarTicket,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, BorderDark),
                    colors = ButtonDefaults.outlinedButtonColors(containerColor = CardDark, contentColor = TextPrimary),
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                ) {
                    Icon(Icons.Default.Download, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "Descargar Ticket", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }

                OutlinedButton(
                    onClick = {},
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, BorderDark),
                    colors = ButtonDefaults.outlinedButtonColors(containerColor = CardDark, contentColor = TextPrimary),
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                ) {
                    Icon(Icons.Default.SupportAgent, contentDescription = null, tint = YellowLight, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "Ayuda / Soporte", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.History, contentDescription = null, tint = YellowPrimary, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "Pedidos Anteriores", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                }
                Text(text = "Últimos 30 días", fontSize = 11.sp, color = TextSecondary)
            }

            Spacer(modifier = Modifier.height(10.dp))

            state.historialPedidos.forEach { anterior ->
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = CardDark),
                    border = BorderStroke(1.dp, BorderDark),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = anterior.codigoRecojo, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                            Text(
                                text = String.format(Locale.US, "S/ %.2f", anterior.total),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = TextPrimary
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "2x Salchipapa Clásica, 1x Broaster Pierna", fontSize = 12.sp, color = TextSecondary)
                        Text(text = anterior.horaCreacion, fontSize = 11.sp, color = TextSecondary)
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = GreenSuccess, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(text = "Completado", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = GreenSuccess)
                            }
                            Button(
                                onClick = onRepetirPedido,
                                shape = CircleShape,
                                colors = ButtonDefaults.buttonColors(containerColor = YellowPrimary, contentColor = BgDark),
                                modifier = Modifier.height(32.dp)
                            ) {
                                Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(text = "Repetir Pedido", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}