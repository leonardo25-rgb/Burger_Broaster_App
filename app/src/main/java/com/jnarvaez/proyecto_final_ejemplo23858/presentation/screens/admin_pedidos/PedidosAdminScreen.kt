package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.admin_pedidos

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.RoomService
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.jnarvaez.proyecto_final_ejemplo23858.R
import com.jnarvaez.proyecto_final_ejemplo23858.domain.model.Pedido
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.common.CargandoScreen
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.common.MetaBadge
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BgDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BorderDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.CardDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.CardSurfaceDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.GreenDarkBg
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.GreenSuccess
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.InputDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.RedAccent
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.RedDarkBg
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextMuted
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextPrimary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextSecondary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.YellowLight
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.YellowPrimary
import java.util.Locale

@Composable
fun PedidosAdminScreen(
    viewModel: PedidosAdminViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.cargarPedidos()
    }

    if (state.estaCargando) {
        CargandoScreen()
    } else {
        val nuevosCount = state.allPedidos.count { it.estado == "NUEVO" }
        val cocinaCount = state.allPedidos.count { it.estado == "EN_COCINA" }
        val listosCount = state.allPedidos.count { it.estado == "LISTO" }
        val entregadosCount = state.allPedidos.count { it.estado == "ENTREGADO" }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(BgDark)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(top = 12.dp, bottom = 24.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CardDark),
                    border = BorderStroke(1.dp, BorderDark),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .background(if (state.localAbierto) YellowPrimary else RedAccent, CircleShape)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = if (state.localAbierto) "Local Abierto" else "Local Cerrado",
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = TextPrimary
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    MetaBadge(text = "EN VIVO", backgroundColor = CardSurfaceDark, textColor = YellowPrimary)
                                }
                                Text(
                                    text = "Recibiendo pedidos en mostrador y recojo",
                                    fontSize = 11.sp,
                                    color = TextSecondary
                                )
                            }
                            Switch(
                                checked = state.localAbierto,
                                onCheckedChange = viewModel::toggleLocalAbierto,
                                colors = SwitchDefaults.colors(checkedThumbColor = BgDark, checkedTrackColor = YellowPrimary)
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = CardSurfaceDark,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { viewModel.toggleSonido() }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.VolumeUp, contentDescription = null, tint = RedAccent, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Chime alto volumen activado",
                                    fontSize = 12.sp,
                                    color = TextPrimary,
                                    modifier = Modifier.weight(1f)
                                )
                                MetaBadge(
                                    text = if (state.sonidoActivo) "Sonido ON" else "Sonido OFF",
                                    backgroundColor = YellowPrimary.copy(alpha = 0.25f),
                                    textColor = YellowPrimary
                                )
                            }
                        }
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = CardDark),
                        border = BorderStroke(1.dp, BorderDark),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = "ACTIVOS HOY", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TextSecondary)
                                Icon(Icons.Default.LocalFireDepartment, contentDescription = null, tint = YellowPrimary, modifier = Modifier.size(16.dp))
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(verticalAlignment = Alignment.Bottom) {
                                Text(
                                    text = "${nuevosCount + cocinaCount + listosCount}",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = TextPrimary
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = "en flujo", fontSize = 12.sp, color = TextSecondary)
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                MetaBadge(text = "$nuevosCount Nuevos", backgroundColor = RedAccent, textColor = Color.White)
                                MetaBadge(text = "$cocinaCount Cocina", backgroundColor = CardSurfaceDark, textColor = TextPrimary)
                            }
                        }
                    }

                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = CardDark),
                        border = BorderStroke(1.dp, BorderDark),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = "DESPACHADOS", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TextSecondary)
                                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = GreenSuccess, modifier = Modifier.size(16.dp))
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(verticalAlignment = Alignment.Bottom) {
                                Text(text = "18", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = "comandas", fontSize = 12.sp, color = TextSecondary)
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.AccessTime, contentDescription = null, tint = YellowPrimary, modifier = Modifier.size(12.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(text = "Promedio 11 min", fontSize = 11.sp, color = TextSecondary)
                            }
                        }
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = state.query,
                    onValueChange = viewModel::onQueryChange,
                    placeholder = { Text("Buscar #B-xxx o nombre de cliente...", fontSize = 12.sp, color = TextMuted) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = TextSecondary) },
                    trailingIcon = { Icon(Icons.Default.Tune, contentDescription = null, tint = TextSecondary) },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = InputDark,
                        unfocusedContainerColor = InputDark,
                        focusedBorderColor = YellowPrimary,
                        unfocusedBorderColor = BorderDark,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                val tabs = listOf(
                    Triple("NUEVO", "Nuevos", nuevosCount),
                    Triple("EN_COCINA", "En Cocina", cocinaCount),
                    Triple("LISTO", "Listos", listosCount),
                    Triple("ENTREGADO", "Entregados", entregadosCount),
                    Triple("TODOS", "Todos", state.allPedidos.size)
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(tabs) { (key, label, count) ->
                        val activo = state.tabSeleccionado == key
                        Surface(
                            shape = CircleShape,
                            color = if (activo) YellowPrimary else CardDark,
                            border = BorderStroke(1.dp, if (activo) YellowPrimary else BorderDark),
                            modifier = Modifier.clickable { viewModel.onTabSelect(key) }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = label,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (activo) BgDark else TextPrimary
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Surface(
                                    shape = CircleShape,
                                    color = if (activo) BgDark else CardSurfaceDark
                                ) {
                                    Text(
                                        text = count.toString(),
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (activo) YellowPrimary else TextSecondary,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            items(state.filteredPedidos, key = { it.id }) { pedido ->
                TarjetaComandaAdmin(
                    pedido = pedido,
                    onAvanzar = { siguiente -> viewModel.avanzarEstado(pedido.id, siguiente) }
                )
            }

            item {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = CardDark,
                    border = BorderStroke(1.dp, BorderDark),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.onTabSelect("TODOS") }
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.History, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Ver historial completo de comandas de hoy", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                    }
                }
            }
        }
    }
}

@Composable
private fun TarjetaComandaAdmin(
    pedido: Pedido,
    onAvanzar: (String) -> Unit
) {
    val borderColor = when (pedido.estado) {
        "NUEVO" -> RedAccent.copy(alpha = 0.6f)
        "EN_COCINA" -> YellowPrimary.copy(alpha = 0.6f)
        "LISTO" -> GreenSuccess.copy(alpha = 0.6f)
        else -> BorderDark
    }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardDark),
        border = BorderStroke(1.dp, borderColor),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = pedido.codigoRecojo, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = YellowPrimary)
                    Spacer(modifier = Modifier.width(8.dp))
                    when (pedido.estado) {
                        "NUEVO" -> MetaBadge(text = "• NUEVO", backgroundColor = RedAccent, textColor = Color.White)
                        "EN_COCINA" -> MetaBadge(text = "EN COCINA", backgroundColor = CardSurfaceDark, textColor = YellowLight)
                        "LISTO" -> MetaBadge(text = "LISTO EN MOSTRADOR", backgroundColor = GreenDarkBg, textColor = GreenSuccess)
                        else -> MetaBadge(text = "ENTREGADO", backgroundColor = CardSurfaceDark, textColor = TextSecondary)
                    }
                }
                Text(text = pedido.horaCreacion, fontSize = 11.sp, color = TextSecondary)
            }

            Spacer(modifier = Modifier.height(4.dp))
            Text(text = pedido.nombreCliente, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = CardSurfaceDark,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val img = pedido.items.firstOrNull()?.producto?.imagenRes ?: R.drawable.hamburguesa_royal_clasica
                    Image(
                        painter = painterResource(id = img),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(8.dp))
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        val resumenItems = if (pedido.items.isNotEmpty()) {
                            pedido.items.joinToString(" + ") { "${it.cantidad}x ${it.producto.nombre}" }
                        } else {
                            "1x Combo Burger & Broaster"
                        }
                        Text(text = resumenItems, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Text(text = "Salsas: Mayonesa, Ají pollero artesanal", fontSize = 11.sp, color = TextSecondary)
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    MetaBadge(
                        text = pedido.metodoPago.uppercase(),
                        backgroundColor = GreenDarkBg,
                        textColor = GreenSuccess
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = pedido.detallePago, fontSize = 11.sp, color = TextSecondary)
                }
                Text(
                    text = String.format(Locale.US, "S/ %.2f", pedido.total),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = TextPrimary
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            when (pedido.estado) {
                "NUEVO" -> {
                    Button(
                        onClick = { onAvanzar("EN_COCINA") },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = YellowPrimary, contentColor = BgDark),
                        modifier = Modifier.fillMaxWidth().height(42.dp)
                    ) {
                        Icon(Icons.Default.NotificationsActive, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "Aceptar y pasar a sartén", fontSize = 13.sp, fontWeight = FontWeight.ExtraBold)
                    }
                }
                "EN_COCINA" -> {
                    Button(
                        onClick = { onAvanzar("LISTO") },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = CardSurfaceDark, contentColor = YellowLight),
                        border = BorderStroke(1.dp, YellowPrimary.copy(alpha = 0.5f)),
                        modifier = Modifier.fillMaxWidth().height(42.dp)
                    ) {
                        Icon(Icons.Default.RoomService, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "Marcar Listo para entrega", fontSize = 13.sp, fontWeight = FontWeight.ExtraBold)
                    }
                }
                "LISTO" -> {
                    Button(
                        onClick = { onAvanzar("ENTREGADO") },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = GreenSuccess, contentColor = BgDark),
                        modifier = Modifier.fillMaxWidth().height(42.dp)
                    ) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "Marcar Entregado", fontSize = 13.sp, fontWeight = FontWeight.ExtraBold)
                    }
                }
            }
        }
    }
}