package com.example.my_calculator.calculator

data class CalculadoraEstado(
    val display: String = "0",
    val expresion: String = "",
    val primerOperando: Double? = null,
    val operador: String? = null,
    val esperandoOperando: Boolean = false,
    val historial: List<String> = emptyList(),
    val modoGrados: Boolean = true
)