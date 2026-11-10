package com.example.burgerbroasterapp.presentation.common

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.burgerbroasterapp.ui.theme.*

@Composable
fun PaymentMethodCard(
    titulo: String,
    subtitulo: String,
    icon: ImageVector,
    selected: Boolean,
    modifier: Modifier = Modifier, // <--- Primer parámetro opcional
    isRecommended: Boolean = false,
    onClick: () -> Unit
) {
    val bgColor = if (selected) SurfaceContainerHighest.copy(alpha = 0.5f) else SurfaceContainer

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() },
        color = bgColor,
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Radio botón circular con centro oscuro
            Box(
                modifier = Modifier
                    .size(20.dp)
                    .then(
                        if (selected) Modifier.border(2.dp, PrimaryContainer, CircleShape)
                        else Modifier.background(SurfaceContainerHighest, CircleShape)
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (selected) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(DarkBackground)
                    )
                }
            }

            // Textos principales compactos
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(0.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = titulo,
                        color = OnSurface,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    if (isRecommended) {
                        Surface(
                            color = PrimaryContainer,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "Recomendado",
                                color = DarkBackground,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp)
                            )
                        }
                    }
                }
                Text(
                    text = subtitulo,
                    color = OnSurfaceVariant,
                    fontSize = 11.sp
                )
            }

            // Icono derecho
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) PrimaryContainer else OutlineColor,
                modifier = Modifier.size(22.dp)
            )
        }
    }
}