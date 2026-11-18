package com.example.burgerbroasterapp.presentation.screens.perfil.principal

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.burgerbroasterapp.ui.theme.DarkBackground
import com.example.burgerbroasterapp.ui.theme.PrimaryYellow
import com.example.burgerbroasterapp.ui.theme.SurfaceDark

@Composable
fun PerfilScreen(
    nombreCliente: String = "Ramón Castilla",
    onNavigateToPago: () -> Unit = {},
    onNavigateToAccesoPersonal: () -> Unit = {},
    onNavigateToDatosPersonales: () -> Unit = {},
    onNavigateToDireccion: () -> Unit = {}
) {
    // Contenido puro de la pantalla sin Scaffold ni bottomBar propia
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Foto de perfil
        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
                .background(Color(0xFF393939)),
            contentAlignment = Alignment.Center
        ) {
            Text("👤", fontSize = 55.sp)
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = nombreCliente,
            color = Color.White,
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(18.dp))

        HorizontalDivider(color = Color(0xFF393735))

        Spacer(modifier = Modifier.height(12.dp))

        // Datos Personales
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp)
                .clip(RoundedCornerShape(15.dp))
                .clickable {
                    onNavigateToDatosPersonales()
                },
            color = SurfaceDark,
            shape = RoundedCornerShape(15.dp),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                Color(0xFF393735)
            )
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 17.dp, vertical = 17.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("👤", fontSize = 24.sp)
                Spacer(modifier = Modifier.width(18.dp))
                Text(
                    text = "Datos Personales",
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.weight(1f)
                )
                Text(text = "›", color = PrimaryYellow, fontSize = 30.sp, fontWeight = FontWeight.Bold)
            }
        }

        // Historial de Pedidos
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp)
                .clip(RoundedCornerShape(15.dp))
                .clickable { },
            color = SurfaceDark,
            shape = RoundedCornerShape(15.dp),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                Color(0xFF393735)
            )
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 17.dp, vertical = 17.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("🛍️", fontSize = 24.sp)
                Spacer(modifier = Modifier.width(18.dp))
                Text(
                    text = "Historial de Pedidos",
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.weight(1f)
                )
                Text(text = "›", color = PrimaryYellow, fontSize = 30.sp, fontWeight = FontWeight.Bold)
            }
        }

        // Métodos de Pago
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp)
                .clip(RoundedCornerShape(15.dp))
                .clickable { onNavigateToPago() },
            color = SurfaceDark,
            shape = RoundedCornerShape(15.dp),
            border = androidx.compose.foundation.BorderStroke(
                2.dp,
                PrimaryYellow
            )
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 17.dp, vertical = 17.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("💳", fontSize = 24.sp)
                Spacer(modifier = Modifier.width(18.dp))
                Text(
                    text = "Métodos de Pago",
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.weight(1f)
                )
                Text(text = "›", color = PrimaryYellow, fontSize = 30.sp, fontWeight = FontWeight.Bold)
            }
        }

        // Dirección
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp)
                .clip(RoundedCornerShape(15.dp))
                .clickable {
                    onNavigateToDireccion()
                },
            color = SurfaceDark,
            shape = RoundedCornerShape(15.dp),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                Color(0xFF393735)
            )
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 17.dp, vertical = 17.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("📍", fontSize = 24.sp)
                Spacer(modifier = Modifier.width(18.dp))
                Text(
                    text = "Dirección",
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.weight(1f)
                )
                Text(text = "›", color = PrimaryYellow, fontSize = 30.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        // Acceso del Personal
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp)
                .clip(RoundedCornerShape(15.dp))
                .clickable {
                    onNavigateToAccesoPersonal()
                },
            color = SurfaceDark,
            shape = RoundedCornerShape(15.dp),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                Color(0xFF393735)
            )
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
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.weight(1f)
                )

                Text(
                    text = "›",
                    color = PrimaryYellow,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Cerrar sesión
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .clickable { },
            color = SurfaceDark,
            shape = RoundedCornerShape(14.dp),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                Color(0xFF45413C)
            )
        ) {
            Row(
                modifier = Modifier.padding(17.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("↪", color = Color.LightGray, fontSize = 22.sp)
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    "Cerrar Sesión",
                    color = Color.LightGray,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}