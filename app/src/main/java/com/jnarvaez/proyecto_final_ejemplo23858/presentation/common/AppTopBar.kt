package com.jnarvaez.proyecto_final_ejemplo23858.presentation.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.jnarvaez.proyecto_final_ejemplo23858.R
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.navigation.RutasNav
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BgDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BorderDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.GreenDarkBg
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.GreenSuccess
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextPrimary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextSecondary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.YellowLight
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.YellowPrimary

@Composable
fun AppTopBar(navController: NavHostController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val ruta = navBackStackEntry?.destination?.route
    val titulo = RutasNav.getTitulo(ruta)
    val esAdmin = ruta?.startsWith("admin") == true
    val mostrarBotonBack = ruta == RutasNav.LOGIN ||
            ruta == RutasNav.REGISTRO ||
            ruta?.startsWith("personalizar") == true ||
            ruta == RutasNav.CHECKOUT ||
            ruta == RutasNav.PERFIL ||
            ruta?.startsWith("admin_form_producto") == true

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(BgDark)
            .statusBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (mostrarBotonBack) {
                IconButton(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = null,
                        tint = TextPrimary,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
            }

            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo",
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
            )

            Spacer(modifier = Modifier.width(10.dp))

            if (esAdmin) {
                Text(
                    text = "B&B",
                    color = YellowPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(modifier = Modifier.weight(1f))
                Surface(
                    shape = CircleShape,
                    color = GreenDarkBg
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .background(GreenSuccess, CircleShape)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Abierto",
                            color = GreenSuccess,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            } else {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = titulo,
                        color = TextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    if (ruta == RutasNav.MENU || ruta == RutasNav.FAVORITOS || ruta == RutasNav.PEDIDOS) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .background(YellowPrimary, CircleShape)
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = "Recojo en Local - Mostrador Central (15-20 min)",
                                color = TextSecondary,
                                fontSize = 11.sp,
                                maxLines = 1
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            IconButton(
                onClick = {
                    if (!esAdmin && ruta != RutasNav.LOGIN && ruta != RutasNav.REGISTRO) {
                        navController.navigate(RutasNav.PERFIL)
                    }
                },
                modifier = Modifier
                    .size(34.dp)
                    .background(YellowLight.copy(alpha = 0.25f), CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    tint = YellowLight,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
        HorizontalDivider(thickness = 1.dp, color = BorderDark)
    }
}