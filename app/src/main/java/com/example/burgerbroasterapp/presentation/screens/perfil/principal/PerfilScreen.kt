package com.example.burgerbroasterapp.presentation.screens.perfil.principal

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Fondo = Color(0xFF121212)
private val Superficie = Color(0xFF242424)
private val Amarillo = Color(0xFFFFC107)
private val TextoPrincipal = Color.White
private val TextoSecundario = Color(0xFFBDBDBD)

@Composable
fun PerfilScreen(
    nombreCliente: String,
    onNavigateToPago: () -> Unit,
    onNavigateToPanelAdmin: () -> Unit,
    onNavigateToDatosPersonales: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fondo)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
                .background(Color(0xFF393939)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "👤",
                fontSize = 55.sp
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = nombreCliente,
            color = TextoPrincipal,
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(18.dp))

        HorizontalDivider(color = Color(0xFF393735))

        Spacer(modifier = Modifier.height(12.dp))

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp)
                .clip(RoundedCornerShape(15.dp))
                .clickable {
                    onNavigateToDatosPersonales()
                },
            color = Superficie,
            shape = RoundedCornerShape(15.dp),
            border = BorderStroke(1.dp, Color(0xFF393735))
        ) {
            Row(
                modifier = Modifier.padding(
                    horizontal = 17.dp,
                    vertical = 17.dp
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("👤", fontSize = 24.sp)

                Spacer(modifier = Modifier.width(18.dp))

                Text(
                    text = "Datos Personales",
                    color = TextoPrincipal,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.weight(1f)
                )

                Text(
                    text = "›",
                    color = Amarillo,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp),
            color = Superficie,
            shape = RoundedCornerShape(15.dp),
            border = BorderStroke(1.dp, Color(0xFF393735))
        ) {
            Row(
                modifier = Modifier.padding(
                    horizontal = 17.dp,
                    vertical = 17.dp
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("🛍️", fontSize = 24.sp)

                Spacer(modifier = Modifier.width(18.dp))

                Text(
                    text = "Historial de Pedidos",
                    color = TextoPrincipal,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp)
                .clip(RoundedCornerShape(15.dp))
                .clickable {
                    onNavigateToPago()
                },
            color = Superficie,
            shape = RoundedCornerShape(15.dp),
            border = BorderStroke(1.dp, Color(0xFF393735))
        ) {
            Row(
                modifier = Modifier.padding(
                    horizontal = 17.dp,
                    vertical = 17.dp
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("💳", fontSize = 24.sp)

                Spacer(modifier = Modifier.width(18.dp))

                Text(
                    text = "Métodos de Pago",
                    color = TextoPrincipal,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.weight(1f)
                )

                Text(
                    text = "›",
                    color = Amarillo,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp),
            color = Superficie,
            shape = RoundedCornerShape(15.dp),
            border = BorderStroke(1.dp, Color(0xFF393735))
        ) {
            Row(
                modifier = Modifier.padding(
                    horizontal = 17.dp,
                    vertical = 17.dp
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("📍", fontSize = 24.sp)

                Spacer(modifier = Modifier.width(18.dp))

                Text(
                    text = "Dirección",
                    color = TextoPrincipal,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp)
                .clip(RoundedCornerShape(15.dp))
                .clickable {
                    onNavigateToPanelAdmin()
                },
            color = Superficie,
            shape = RoundedCornerShape(15.dp),
            border = BorderStroke(1.dp, Color(0xFF393735))
        ) {
            Row(
                modifier = Modifier.padding(
                    horizontal = 17.dp,
                    vertical = 17.dp
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("🔐", fontSize = 24.sp)

                Spacer(modifier = Modifier.width(18.dp))

                Text(
                    text = "Acceso del Personal",
                    color = TextoPrincipal,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.weight(1f)
                )

                Text(
                    text = "›",
                    color = Amarillo,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}