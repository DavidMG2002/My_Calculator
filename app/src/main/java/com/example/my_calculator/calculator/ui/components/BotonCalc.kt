package com.example.my_calculator.calculator.ui.components
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.my_calculator.theme.ColorBotonCiencia
import com.example.my_calculator.theme.ColorTextoNaranja

@Composable
fun BotonCalc(
    texto: String,
    fondo: Color,
    textoColor: Color,
    modifier: Modifier = Modifier,
    fontSize: Int = 26,
    size: Dp = 76.dp,  // nuevo
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .size(size)          // reemplaza aspectRatio(1f)
            .clip(CircleShape)
            .background(fondo)
            .clickableNoRipple { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(texto, color = textoColor, fontSize = fontSize.sp, fontWeight = FontWeight.Medium, textAlign = TextAlign.Center)
    }
}
@Composable
fun BotonCalcAncho(
    texto: String,
    fondo: Color,
    textoColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .height(76.dp)
            .clip(RoundedCornerShape(50.dp))
            .background(fondo)
            .clickableNoRipple { onClick() }
            .padding(start = 28.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(
            texto,
            color = textoColor,
            fontSize = 26.sp,
            fontWeight = FontWeight.Medium
        )
    }
}
@Composable
fun BotonCiencia(
    texto: String,
    modifier: Modifier = Modifier,
    fontSize: Int = 15,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .height(48.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(ColorBotonCiencia)
            .clickableNoRipple { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            texto,
            color = ColorTextoNaranja,
            fontSize = fontSize.sp,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center
        )
    }
}