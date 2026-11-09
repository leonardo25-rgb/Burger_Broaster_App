package com.example.burgerbroasterapp.presentation.screens.pago

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Money
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.burgerbroasterapp.presentation.common.OrderDetailCard
import com.example.burgerbroasterapp.presentation.common.PaymentMethodCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfirmarPagoScreen() {
    var nombreCliente by remember { mutableStateOf("Carlos Mendoza") }
    var metodoPagoSeleccionado by remember { mutableStateOf("Yape") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Confirmar y Pagar",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE6E1DF)
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { /* Acción vacía de diseño */ }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = Color(0xFFE6E1DF)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF141312)
                )
            )
        },
        containerColor = Color(0xFF141312)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Resumen de Productos
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF211F1E)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "RESUMEN DE PRODUCTOS (2)",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFD5C4AC),
                        letterSpacing = 1.sp
                    )

                    OrderDetailCard(
                        cantidad = 1,
                        nombre = "Salchipapa Salvaje Mixta",
                        precio = "S/ 24.00",
                        descripcion = "Con huevo montado, tocino crujiente. Salsas: Mayonesa ahumada, Ají pollero, Kétchup."
                    )

                    OrderDetailCard(
                        cantidad = 1,
                        nombre = "Hamburguesa Royal Smash",
                        precio = "S/ 19.00",
                        descripcion = "Carne 160g, queso cheddar fundido, huevo frito. Salsas: Mayonesa, Tártara, Ají."
                    )
                }
            }

            // 2. Datos de Recojo
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF211F1E)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "DATOS DE RECOJO",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFD5C4AC),
                        letterSpacing = 1.sp
                    )

                    OutlinedTextField(
                        value = nombreCliente,
                        onValueChange = { nombreCliente = it },
                        label = { Text("Nombre de quien recoge") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = null,
                                tint = Color(0xFFFFB703)
                            )
                        },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFFFFB703),
                            unfocusedBorderColor = Color(0xFF514532),
                            focusedLabelColor = Color(0xFFFFB703),
                            unfocusedLabelColor = Color(0xFFD5C4AC),
                            focusedTextColor = Color(0xFFE6E1DF),
                            unfocusedTextColor = Color(0xFFE6E1DF)
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // 3. Métodos de Pago
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF211F1E)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "MÉTODO DE PAGO",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFD5C4AC),
                        letterSpacing = 1.sp
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        PaymentMethodCard(
                            titulo = "Yape / Plin",
                            subtitulo = "Billetera Móvil instantánea",
                            icon = Icons.Default.PhoneAndroid,
                            selected = metodoPagoSeleccionado == "Yape",
                            onClick = { metodoPagoSeleccionado = "Yape" }
                        )
                        PaymentMethodCard(
                            titulo = "Tarjeta de Crédito / Débito",
                            subtitulo = "Visa, Mastercard (POS en tienda)",
                            icon = Icons.Default.CreditCard,
                            selected = metodoPagoSeleccionado == "Tarjeta",
                            onClick = { metodoPagoSeleccionado = "Tarjeta" }
                        )
                        PaymentMethodCard(
                            titulo = "Efectivo",
                            subtitulo = "Pago exacto en Caja al recojo",
                            icon = Icons.Default.Money,
                            selected = metodoPagoSeleccionado == "Efectivo",
                            onClick = { metodoPagoSeleccionado = "Efectivo" }
                        )
                    }
                }
            }

            // 4. Totales
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF2B2A28)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Subtotal productos", color = Color(0xFFD5C4AC), fontSize = 13.sp)
                        Text("S/ 43.00", color = Color(0xFFD5C4AC), fontSize = 13.sp)
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Empaque ecológico / Envío", color = Color(0xFFD5C4AC), fontSize = 13.sp)
                        Text("Gratis (Local)", color = Color(0xFFFFB703), fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    }
                    HorizontalDivider(
                        color = Color(0xFF363433),
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Verified,
                                contentDescription = null,
                                tint = Color(0xFFFFB703),
                                modifier = Modifier.size(18.dp)
                            )
                            Text("Total a Pagar", color = Color(0xFFE6E1DF), fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                        Text(
                            text = "S/ 43.00",
                            color = Color(0xFFFFDBA0),
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }

            // 5. Botón de Confirmación estático
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFFB703),
                    contentColor = Color(0xFF6B4B00)
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text(
                    text = "CONFIRMAR Y GENERAR CÓDIGO",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}