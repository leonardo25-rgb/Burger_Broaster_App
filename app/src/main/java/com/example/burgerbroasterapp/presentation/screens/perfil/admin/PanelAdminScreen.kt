package com.example.burgerbroasterapp.presentation.screens.perfil.admin


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.burgerbroasterapp.ui.theme.DarkBackground
import com.example.burgerbroasterapp.ui.theme.PrimaryYellow
import com.example.burgerbroasterapp.ui.theme.SurfaceDark

@Composable
fun PanelAdminScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text(
            "Panel Administrativo",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "Resumen general del negocio",
            color = Color.LightGray,
            fontSize = 14.sp
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                modifier = Modifier.weight(1f),
                color = SurfaceDark,
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(
                    modifier = Modifier.padding(15.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        "Pedidos de hoy",
                        color = Color.LightGray,
                        fontSize = 12.sp
                    )

                    Text(
                        "0",
                        color = PrimaryYellow,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Surface(
                modifier = Modifier.weight(1f),
                color = SurfaceDark,
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(
                    modifier = Modifier.padding(15.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        "Ventas de hoy",
                        color = Color.LightGray,
                        fontSize = 12.sp
                    )

                    Text(
                        "S/ 0.00",
                        color = PrimaryYellow,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Text(
            "Administración",
            color = PrimaryYellow,
            fontWeight = FontWeight.Bold
        )

        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = SurfaceDark,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, Color(0xFF393735))
        ) {
            Text(
                text = "📋  Gestión de Pedidos",
                color = Color.White,
                fontSize = 16.sp,
                modifier = Modifier.padding(20.dp)
            )
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = SurfaceDark,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, Color(0xFF393735))
        ) {
            Text(
                text = "🍔  Gestión de Productos",
                color = Color.White,
                fontSize = 16.sp,
                modifier = Modifier.padding(20.dp)
            )
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = SurfaceDark,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, Color(0xFF393735))
        ) {
            Text(
                text = "📊  Gestión de Ventas",
                color = Color.White,
                fontSize = 16.sp,
                modifier = Modifier.padding(20.dp)
            )
        }
    }
}
