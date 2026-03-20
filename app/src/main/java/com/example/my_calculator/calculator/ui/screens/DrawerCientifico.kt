package com.example.my_calculator.calculator.ui.screens
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.my_calculator.calculator.CalculadoraEstado
import com.example.my_calculator.calculator.ui.components.BotonCiencia
import com.example.my_calculator.calculator.ui.components.clickableNoRipple
import com.example.my_calculator.theme.ColorBotonNaranja
import androidx.compose.foundation.layout.RowScope
@Composable
fun DrawerCientifico(
    estado: CalculadoraEstado,
    onAccion: (String) -> Unit,
    onCerrar: () -> Unit
) {
    // Función local para no repetir Modifier.weight(1f) en cada botón
    @Composable
    fun RowScope.Btn(texto: String, fs: Int = 15, accion: String = texto) =
        BotonCiencia(texto, Modifier.weight(1f), fs) { onAccion(accion) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
            .background(Color(0xFF111111))
            .padding(horizontal = 12.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Handle
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Box(modifier = Modifier.width(40.dp).height(4.dp).clip(CircleShape)
                .background(Color(0xFF555555)).clickableNoRipple { onCerrar() })
        }

        // DEG / RAD
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            TextButton(onClick = { onAccion("GRAD") }) {
                Text(if (estado.modoGrados) "DEG" else "RAD", color = ColorBotonNaranja, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
        }

        // Filas de botones
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            Btn("sin"); Btn("cos"); Btn("tan"); Btn("log"); Btn("ln")
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            Btn("sin⁻¹", 11, "asin"); Btn("cos⁻¹", 11, "acos"); Btn("tan⁻¹", 11, "atan"); Btn("x²"); Btn("x³")
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            Btn("xʸ"); Btn("√"); Btn("1/x", 13); Btn("eˣ"); Btn("x!", accion = "!")
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            Btn("π"); Btn("e"); Btn("Rand", 13); Btn("("); Btn(")")
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}