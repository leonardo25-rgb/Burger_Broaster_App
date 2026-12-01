package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.perfil

import android.content.Intent
import android.net.Uri
import android.widget.Toast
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.LockReset
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.jnarvaez.proyecto_final_ejemplo23858.R
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.common.MetaBadge
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BgDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BorderDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.CardDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.CardSurfaceDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.GreenSuccess
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.RedAccent
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.RedDarkBg
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextPrimary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextSecondary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.YellowLight
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.YellowPrimary

@Composable
fun PerfilScreen(
    onIrFavoritos: () -> Unit,
    onCerrarSesion: () -> Unit,
    viewModel: PerfilViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current

    var mostrarDialogoNombre by remember { mutableStateOf(false) }
    var textoNombre by remember { mutableStateOf("") }

    var mostrarDialogoPago by remember { mutableStateOf(false) }
    var tipoPago by remember { mutableStateOf("YAPE") }
    var datoPago by remember { mutableStateOf("") }

    var mostrarDialogoClave by remember { mutableStateOf(false) }
    var nuevaClave by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.cargarDatosPerfil()
    }

    LaunchedEffect(state.mensajeFeedback) {
        state.mensajeFeedback?.let { msg ->
            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
            viewModel.limpiarMensaje()
        }
    }

    if (mostrarDialogoNombre) {
        AlertDialog(
            onDismissRequest = { mostrarDialogoNombre = false },
            containerColor = CardDark,
            title = { Text("Nombre en mostrador", color = TextPrimary, fontWeight = FontWeight.Bold) },
            text = {
                OutlinedTextField(
                    value = textoNombre,
                    onValueChange = { textoNombre = it },
                    singleLine = true,
                    placeholder = { Text("Escribe tu nombre", color = TextSecondary) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary,
                        focusedBorderColor = YellowPrimary,
                        unfocusedBorderColor = BorderDark
                    )
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.actualizarNombreMostrador(textoNombre)
                    mostrarDialogoNombre = false
                }) {
                    Text("Guardar", color = YellowPrimary, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialogoNombre = false }) {
                    Text("Cancelar", color = TextSecondary)
                }
            }
        )
    }

    if (mostrarDialogoPago) {
        AlertDialog(
            onDismissRequest = { mostrarDialogoPago = false },
            containerColor = CardDark,
            title = { Text("Agregar método de pago", color = TextPrimary, fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = tipoPago == "YAPE",
                            onClick = { tipoPago = "YAPE"; datoPago = "" },
                            label = { Text("Yape") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = YellowPrimary,
                                selectedLabelColor = BgDark
                            )
                        )
                        FilterChip(
                            selected = tipoPago == "TARJETA",
                            onClick = { tipoPago = "TARJETA"; datoPago = "" },
                            label = { Text("Tarjeta") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = YellowPrimary,
                                selectedLabelColor = BgDark
                            )
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = datoPago,
                        onValueChange = { datoPago = it },
                        singleLine = true,
                        placeholder = {
                            Text(
                                if (tipoPago == "YAPE") "Ej: +51 987 654 321" else "Ej: 4557889911224812",
                                color = TextSecondary
                            )
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary,
                            focusedBorderColor = YellowPrimary,
                            unfocusedBorderColor = BorderDark
                        )
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.agregarMetodoPago(tipoPago, datoPago)
                    datoPago = ""
                    mostrarDialogoPago = false
                }) {
                    Text("Agregar", color = YellowPrimary, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialogoPago = false }) {
                    Text("Cancelar", color = TextSecondary)
                }
            }
        )
    }

    if (mostrarDialogoClave) {
        AlertDialog(
            onDismissRequest = { mostrarDialogoClave = false },
            containerColor = CardDark,
            title = { Text("Cambiar contraseña", color = TextPrimary, fontWeight = FontWeight.Bold) },
            text = {
                OutlinedTextField(
                    value = nuevaClave,
                    onValueChange = { nuevaClave = it },
                    singleLine = true,
                    placeholder = { Text("Nueva contraseña", color = TextSecondary) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary,
                        focusedBorderColor = YellowPrimary,
                        unfocusedBorderColor = BorderDark
                    )
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.cambiarContrasena(nuevaClave)
                    nuevaClave = ""
                    mostrarDialogoClave = false
                }) {
                    Text("Actualizar", color = YellowPrimary, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialogoClave = false }) {
                    Text("Cancelar", color = TextSecondary)
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgDark)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = CardDark),
            border = BorderStroke(1.dp, BorderDark),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.logo),
                        contentDescription = "Avatar",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = state.usuario.nombreCompleto,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = TextPrimary
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            MetaBadge(
                                text = "VIP Foodie",
                                backgroundColor = YellowPrimary.copy(alpha = 0.25f),
                                textColor = YellowPrimary
                            )
                        }
                        Text(text = state.usuario.celular, fontSize = 12.sp, color = TextSecondary)
                        Text(text = state.usuario.correo, fontSize = 12.sp, color = TextSecondary)
                    }
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(32.dp)
                            .background(CardSurfaceDark, CircleShape)
                            .clickable {
                                textoNombre = state.usuario.nombreCompleto
                                mostrarDialogoNombre = true
                            }
                    ) {
                        Icon(Icons.Default.Edit, contentDescription = null, tint = YellowPrimary, modifier = Modifier.size(16.dp))
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                HorizontalDivider(color = BorderDark)
                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = state.usuario.totalPedidos.toString(), fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = YellowPrimary)
                        Text(text = "Pedidos", fontSize = 11.sp, color = TextSecondary)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = state.usuario.puntosBroast.toString(), fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                        Text(text = "Puntos Broast", fontSize = 11.sp, color = TextSecondary)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = state.usuario.nivelClub, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = YellowLight)
                        Text(text = "Nivel de Club", fontSize = 11.sp, color = TextSecondary)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = CardDark),
            border = BorderStroke(1.dp, BorderDark),
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onIrFavoritos() }
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(40.dp)
                        .background(RedDarkBg, RoundedCornerShape(10.dp))
                ) {
                    Icon(Icons.Default.Favorite, contentDescription = null, tint = Color(0xFFFF8A80))
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "Mis Favoritos Guardados", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                    Text(text = "Salchipapas, Smashburgers y Broasters favoritos", fontSize = 11.sp, color = TextSecondary)
                }
                Surface(shape = CircleShape, color = RedAccent) {
                    Text(
                        text = state.totalFavoritos.toString(),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = YellowPrimary, modifier = Modifier.size(16.dp))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Configuración y Avisos", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
        Spacer(modifier = Modifier.height(8.dp))

        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = CardDark),
            border = BorderStroke(1.dp, BorderDark),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Notifications, contentDescription = null, tint = YellowPrimary)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "Notificaciones Push de Pedidos", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Text(text = "Avisarme con sonido y vibración cuando esté ¡Listo!", fontSize = 11.sp, color = TextSecondary)
                    }
                    Switch(
                        checked = state.notificacionesPush,
                        onCheckedChange = viewModel::toggleNotificaciones,
                        colors = SwitchDefaults.colors(checkedThumbColor = BgDark, checkedTrackColor = YellowPrimary)
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                HorizontalDivider(color = BorderDark)
                Spacer(modifier = Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocalOffer, contentDescription = null, tint = YellowLight)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "Ofertas y cupones exclusivos", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Text(text = "Descuentos de medianoche, 2x1 y lanzamientos secretos", fontSize = 11.sp, color = TextSecondary)
                    }
                    Switch(
                        checked = state.ofertasYCupones,
                        onCheckedChange = viewModel::toggleOfertas,
                        colors = SwitchDefaults.colors(checkedThumbColor = BgDark, checkedTrackColor = YellowPrimary)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Preferencias de Recojo", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
        Spacer(modifier = Modifier.height(8.dp))

        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = CardDark),
            border = BorderStroke(1.dp, BorderDark),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            textoNombre = state.usuario.nombreCompleto
                            mostrarDialogoNombre = true
                        }
                ) {
                    Icon(Icons.Default.Badge, contentDescription = null, tint = TextSecondary)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "Nombre para el llamado en mostrador", fontSize = 11.sp, color = TextSecondary)
                        Text(text = state.usuario.nombreCompleto, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                    }
                    Text(text = "Cambiar", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = YellowPrimary)
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = YellowPrimary)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "Sede frecuente de recojo", fontSize = 11.sp, color = TextSecondary)
                        Text(text = state.sedeRecojo, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Text(text = "Abierto hasta las 2:00 AM", fontSize = 11.sp, color = GreenSuccess)
                    }
                    Text(text = "Sedes", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = YellowPrimary)
                }

                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider(color = BorderDark)
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "Métodos de pago guardados", fontSize = 11.sp, color = TextSecondary)
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable { mostrarDialogoPago = true }
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null, tint = YellowPrimary, modifier = Modifier.size(15.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = "Agregar", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = YellowPrimary)
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                if (state.metodosPago.isEmpty()) {
                    Surface(shape = RoundedCornerShape(10.dp), color = CardSurfaceDark, modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "Aún no tienes métodos de pago guardados. Pulsa en Agregar.",
                            fontSize = 12.sp,
                            color = TextSecondary,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                } else {
                    state.metodosPago.forEach { metodo ->
                        Spacer(modifier = Modifier.height(6.dp))
                        Surface(shape = RoundedCornerShape(10.dp), color = CardSurfaceDark, modifier = Modifier.fillMaxWidth()) {
                            Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                                Image(
                                    painter = painterResource(
                                        id = if (metodo.tipo == "YAPE") R.drawable.yape else R.drawable.tarjetas
                                    ),
                                    contentDescription = metodo.titulo,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.size(30.dp).clip(RoundedCornerShape(6.dp))
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = metodo.titulo, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                                    Text(text = metodo.detalle, fontSize = 11.sp, color = TextSecondary)
                                }
                                if (metodo.esPredeterminado) {
                                    MetaBadge(text = "PREDETERMINADO", backgroundColor = CardDark, textColor = YellowPrimary)
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Opciones de Cuenta", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
        Spacer(modifier = Modifier.height(8.dp))

        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = CardDark),
            border = BorderStroke(1.dp, BorderDark),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { mostrarDialogoClave = true }
                ) {
                    Icon(Icons.Default.LockReset, contentDescription = null, tint = TextSecondary)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(text = "Cambiar contraseña", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary, modifier = Modifier.weight(1f))
                    Icon(Icons.Default.ChevronRight, contentDescription = null, tint = TextSecondary)
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            val texto = Uri.encode("Hola, necesito ayuda con mi pedido en Burger & Broaster")
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/51999888777?text=$texto"))
                            try {
                                context.startActivity(intent)
                            } catch (e: Exception) {
                                viewModel.mostrarMensaje("No se pudo abrir WhatsApp en este dispositivo")
                            }
                        }
                ) {
                    Icon(Icons.Default.SupportAgent, contentDescription = null, tint = GreenSuccess)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "Ayuda y soporte por WhatsApp", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Text(text = "Respuesta inmediata del capitán de cocina", fontSize = 11.sp, color = TextSecondary)
                    }
                    Icon(Icons.Default.ChevronRight, contentDescription = null, tint = TextSecondary)
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Button(
            onClick = { viewModel.cerrarSesion(onCerrarSesion) },
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = RedDarkBg, contentColor = Color(0xFFFF8A80)),
            border = BorderStroke(1.dp, RedAccent.copy(alpha = 0.5f)),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Cerrar Sesión", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold)
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}