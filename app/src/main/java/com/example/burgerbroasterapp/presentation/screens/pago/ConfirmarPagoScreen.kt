package com.example.burgerbroasterapp.presentation.screens.pago

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Compost
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PointOfSale
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.burgerbroasterapp.R
import com.example.burgerbroasterapp.presentation.common.AppTopBar
import com.example.burgerbroasterapp.presentation.common.OrderDetailCard
import com.example.burgerbroasterapp.presentation.common.PaymentMethodCard
import com.example.burgerbroasterapp.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfirmarPagoScreen(
    onBackClick: () -> Unit = {}
) {
    var nombreCliente by remember { mutableStateOf("Carlos Mendoza") }
    var metodoPagoSeleccionado by remember { mutableStateOf("Yape") }

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Detalle Del Pedido",
                logoResId = R.drawable.logo,
                onBackClick = onBackClick,
                onProfileClick = { /* Acción de perfil */ }
            )
        },
        containerColor = DarkBackground
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // === SECCIÓN SUPERIOR: Recojo Express y Título ===
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(RoundedCornerShape(50))
                            .background(PrimaryYellow)
                    )
                    Text(
                        text = "RECOJO EXPRESS",
                        color = PrimaryYellow,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.5.sp
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Resumen de tu Pedido",
                        color = OnSurface,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Surface(
                        color = SurfaceContainerHighest,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "2 ítems",
                            color = PrimaryYellow,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            // === TARJETA DE INFORMACIÓN DE SEDE Y TIEMPO ===
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = SurfaceContainer,
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(SurfaceContainerHigh),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Storefront,
                                contentDescription = null,
                                tint = PrimaryContainer,
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        Column {
                            Text(
                                text = "Sede Miraflores (Av. Larco 812)",
                                color = OnSurface,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Schedule,
                                    contentDescription = null,
                                    tint = PrimaryYellow,
                                    modifier = Modifier.size(13.dp)
                                )
                                Text(
                                    text = "Listo en aprox. 12 - 18 min",
                                    color = OnSurfaceVariant,
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }

                    Surface(
                        color = SecondaryRed,
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = "MOSTRADOR",
                            color = Color.White,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            letterSpacing = 0.5.sp
                        )
                    }
                }
            }

            // === 1. PRODUCTOS ===
            OrderDetailCard(
                cantidad = 1,
                nombre = "Salchipapa Salvaje Mixta",
                precio = "S/ 25.50",
                descripcion = "Frankfurter artesanal, papas nativas doradas y cecina ahumada",
                imagenResId = R.drawable.logo,
                tagSalsas = "Mayonesa, Kétchup, Ají pollero",
                adicionales = listOf(
                    Pair("Huevo frito montado", "+ S/ 2.50"),
                    Pair("Tocino crocante", "+ S/ 4.00")
                )
            )

            OrderDetailCard(
                cantidad = 1,
                nombre = "Hamburguesa Royal Clásica",
                precio = "S/ 16.50",
                descripcion = "150g smash burger, queso cheddar derretido y huevo a la plancha",
                imagenResId = R.drawable.logo,
                tagSalsas = "Mayonesa, Tártara, Ají pollero",
                modificacion = "Sin cebolla cruda"
            )

            // === 2. DATOS DE RECOJO ===
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Badge,
                        contentDescription = null,
                        tint = PrimaryYellow,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "NOMBRE DE QUIEN RECOGE EN MOSTRADOR *",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = OnSurface,
                        letterSpacing = 0.5.sp
                    )
                }

                OutlinedTextField(
                    value = nombreCliente,
                    onValueChange = { nombreCliente = it },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            tint = PrimaryYellow,
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    trailingIcon = {
                        Icon(
                            imageVector = Icons.Default.Verified,
                            contentDescription = "Verificado",
                            tint = PrimaryYellow,
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PrimaryYellow,
                        unfocusedBorderColor = OutlineColor,
                        focusedContainerColor = SurfaceContainer,
                        unfocusedContainerColor = SurfaceContainer,
                        focusedTextColor = OnSurface,
                        unfocusedTextColor = OnSurface
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Campaign,
                        contentDescription = null,
                        tint = PrimaryContainer,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "Se llamará por este nombre y con tu código en pantalla del local.",
                        fontSize = 11.sp,
                        color = OnSurfaceVariant,
                        lineHeight = 15.sp
                    )
                }
            }

            // === 3. MÉTODOS DE PAGO ===
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Cabecera con icono a la izquierda y texto de seguridad a la derecha
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Payments, // Icono de pagos/tarjetas apiladas
                            contentDescription = null,
                            tint = PrimaryYellow,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "MÉTODO DE PAGO",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = OnSurface,
                            letterSpacing = 1.sp
                        )
                    }
                    Text(
                        text = "Seguro y sin contacto",
                        fontSize = 12.sp,
                        color = PrimaryYellow
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    PaymentMethodCard(
                        titulo = "Yape / Plin",
                        subtitulo = "Pago instantáneo por QR o número celular",
                        icon = Icons.Default.QrCodeScanner,
                        selected = metodoPagoSeleccionado == "Yape",
                        isRecommended = true,
                        onClick = { metodoPagoSeleccionado = "Yape" }
                    )
                    PaymentMethodCard(
                        titulo = "Tarjeta débito / crédito",
                        subtitulo = "Visa, Mastercard, Amex (Pasarela online)",
                        icon = Icons.Default.CreditCard,
                        selected = metodoPagoSeleccionado == "Tarjeta",
                        onClick = { metodoPagoSeleccionado = "Tarjeta" }
                    )
                    PaymentMethodCard(
                        titulo = "Pago en efectivo al recoger",
                        subtitulo = "Cancela directo en la caja de entrega",
                        icon = Icons.Default.PointOfSale,
                        selected = metodoPagoSeleccionado == "Efectivo",
                        onClick = { metodoPagoSeleccionado = "Efectivo" }
                    )
                }
            }

            // === 4. DESGLOSE DE TOTALES ===
            Card(
                colors = CardDefaults.cardColors(containerColor = SurfaceContainer),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp) // Espaciado vertical reducido
                ) {
                    // Título superior
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.padding(bottom = 2.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ReceiptLong,
                            contentDescription = null,
                            tint = PrimaryYellow,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "DESGLOSE DE PAGO",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = OnSurface,
                            letterSpacing = 1.sp
                        )
                    }

                    // Subtotal de productos
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Subtotal de productos",
                            color = OnSurfaceVariant,
                            fontSize = 13.sp
                        )
                        Text(
                            text = "S/ 42.00",
                            color = OnSurface,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Envase biodegradable
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Compost,
                                contentDescription = null,
                                tint = PrimaryYellow,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "Envase biodegradable para llevar",
                                color = OnSurfaceVariant,
                                fontSize = 13.sp
                            )
                        }
                        Text(
                            text = "S/ 1.00",
                            color = OnSurface,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    HorizontalDivider(
                        color = SurfaceContainerHighest,
                        modifier = Modifier.padding(vertical = 4.dp) // Divisor más compacto
                    )

                    // Total a Pagar e IGV
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(0.dp)
                        ) {
                            Text(
                                text = "Total a Pagar",
                                color = OnSurface,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp
                            )
                            Text(
                                text = "IGV incluido",
                                color = OnSurfaceVariant,
                                fontSize = 11.sp
                            )
                        }
                        Text(
                            text = "S/ 43.00",
                            color = PrimaryYellow,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }

            // === 5. BOTÓN DE CONFIRMACIÓN ===
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Tarjeta informativa de la cocina (Estilo Stitch)
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = SurfaceContainer,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Speed, // Icono de velocímetro/rapidez
                            contentDescription = null,
                            tint = PrimaryYellow,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "Al confirmar, la cocina recibirá tu comanda de inmediato para iniciar la preparación.",
                            color = OnSurface,
                            fontSize = 12.sp,
                            lineHeight = 16.sp,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                // Botón principal de Confirmar Pedido
                Button(
                    onClick = { /* Lógica de confirmación */ },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryContainer,
                        contentColor = DarkBackground
                    ),
                    shape = RoundedCornerShape(16.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(62.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Icono de comanda/recibo a la izquierda
                        Icon(
                            imageVector = Icons.Default.Receipt,
                            contentDescription = null,
                            tint = DarkBackground,
                            modifier = Modifier.size(26.dp)
                        )

                        // Texto central en 2 líneas
                        Text(
                            text = "Confirmar Pedido y Generar\nCódigo",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkBackground,
                            lineHeight = 16.sp,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )

                        // Precio alineado verticalmente en 2 líneas (S/ arriba, 43.00 abajo)
                        Column(
                            horizontalAlignment = Alignment.End,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "S/",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = DarkBackground,
                                lineHeight = 13.sp
                            )
                            Text(
                                text = "43.00",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = DarkBackground,
                                lineHeight = 18.sp
                            )
                        }
                    }
                }
            }
        }
    }
}