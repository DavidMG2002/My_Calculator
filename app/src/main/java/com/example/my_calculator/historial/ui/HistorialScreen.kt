package com.example.my_calculator.historial.ui
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.my_calculator.theme.ColorBotonGris
import com.example.my_calculator.theme.ColorBotonNaranja
import com.example.my_calculator.theme.ColorTexto
@Composable
fun HistorialScreen(historial: List<String>, onCerrar: () -> Unit, onLimpiar: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, Alignment.CenterVertically) {
            Text("Historial", color = ColorTexto, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                TextButton(onClick = onLimpiar) { Text("Limpiar", color = ColorBotonNaranja) }
                TextButton(onClick = onCerrar)  { Text("Cerrar",  color = ColorBotonNaranja) }
            }
        }
        Spacer(Modifier.height(12.dp))
        if (historial.isEmpty()) {
            Box(Modifier.fillMaxSize(), Alignment.Center) {
                Text("Sin historial", color = Color(0xFF8E8E93), fontSize = 16.sp)
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(historial.reversed()) { item ->
                    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = ColorBotonGris)) {
                        Text(item, color = ColorTexto, fontSize = 16.sp,
                            modifier = Modifier.padding(14.dp), textAlign = TextAlign.End)
                    }
                }
            }
        }
    }
}