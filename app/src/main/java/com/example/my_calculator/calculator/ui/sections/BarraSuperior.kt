package com.example.my_calculator.calculator.ui.sections

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.my_calculator.calculator.ui.components.clickableNoRipple
import com.example.my_calculator.theme.ColorBotonNaranja

@Composable
fun BarraSuperior(
    mostrarCientifica: Boolean,
    modoGrados: Boolean,
    onToggleCientifica: () -> Unit,
    onToggleGrados: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.End,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(if (mostrarCientifica) ColorBotonNaranja else Color(0xFF1C1C1E))
                .clickableNoRipple { onToggleCientifica() },
            contentAlignment = Alignment.Center
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                repeat(3) {
                    Box(
                        modifier = Modifier
                            .width(18.dp)
                            .height(2.dp)
                            .background(Color.White)
                    )
                }
            }
        }
    }
}