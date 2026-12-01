package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.personalizar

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.common.CargandoScreen
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.common.MetaBadge
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BgDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BorderDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.CardDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.CardSurfaceDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.InputDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.RedAccent
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextMuted
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextPrimary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextSecondary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.YellowLight
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.YellowPrimary
import java.util.Locale

@Composable
fun PersonalizarScreen(
    onAgregadoSuccess: () -> Unit,
    viewModel: PersonalizarViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    if (state.estaCargando || state.producto == null) {
        CargandoScreen()
    } else {
        val producto = state.producto!!
        val cremasSeleccionadasCount = state.cremas.count { it.seleccionada }
        val extrasTotal = state.adicionales.sumOf { it.precio * it.cantidad }
        val extrasCount = state.adicionales.sumOf { it.cantidad }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BgDark)
                .verticalScroll(rememberScrollState())
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
            ) {
                Image(
                    painter = painterResource(id = producto.imagenRes),
                    contentDescription = producto.nombre,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Row(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    MetaBadge(text = "MÁS PEDIDO", backgroundColor = YellowPrimary, textColor = BgDark)
                    MetaBadge(text = "EXTRA CROCANTE", backgroundColor = RedAccent, textColor = Color.White)
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(10.dp)
                        .background(BgDark.copy(alpha = 0.85f), RoundedCornerShape(8.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Icon(Icons.Default.AccessTime, contentDescription = null, tint = YellowPrimary, modifier = Modifier.size(12.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = producto.tiempoPreparacion, color = TextPrimary, fontSize = 11.sp)
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = producto.nombre,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = TextPrimary,
                        modifier = Modifier.weight(1f)
                    )
                    Column(horizontalAlignment = Alignment.End) {
                        Text(text = "BASE", fontSize = 10.sp, color = TextSecondary, fontWeight = FontWeight.Bold)
                        Text(
                            text = String.format(Locale.US, "S/ %.2f", producto.precio),
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = YellowPrimary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Receta Insignia • Porción Generosa",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = YellowPrimary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = producto.descripcion,
                    fontSize = 13.sp,
                    color = TextSecondary,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(18.dp))

                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CardDark),
                    border = BorderStroke(1.dp, BorderDark),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Restaurant, contentDescription = null, tint = YellowPrimary, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = "Elige tus cremas", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                                Spacer(modifier = Modifier.width(6.dp))
                                MetaBadge(text = "GRATIS", backgroundColor = YellowPrimary.copy(alpha = 0.25f), textColor = YellowPrimary)
                            }
                            Text(text = "$cremasSeleccionadasCount seleccionadas", fontSize = 11.sp, color = TextSecondary)
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        state.cremas.forEach { crema ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = CardSurfaceDark,
                                border = BorderStroke(1.dp, if (crema.seleccionada) YellowLight else BorderDark),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .clickable { viewModel.toggleCrema(crema.id) }
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(text = crema.nombre, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                                            if (crema.esPicante) {
                                                Spacer(modifier = Modifier.width(6.dp))
                                                MetaBadge(text = "PICANTE", backgroundColor = RedAccent, textColor = Color.White)
                                            }
                                        }
                                        Text(text = crema.descripcion, fontSize = 11.sp, color = TextSecondary)
                                    }
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier
                                            .size(22.dp)
                                            .background(
                                                if (crema.seleccionada) YellowLight else InputDark,
                                                RoundedCornerShape(6.dp)
                                            )
                                    ) {
                                        if (crema.seleccionada) {
                                            Icon(Icons.Default.Check, contentDescription = null, tint = BgDark, modifier = Modifier.size(14.dp))
                                        }
                                    }
                                }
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
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.AddCircleOutline, contentDescription = null, tint = YellowPrimary, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = "¿Deseas agregar extras?", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                            }
                            Text(
                                text = String.format(Locale.US, "%d ítems (+S/ %.2f)", extrasCount, extrasTotal),
                                fontSize = 11.sp,
                                color = YellowPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        state.adicionales.forEach { adicional ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = CardSurfaceDark,
                                border = BorderStroke(1.dp, BorderDark),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(text = adicional.nombre, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                                        Text(
                                            text = String.format(Locale.US, "+S/ %.2f", adicional.precio),
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = YellowPrimary
                                        )
                                    }
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        IconButton(
                                            onClick = { viewModel.cambiarCantidadAdicional(adicional.id, -1) },
                                            modifier = Modifier
                                                .size(28.dp)
                                                .background(InputDark, RoundedCornerShape(6.dp))
                                        ) {
                                            Icon(Icons.Default.Remove, contentDescription = null, tint = TextPrimary, modifier = Modifier.size(14.dp))
                                        }
                                        Text(
                                            text = adicional.cantidad.toString(),
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = TextPrimary,
                                            modifier = Modifier.padding(horizontal = 12.dp)
                                        )
                                        IconButton(
                                            onClick = { viewModel.cambiarCantidadAdicional(adicional.id, 1) },
                                            modifier = Modifier
                                                .size(28.dp)
                                                .background(InputDark, RoundedCornerShape(6.dp))
                                        ) {
                                            Icon(Icons.Default.Add, contentDescription = null, tint = TextPrimary, modifier = Modifier.size(14.dp))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(text = "Instrucciones especiales", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = state.instrucciones,
                    onValueChange = viewModel::onInstruccionesChange,
                    placeholder = { Text("Ej. papas bien doradas, todas las salsas servidas aparte en potecitos...", fontSize = 12.sp, color = TextMuted) },
                    minLines = 3,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = CardDark,
                        unfocusedContainerColor = CardDark,
                        focusedBorderColor = YellowPrimary,
                        unfocusedBorderColor = BorderDark,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(18.dp))

                Button(
                    onClick = { viewModel.agregarPersonalizado(onAgregadoSuccess) },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = YellowPrimary, contentColor = BgDark),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Text(
                        text = String.format(Locale.US, "Agregar a Bandeja • S/ %.2f", state.totalCalculado),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}