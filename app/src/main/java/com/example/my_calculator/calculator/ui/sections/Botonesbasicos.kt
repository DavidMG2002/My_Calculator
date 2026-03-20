package com.example.my_calculator.calculator.ui.sections
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.my_calculator.calculator.CalculadoraEstado
import com.example.my_calculator.calculator.ui.components.BotonCalc
import com.example.my_calculator.theme.ColorBotonClaro
import com.example.my_calculator.theme.ColorBotonGris
import com.example.my_calculator.theme.ColorBotonNaranja
import com.example.my_calculator.theme.ColorTexto
import com.example.my_calculator.theme.ColorTextoGris

@Composable
fun BotonesBasicos(estado: CalculadoraEstado, onAccion: (String) -> Unit, compact: Boolean = false) {
    val textoAC   = if (estado.display == "0" && estado.primerOperando == null) "AC" else "C"
    val espaciado = if (compact) 6.dp  else 10.dp
    val paddingV  = if (compact) 4.dp  else 8.dp
    val tamBoton  = if (compact) 52.dp else 76.dp
    val fSize     = if (compact) 20    else 26

    @Composable
    fun RowScope.Btn(texto: String, esNaranja: Boolean = false, accion: String = texto) =
        BotonCalc(texto, if (esNaranja) ColorBotonNaranja else if (texto == textoAC || texto == "±" || texto == "%") ColorBotonClaro else ColorBotonGris,
            if (texto == textoAC || texto == "±" || texto == "%") ColorTextoGris else ColorTexto,
            Modifier.weight(1f), fSize, tamBoton) { onAccion(accion) }

    Column(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = paddingV),
        verticalArrangement = Arrangement.spacedBy(espaciado)) {
        Row(Modifier.fillMaxWidth(), Arrangement.spacedBy(espaciado)) { Btn(textoAC); Btn("±"); Btn("%"); Btn("÷", true) }
        Row(Modifier.fillMaxWidth(), Arrangement.spacedBy(espaciado)) { Btn("7"); Btn("8"); Btn("9"); Btn("×", true) }
        Row(Modifier.fillMaxWidth(), Arrangement.spacedBy(espaciado)) { Btn("4"); Btn("5"); Btn("6"); Btn("−", true) }
        Row(Modifier.fillMaxWidth(), Arrangement.spacedBy(espaciado)) { Btn("1"); Btn("2"); Btn("3"); Btn("+", true) }
        Row(Modifier.fillMaxWidth(), Arrangement.spacedBy(espaciado)) { Btn("0"); Btn(","); Btn("⌫"); Btn("=", true) }
        Spacer(Modifier.height(8.dp))
    }
}