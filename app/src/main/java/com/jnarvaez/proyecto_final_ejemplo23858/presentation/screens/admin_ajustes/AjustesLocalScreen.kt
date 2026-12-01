package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.admin_ajustes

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
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Upload
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.common.MetaBadge
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BgDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BorderDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.CardDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.CardSurfaceDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.GreenDarkBg
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.GreenSuccess
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.RedAccent
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.RedDarkBg
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextPrimary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextSecondary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.YellowPrimary

@Composable
fun AjustesLocalScreen(
    onCerrarSesionAdmin: () -> Unit
) {
    var recepcionAuto by remember { mutableStateOf(true) }
    var tiempoEspera by remember { mutableStateOf("15-20 min") }
    var limitePlancha by remember { mutableIntStateOf(8) }
    var yapeActivo by remember { mutableStateOf(true) }
    var efectivoActivo by remember { mutableStateOf(true) }
    var tarjetaActivo by remember { mutableStateOf(true) }
    var campanaActiva by remember { mutableStateOf(true) }
    var vibracionActiva by remember { mutableStateOf(true) }
    var avisoWhatsapp by remember { mutableStateOf(true) }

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
            Surface(shape = CircleShape, color = CardSurfaceDark) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Storefront, contentDescription = null, tint = YellowPrimary, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "Sede Miraflores (Principal)", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = YellowPrimary)
                }
            }
            Text(text = "• KDS Online", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = GreenSuccess)
        }

        Spacer(modifier = Modifier.height(6.dp))
        Text(text = "Ajustes del Local", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
        Text(text = "Configuración operativa, cobros digitales y equipo en turno.", fontSize = 12.sp, color = TextSecondary)

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "OPERATIVA DE COCINA", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = YellowPrimary)
        Spacer(modifier = Modifier.height(8.dp))

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = CardDark),
            border = BorderStroke(1.dp, BorderDark),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "Recepción Automática", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Text(text = "Aceptar pedidos entrantes sin confirmación manual", fontSize = 11.sp, color = TextSecondary)
                    }
                    Switch(
                        checked = recepcionAuto,
                        onCheckedChange = { recepcionAuto = it },
                        colors = SwitchDefaults.colors(checkedThumbColor = BgDark, checkedTrackColor = YellowPrimary)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider(color = BorderDark)
                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "Tiempo de Espera Estimado", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                    Text(text = "Vista de clientes", fontSize = 11.sp, color = YellowPrimary, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(8.dp))

                val tiempos = listOf("10-15 min", "15-20 min", "25-35 min", "+40 min (Demanda)")
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        tiempos.take(2).forEach { t ->
                            val sel = tiempoEspera == t
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (sel) YellowPrimary else CardSurfaceDark,
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { tiempoEspera = t }
                            ) {
                                Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(vertical = 10.dp)) {
                                    Text(
                                        text = if (sel) "$t ★" else t,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = if (sel) BgDark else TextPrimary
                                    )
                                }
                            }
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        tiempos.drop(2).forEach { t ->
                            val sel = tiempoEspera == t
                            val esAlerta = t.contains("Demanda")
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (sel) YellowPrimary else if (esAlerta) RedDarkBg else CardSurfaceDark,
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { tiempoEspera = t }
                            ) {
                                Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(vertical = 10.dp)) {
                                    Text(
                                        text = t,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (sel) BgDark else if (esAlerta) Color(0xFFFF8A80) else TextPrimary
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Límite simultáneo en plancha", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                    Text(text = "$limitePlancha comandas", fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = YellowPrimary)
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { if (limitePlancha > 2) limitePlancha-- },
                        modifier = Modifier.size(32.dp).background(CardSurfaceDark, RoundedCornerShape(8.dp))
                    ) {
                        Icon(Icons.Default.Remove, contentDescription = null, tint = TextPrimary, modifier = Modifier.size(16.dp))
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 12.dp)
                            .height(6.dp)
                            .background(CardSurfaceDark, CircleShape)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(limitePlancha / 15f)
                                .height(6.dp)
                                .background(YellowPrimary, CircleShape)
                        )
                    }
                    IconButton(
                        onClick = { if (limitePlancha < 15) limitePlancha++ },
                        modifier = Modifier.size(32.dp).background(CardSurfaceDark, RoundedCornerShape(8.dp))
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null, tint = TextPrimary, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "COBRO DIGITAL & QR", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = YellowPrimary)
        Spacer(modifier = Modifier.height(8.dp))

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = CardDark),
            border = BorderStroke(1.dp, BorderDark),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(68.dp)
                            .background(Color.White, RoundedCornerShape(12.dp))
                    ) {
                        Icon(Icons.Default.QrCode2, contentDescription = null, tint = BgDark, modifier = Modifier.size(54.dp))
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        MetaBadge(text = "✓ Verificado", backgroundColor = GreenDarkBg, textColor = GreenSuccess)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "987 654 321", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                        Text(text = "Burger & Broaster S.A.C.", fontSize = 12.sp, color = TextSecondary)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(
                        onClick = {},
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, BorderDark),
                        colors = ButtonDefaults.outlinedButtonColors(containerColor = CardSurfaceDark, contentColor = TextPrimary),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.Upload, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "Actualizar QR", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(
                        onClick = {},
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, BorderDark),
                        colors = ButtonDefaults.outlinedButtonColors(containerColor = CardSurfaceDark, contentColor = TextPrimary),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.Print, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "Imprimir Mostrador", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                Text(text = "MÉTODOS ACTIVOS PARA CHECKOUT", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TextSecondary)
                Spacer(modifier = Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.PhoneAndroid, contentDescription = null, tint = YellowPrimary)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(text = "Yape / Plin Digital", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary, modifier = Modifier.weight(1f))
                    Switch(checked = yapeActivo, onCheckedChange = { yapeActivo = it }, colors = SwitchDefaults.colors(checkedThumbColor = BgDark, checkedTrackColor = YellowPrimary))
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Payments, contentDescription = null, tint = GreenSuccess)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(text = "Efectivo contra-entrega", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary, modifier = Modifier.weight(1f))
                    Switch(checked = efectivoActivo, onCheckedChange = { efectivoActivo = it }, colors = SwitchDefaults.colors(checkedThumbColor = BgDark, checkedTrackColor = YellowPrimary))
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CreditCard, contentDescription = null, tint = TextSecondary)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(text = "Tarjeta en POS Mostrador", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary, modifier = Modifier.weight(1f))
                    Switch(checked = tarjetaActivo, onCheckedChange = { tarjetaActivo = it }, colors = SwitchDefaults.colors(checkedThumbColor = BgDark, checkedTrackColor = YellowPrimary))
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "EQUIPO & ACCESOS", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = YellowPrimary)
        Spacer(modifier = Modifier.height(8.dp))

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = CardDark),
            border = BorderStroke(1.dp, BorderDark),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                val equipo = listOf(
                    Triple("CM", "Carlos Mendoza • Dueño", "Admin Total"),
                    Triple("JP", "Plancha 1 - Juan Pérez", "Solo Cocina"),
                    Triple("LM", "Atención - Lucía Méndez", "Caja")
                )
                equipo.forEach { (iniciales, nombre, rol) ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.size(34.dp).background(CardSurfaceDark, CircleShape)
                        ) {
                            Text(text = iniciales, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = YellowPrimary)
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(text = nombre, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary, modifier = Modifier.weight(1f))
                        MetaBadge(
                            text = rol,
                            backgroundColor = if (rol == "Admin Total") YellowPrimary else CardSurfaceDark,
                            textColor = if (rol == "Admin Total") BgDark else TextSecondary
                        )
                    }
                }

                OutlinedButton(
                    onClick = {},
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, BorderDark),
                    colors = ButtonDefaults.outlinedButtonColors(containerColor = CardSurfaceDark, contentColor = TextPrimary),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.PersonAdd, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Crear Usuario de Cocina / Personal", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "SONIDOS Y ALERTAS DE COMANDA", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = YellowPrimary)
        Spacer(modifier = Modifier.height(8.dp))

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = CardDark),
            border = BorderStroke(1.dp, BorderDark),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.VolumeUp, contentDescription = null, tint = YellowPrimary)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(text = "Campana de Comanda en Alto Volumen", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary, modifier = Modifier.weight(1f))
                    Switch(checked = campanaActiva, onCheckedChange = { campanaActiva = it }, colors = SwitchDefaults.colors(checkedThumbColor = BgDark, checkedTrackColor = YellowPrimary))
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Vibration, contentDescription = null, tint = YellowPrimary)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(text = "Vibración háptica en terminales", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary, modifier = Modifier.weight(1f))
                    Switch(checked = vibracionActiva, onCheckedChange = { vibracionActiva = it }, colors = SwitchDefaults.colors(checkedThumbColor = BgDark, checkedTrackColor = YellowPrimary))
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.NotificationsActive, contentDescription = null, tint = GreenSuccess)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(text = "Aviso WhatsApp / Push al marcar Listo", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary, modifier = Modifier.weight(1f))
                    Switch(checked = avisoWhatsapp, onCheckedChange = { avisoWhatsapp = it }, colors = SwitchDefaults.colors(checkedThumbColor = BgDark, checkedTrackColor = YellowPrimary))
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Button(
            onClick = {},
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = YellowPrimary, contentColor = BgDark),
            modifier = Modifier.fillMaxWidth().height(48.dp)
        ) {
            Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Guardar Cambios Operativos", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold)
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = onCerrarSesionAdmin,
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = RedDarkBg, contentColor = Color(0xFFFF8A80)),
            border = BorderStroke(1.dp, RedAccent.copy(alpha = 0.5f)),
            modifier = Modifier.fillMaxWidth().height(48.dp)
        ) {
            Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Cerrar Sesión de Administrador", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold)
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}