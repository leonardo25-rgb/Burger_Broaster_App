package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.checkout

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
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.PersonOutline
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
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
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.common.CargandoScreen
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.common.MetaBadge
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BgDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BorderDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.CardDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.CardSurfaceDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.GreenSuccess
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.InputDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.RedAccent
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextPrimary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextSecondary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.YellowPrimary
import java.util.Locale

@Composable
fun CheckoutScreen(
    onPedidoConfirmado: () -> Unit,
    viewModel: CheckoutViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.cargarBandeja()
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
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(8.dp).background(YellowPrimary, CircleShape))
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = "RECOJO EXPRESS", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = YellowPrimary)
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Resumen de tu Pedido", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                Surface(shape = CircleShape, color = CardSurfaceDark) {
                    Text(
                        text = "${state.items.sumOf { it.cantidad }} ítems",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = YellowPrimary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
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
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(40.dp)
                            .background(YellowPrimary.copy(alpha = 0.2f), RoundedCornerShape(10.dp))
                    ) {
                        Icon(Icons.Default.Storefront, contentDescription = null, tint = YellowPrimary)
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "Sede Miraflores (Av. Larco 812)", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.AccessTime, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(12.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = "Listo en aprox. 12 - 18 min", fontSize = 11.sp, color = TextSecondary)
                        }
                    }
                    MetaBadge(text = "MOSTRADOR", backgroundColor = RedAccent, textColor = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            state.items.forEach { item ->
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = CardDark),
                    border = BorderStroke(1.dp, BorderDark),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.Top) {
                            Box(modifier = Modifier.size(60.dp)) {
                                Image(
                                    painter = painterResource(id = item.producto.imagenRes),
                                    contentDescription = item.producto.nombre,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(RoundedCornerShape(10.dp))
                                )
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = BgDark,
                                    modifier = Modifier.align(Alignment.BottomEnd)
                                ) {
                                    Text(
                                        text = "x${item.cantidad}",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TextPrimary,
                                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = item.producto.nombre,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = TextPrimary,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Text(
                                        text = String.format(Locale.US, "S/ %.2f", item.subtotal),
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = YellowPrimary
                                    )
                                }
                                Text(text = item.producto.descripcion, fontSize = 11.sp, color = TextSecondary, maxLines = 1)
                                Spacer(modifier = Modifier.height(4.dp))
                                if (item.cremasSeleccionadas.isNotEmpty()) {
                                    Surface(shape = RoundedCornerShape(6.dp), color = CardSurfaceDark) {
                                        Text(
                                            text = item.cremasSeleccionadas.joinToString(", "),
                                            fontSize = 10.sp,
                                            color = TextPrimary,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                }
                            }
                        }

                        if (item.adicionalesSeleccionados.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(10.dp))
                            HorizontalDivider(color = BorderDark)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(text = "ADICIONALES INCLUIDOS", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TextSecondary)
                            item.adicionalesSeleccionados.forEach { ad ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 4.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(text = "+ ${ad.nombre}", fontSize = 12.sp, color = TextPrimary)
                                    Text(
                                        text = String.format(Locale.US, "+ S/ %.2f", ad.precio * ad.cantidad),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = YellowPrimary
                                    )
                                }
                            }
                        }

                        if (item.instrucciones.isNotBlank()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = CardSurfaceDark,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = item.instrucciones,
                                    fontSize = 11.sp,
                                    color = TextSecondary,
                                    modifier = Modifier.padding(8.dp)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(text = "NOMBRE DE QUIEN RECOGE EN MOSTRADOR *", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedTextField(
                value = state.nombreRecojo,
                onValueChange = viewModel::onNombreRecojoChange,
                leadingIcon = { Icon(Icons.Default.PersonOutline, contentDescription = null, tint = YellowPrimary) },
                trailingIcon = { Icon(Icons.Default.Verified, contentDescription = null, tint = YellowPrimary) },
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
            Spacer(modifier = Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Campaign, contentDescription = null, tint = YellowPrimary, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Se llamará por este nombre y con tu código en pantalla del local.",
                    fontSize = 11.sp,
                    color = TextSecondary
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "MÉTODO DE PAGO", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                Text(text = "Seguro y sin contacto", fontSize = 11.sp, color = TextSecondary)
            }

            Spacer(modifier = Modifier.height(8.dp))

            val metodos = listOf(
                Triple("Yape / Plin", "Pago instantáneo por QR o número celular", R.drawable.yape),
                Triple("Tarjeta débito / crédito", "Visa, Mastercard, Amex (Pasarela online)", R.drawable.tarjetas),
                Triple("Pago en efectivo al recoger", "Cancela directo en la caja de entrega", R.drawable.plin)
            )

            metodos.forEach { (titulo, subtitulo, imgRes) ->
                val seleccionado = state.metodoPagoSeleccionado == titulo
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = CardDark,
                    border = BorderStroke(if (seleccionado) 1.5.dp else 1.dp, if (seleccionado) YellowPrimary else BorderDark),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { viewModel.onMetodoPagoSelect(titulo) }
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = seleccionado,
                            onClick = { viewModel.onMetodoPagoSelect(titulo) },
                            colors = RadioButtonDefaults.colors(selectedColor = YellowPrimary, unselectedColor = TextSecondary)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(text = titulo, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                                if (titulo == "Yape / Plin") {
                                    Spacer(modifier = Modifier.width(6.dp))
                                    MetaBadge(text = "Recomendado", backgroundColor = YellowPrimary, textColor = BgDark)
                                }
                            }
                            Text(text = subtitulo, fontSize = 11.sp, color = TextSecondary)
                        }
                        if (titulo == "Pago en efectivo al recoger") {
                            Icon(Icons.Default.Payments, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(24.dp))
                        } else {
                            Image(
                                painter = painterResource(id = imgRes),
                                contentDescription = titulo,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(RoundedCornerShape(6.dp))
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = CardDark),
                border = BorderStroke(1.dp, BorderDark),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(text = "DESGLOSE DE PAGO", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = TextSecondary)
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(text = "Subtotal de productos", fontSize = 13.sp, color = TextSecondary)
                        Text(text = String.format(Locale.US, "S/ %.2f", state.subtotal), fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Eco, contentDescription = null, tint = GreenSuccess, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = "Envase biodegradable para llevar", fontSize = 13.sp, color = TextSecondary)
                        }
                        Text(text = String.format(Locale.US, "S/ %.2f", state.costoEnvase), fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    HorizontalDivider(color = BorderDark)
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(text = "Total a Pagar", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                            Text(text = "IGV incluido", fontSize = 11.sp, color = TextSecondary)
                        }
                        Text(
                            text = String.format(Locale.US, "S/ %.2f", state.total),
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = YellowPrimary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { viewModel.confirmarPedido(onPedidoConfirmado) },
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = YellowPrimary, contentColor = BgDark),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Confirmar Pedido Express", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold)
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}