package com.example.my_calculator.navegation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.my_calculator.calculator.ui.screens.CalculadoraScreen
import com.example.my_calculator.historial.ui.HistorialScreen
import com.example.my_calculator.calculator.CalculadoraViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

// Define las rutas disponibles en la app
sealed class Pantalla(val ruta: String) {
    object Calculadora : Pantalla("calculadora")
    object Historial   : Pantalla("historial")
}

@Composable
fun AppNavigation() {
    // Controlador de navegación — recuerda en qué pantalla estás
    val navController = rememberNavController()
    // ViewModel compartido entre pantallas
    val viewModel: CalculadoraViewModel = viewModel()

    NavHost(navController = navController, startDestination = Pantalla.Calculadora.ruta) {
        // Pantalla principal
        composable(Pantalla.Calculadora.ruta) {
            CalculadoraScreen(
                viewModel   = viewModel,
                onVerHistorial = { navController.navigate(Pantalla.Historial.ruta) }
            )
        }
        // Pantalla historial
        composable(Pantalla.Historial.ruta) {
            HistorialScreen(
                historial = viewModel.estado.historial,
                onCerrar  = { navController.popBackStack() },
                onLimpiar = { viewModel.onAccion("AC") }
            )
        }
    }
}