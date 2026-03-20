package com.example.my_calculator.calculator
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class CalculadoraViewModel : ViewModel() {

    var estado          by mutableStateOf(CalculadoraEstado()); private set
    var mostrarHistorial by mutableStateOf(false);              private set
    var mostrarCientifica by mutableStateOf(false);             private set

    fun onAccion(accion: String)  { estado = procesarAccion(accion, estado)
    }
    fun toggleHistorial()         { mostrarHistorial  = !mostrarHistorial }
    fun toggleCientifica()        { mostrarCientifica = !mostrarCientifica }
    fun cerrarHistorial()         { mostrarHistorial  = false }
    fun cerrarCientifica()        { mostrarCientifica = false }
}