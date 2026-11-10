package com.example.burgerbroasterapp.presentation.common

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.burgerbroasterapp.R

@Composable
fun AppBottomBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF1A1A1A)) // Fondo gris oscuro/negro
            .padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        // BOTÓN IZQUIERDO: Hacer Pedido
        Row(
            modifier = Modifier
                .weight(1f)
                .clickable { /* Navegar a menú */ },
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_hacer_pedido),
                contentDescription = "Hacer Pedido",
                tint = Color(0xFFFACC15), // Amarillo
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Hacer\nPedido",
                color = Color(0xFFFACC15),
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                lineHeight = 16.sp
            )
        }

        // BOTÓN DERECHO: Mis Pedidos / Estado
        Row(
            modifier = Modifier
                .weight(1f)
                .clickable { /* Navegar a estado de pedidos */ },
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Box para superponer el puntito rojo sobre la esquina del icono de la boleta
            Box {
                Icon(
                    painter = painterResource(id = R.drawable.ic_pedido_estado),
                    contentDescription = "Mis Pedidos",
                    tint = Color(0xFFFFECCC), // Color crema claro
                    modifier = Modifier
                        .size(28.dp)
                        .padding(top = 2.dp, end = 2.dp)
                )
                // Puntito rojo de notificación
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .align(Alignment.TopEnd)
                        .background(Color(0xFFDC2626), CircleShape)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Mis Pedidos /\nEstado",
                color = Color(0xFFFFECCC),
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                lineHeight = 16.sp
            )
        }
    }
}