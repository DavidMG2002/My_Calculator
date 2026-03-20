package com.example.my_calculator.calculator.ui.sections

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.my_calculator.calculator.ui.components.clickableNoRipple
import com.example.my_calculator.theme.ColorTexto

@Composable
fun DisplaySection(expresion: String, display: String, onHistorial: () -> Unit) {
    Column(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp), horizontalAlignment = Alignment.End) {
        if (expresion.isNotEmpty())
            Text(expresion, color = Color(0xFF8E8E93), fontSize = 18.sp, textAlign = TextAlign.End,
                maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.fillMaxWidth())

        Spacer(Modifier.height(4.dp))

        Text(display,
            color      = ColorTexto,
            fontSize   = when {
                display.length > 12 -> 42.sp
                display.length > 8  -> 56.sp
                else                -> 72.sp
            },
            fontWeight = FontWeight.Light,
            textAlign  = TextAlign.End,
            maxLines   = 1,
            overflow   = TextOverflow.Ellipsis,
            modifier   = Modifier.fillMaxWidth().clickableNoRipple { onHistorial() }
        )
    }
}