package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.admin_reportes

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jnarvaez.proyecto_final_ejemplo23858.R
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.common.MetaBadge
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BgDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BorderDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.CardDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.CardSurfaceDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.GreenDarkBg
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.GreenSuccess
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextPrimary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextSecondary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.YellowLight
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.YellowPrimary

@Composable
fun CierreVentasScreen() {
    var periodoSeleccionado by remember { mutableIntStateOf(0) }
    val periodos = listOf("Hoy", "Esta Semana", "Mes")

    val ventasBrutas = when (periodoSeleccionado) {
        0 -> "S/ 1,428.50"
        1 -> "S/ 8,940.00"
        else -> "S/ 36,210.00"
    }
    val ordenes = when (periodoSeleccionado) {
        0 -> "58 órdenes"
        1 -> "362 órdenes"
        else -> "1,480 órdenes"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgDark)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Cierre & Ventas", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
            Surface(shape = CircleShape, color = CardSurfaceDark) {
                Text(
                    text = "• Turno Noche (En curso)",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = YellowPrimary,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Surface(
            shape = RoundedCornerShape(12.dp),
            color = CardDark,
            border = BorderStroke(1.dp, BorderDark),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(modifier = Modifier.padding(4.dp)) {
                periodos.forEachIndexed { index, nombre ->
                    val activo = periodoSeleccionado == index
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (activo) YellowPrimary else CardDark,
                        modifier = Modifier
                            .weight(1f)
                            .clickable { periodoSeleccionado = index }
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(vertical = 8.dp)) {
                            Text(
                                text = nombre,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (activo) BgDark else TextSecondary
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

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
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "VENTAS BRUTAS ACUMULADAS", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TextSecondary)
                    MetaBadge(text = "▲ +18.4% vs ayer", backgroundColor = GreenDarkBg, textColor = GreenSuccess)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = ventasBrutas, fontSize = 30.sp, fontWeight = FontWeight.ExtraBold, color = YellowPrimary)
                Spacer(modifier = Modifier.height(12.dp))
                Surface(shape = RoundedCornerShape(12.dp), color = CardSurfaceDark, modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(text = "Pedidos Listos", fontSize = 11.sp, color = TextSecondary)
                            Text(text = ordenes, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(text = "Ticket Promedio", fontSize = 11.sp, color = TextSecondary)
                            Text(text = "S/ 24.60", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = YellowLight)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Cuadre por Cobro", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
            Text(text = "3 métodos activos", fontSize = 11.sp, color = TextSecondary)
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(CircleShape)
        ) {
            Box(modifier = Modifier.weight(0.66f).fillMaxSize().background(Color(0xFF00BCD4)))
            Box(modifier = Modifier.weight(0.23f).fillMaxSize().background(YellowPrimary))
            Box(modifier = Modifier.weight(0.11f).fillMaxSize().background(Color(0xFFFF8A80)))
        }

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = CardDark),
            border = BorderStroke(1.dp, BorderDark),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = R.drawable.yape),
                    contentDescription = "Yape",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(36.dp).clip(RoundedCornerShape(8.dp))
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "Yape / Plin", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Spacer(modifier = Modifier.width(6.dp))
                        MetaBadge(text = "66%", backgroundColor = Color(0xFF00BCD4).copy(alpha = 0.2f), textColor = Color(0xFF00BCD4))
                    }
                    Text(text = "38 transacciones digitales", fontSize = 11.sp, color = TextSecondary)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(text = "S/ 942.00", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                    Text(text = "Verificado", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = GreenSuccess)
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = CardDark),
            border = BorderStroke(1.dp, BorderDark),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.size(36.dp).background(YellowPrimary.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                    ) {
                        Icon(Icons.Default.Payments, contentDescription = null, tint = YellowPrimary)
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "Efectivo en Mostrador", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                            Spacer(modifier = Modifier.width(6.dp))
                            MetaBadge(text = "23%", backgroundColor = YellowPrimary.copy(alpha = 0.2f), textColor = YellowPrimary)
                        }
                        Text(text = "14 cobros recibidos", fontSize = 11.sp, color = TextSecondary)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(text = "S/ 324.50", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                        Text(text = "En gaveta", fontSize = 11.sp, color = TextSecondary)
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Surface(shape = RoundedCornerShape(8.dp), color = CardSurfaceDark, modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = "Dinero físico para arquear", fontSize = 12.sp, color = TextSecondary)
                        Text(text = "S/ 324.50", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = YellowPrimary)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = CardDark),
            border = BorderStroke(1.dp, BorderDark),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = R.drawable.tarjetas),
                    contentDescription = "POS",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(36.dp).clip(RoundedCornerShape(8.dp))
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "POS Niubiz / Izipay", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Spacer(modifier = Modifier.width(6.dp))
                        MetaBadge(text = "11%", backgroundColor = CardSurfaceDark, textColor = TextSecondary)
                    }
                    Text(text = "6 vouchers procesados", fontSize = 11.sp, color = TextSecondary)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(text = "S/ 162.00", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                    Text(text = "Lote #083", fontSize = 11.sp, color = TextSecondary)
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Button(
            onClick = {},
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = YellowPrimary, contentColor = BgDark),
            modifier = Modifier.fillMaxWidth().height(48.dp)
        ) {
            Icon(Icons.Default.Lock, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Cerrar Caja del Turno e Imprimir Ticket", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = CardDark),
            border = BorderStroke(1.dp, BorderDark),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.AccessTime, contentDescription = null, tint = YellowPrimary, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "Horas Pico del Turno", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                    }
                    Text(text = "Pico: 20:30 hrs", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = YellowPrimary)
                }

                Spacer(modifier = Modifier.height(16.dp))

                val horas = listOf(
                    Triple("18h", 0.30f, false),
                    Triple("19h", 0.55f, false),
                    Triple("19:30", 0.78f, false),
                    Triple("20:30", 1.0f, true),
                    Triple("21:15", 0.65f, false),
                    Triple("22h", 0.42f, false),
                    Triple("23h", 0.25f, false)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.Bottom
                ) {
                    horas.forEach { (hora, altura, esPico) ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            if (esPico) {
                                MetaBadge(text = "HOT", backgroundColor = YellowPrimary, textColor = BgDark)
                                Spacer(modifier = Modifier.height(4.dp))
                            }
                            Box(
                                modifier = Modifier
                                    .width(24.dp)
                                    .height((70 * altura).dp)
                                    .background(
                                        if (esPico) YellowPrimary else CardSurfaceDark,
                                        RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp)
                                    )
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = hora,
                                fontSize = 10.sp,
                                fontWeight = if (esPico) FontWeight.Bold else FontWeight.Normal,
                                color = if (esPico) YellowPrimary else TextSecondary
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider(color = BorderDark)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "• Mayor demanda: 19:30 - 21:30 (68% del flujo)", fontSize = 11.sp, color = TextSecondary)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocalFireDepartment, contentDescription = null, tint = YellowPrimary, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = "Top Vendidos Hoy", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
            }
            Text(text = "Total 70 uds", fontSize = 11.sp, color = YellowPrimary, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(10.dp))

        val topItems = listOf(
            Triple("1", "Hamburguesa Doble Smash • 26 uds", "S/ 572.00" to 1.0f),
            Triple("2", "Salchipapa Salvaje Mixta • 19 uds", "S/ 361.00" to 0.72f),
            Triple("3", "Combo 1/4 Broaster • 14 uds", "S/ 259.00" to 0.52f),
            Triple("4", "Salchipapa Clásica Porteña • 11 uds", "S/ 143.00" to 0.35f)
        )

        topItems.forEach { (rank, titulo, montoYProgreso) ->
            val (monto, progreso) = montoYProgreso
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = CardDark),
                border = BorderStroke(1.dp, BorderDark),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(22.dp)
                                    .background(if (rank == "1") YellowPrimary else CardSurfaceDark, CircleShape)
                            ) {
                                Text(
                                    text = rank,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (rank == "1") BgDark else TextPrimary
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = titulo, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        }
                        Text(text = monto, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                            .background(CardSurfaceDark, CircleShape)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progreso)
                                .height(4.dp)
                                .background(if (rank == "1" || rank == "2") YellowPrimary else TextSecondary, CircleShape)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}