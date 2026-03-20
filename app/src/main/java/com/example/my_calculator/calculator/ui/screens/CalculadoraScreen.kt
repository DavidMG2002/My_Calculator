package com.example.my_calculator.calculator.ui.screens

import android.content.res.Configuration
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.my_calculator.calculator.CalculadoraViewModel
import com.example.my_calculator.calculator.ui.components.clickableNoRipple
import com.example.my_calculator.calculator.ui.sections.BarraSuperior
import com.example.my_calculator.calculator.ui.sections.BotonesBasicos
import com.example.my_calculator.calculator.ui.sections.DisplaySection
import com.example.my_calculator.historial.ui.HistorialScreen

@Composable
fun CalculadoraScreen(
    viewModel: CalculadoraViewModel = viewModel(),
    onVerHistorial: () -> Unit = {}
) {
    val vm     = viewModel<CalculadoraViewModel>()
    val estado = vm.estado
    val esLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE

    // Bloques reutilizables
    val barra    = @Composable { BarraSuperior(vm.mostrarCientifica, estado.modoGrados, { vm.toggleCientifica() }, { vm.onAccion("GRAD") }) }
    val display  = @Composable { DisplaySection(estado.expresion, estado.display) { vm.toggleHistorial() } }
    val botones  = @Composable { c: Boolean -> BotonesBasicos(estado, { vm.onAccion(it) }, c) }

    Box(
        modifier = Modifier.fillMaxSize().background(Color.Black).statusBarsPadding().navigationBarsPadding()
    ) {
        if (vm.mostrarHistorial) {
            HistorialScreen(estado.historial, { vm.cerrarHistorial() }) { vm.onAccion("AC") }
        } else {
            if (esLandscape) {
                Row(Modifier.fillMaxSize()) {
                    Column(Modifier.weight(1f).fillMaxHeight().padding(12.dp), Arrangement.Bottom) {
                        barra(); Spacer(Modifier.weight(1f)); display()
                    }
                    Column(Modifier.weight(1f).fillMaxHeight(), Arrangement.Bottom) { botones(true) }
                }
            } else {
                Column(Modifier.fillMaxSize()) {
                    barra(); display(); Spacer(Modifier.weight(1f)); botones(false)
                }
            }

            AnimatedVisibility(vm.mostrarCientifica, enter = fadeIn(tween(300)), exit = fadeOut(tween(250)), modifier = Modifier.matchParentSize()) {
                Box(Modifier.matchParentSize().background(Color.Black.copy(alpha = 0.4f)).clickableNoRipple { vm.cerrarCientifica() })
            }

            AnimatedVisibility(
                vm.mostrarCientifica,
                enter = slideInVertically(initialOffsetY = { it }, animationSpec = tween(300)) + fadeIn(tween(300)),
                exit  = slideOutVertically(targetOffsetY = { it }, animationSpec = tween(250)) + fadeOut(tween(250)),
                modifier = Modifier.align(Alignment.BottomCenter)
            ) {
                DrawerCientifico(estado, { vm.onAccion(it) }) { vm.cerrarCientifica() }
            }
        }
    }
}