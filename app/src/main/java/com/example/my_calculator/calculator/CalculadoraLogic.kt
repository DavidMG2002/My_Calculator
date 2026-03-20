package com.example.my_calculator.calculator
import com.example.my_calculator.calculator.CalculadoraEstado
import kotlin.math.*
fun procesarAccion(accion: String, estado: CalculadoraEstado): CalculadoraEstado {
    val v = estado.display.replace(",", ".").toDoubleOrNull() ?: 0.0
    fun res(x: Double) = estado.copy(display = formatear(x), esperandoOperando = true)

    return when (accion) {
        "0","1","2","3","4","5","6","7","8","9" -> {
            if (estado.esperandoOperando) estado.copy(display = accion, esperandoOperando = false)
            else estado.copy(display = (if (estado.display == "0") accion else estado.display + accion).take(12))
        }
        ","  -> when {
            estado.esperandoOperando        -> estado.copy(display = "0,", esperandoOperando = false)
            !estado.display.contains(",")   -> estado.copy(display = estado.display + ",")
            else                            -> estado
        }
        "AC" -> CalculadoraEstado()
        "C"  -> estado.copy(display = "0", esperandoOperando = false)
        "⌫"  -> estado.copy(display = if (estado.display.length > 1) estado.display.dropLast(1) else "0")
        "+","−","×","÷","xʸ" -> {
            if (estado.operador != null && !estado.esperandoOperando) {
                val r = calcular(estado.primerOperando ?: 0.0, v, estado.operador!!)
                estado.copy(display = formatear(r), expresion = "${formatear(r)} $accion", primerOperando = r, operador = accion, esperandoOperando = true)
            } else {
                estado.copy(expresion = "${estado.display} $accion", primerOperando = v, operador = accion, esperandoOperando = true)
            }
        }
        "=" -> {
            if (estado.operador == null) return estado
            val r = calcular(estado.primerOperando?: 0.0, v, estado.operador!!)
            estado.copy(display = formatear(r), expresion = "", primerOperando = null, operador = null, esperandoOperando = true,
                historial = estado.historial + "${estado.expresion} ${estado.display} = ${formatear(r)}")
        }
        "±"   -> estado.copy(display = formatear(-v))
        "%"   -> estado.copy(display = formatear(v / 100.0))
        "x²"  -> res(v.pow(2))
        "x³"  -> res(v.pow(3))
        "√"   -> res(sqrt(v))
        "1/x" -> res(1.0 / v)
        "ln"  -> res(ln(v))
        "log" -> res(log10(v))
        "eˣ"  -> res(exp(v))
        "!"   -> res(v.toInt().let { if (it < 0 || it > 20) Double.NaN else factorial(it).toDouble() })
        "sin" -> res(sin(toRad(v, estado.modoGrados)))
        "cos" -> res(cos(toRad(v, estado.modoGrados)))
        "tan" -> res(tan(toRad(v, estado.modoGrados)))
        "asin"-> res(fromRad(asin(v), estado.modoGrados))
        "acos"-> res(fromRad(acos(v), estado.modoGrados))
        "atan"-> res(fromRad(atan(v), estado.modoGrados))
        "π"   -> estado.copy(display = formatear(Math.PI),       esperandoOperando = false)
        "e"   -> estado.copy(display = formatear(Math.E),        esperandoOperando = false)
        "Rand"-> estado.copy(display = formatear(Math.random()),  esperandoOperando = false)
        "GRAD"-> estado.copy(modoGrados = !estado.modoGrados)
        else  -> estado
    }
}
fun calcular(a: Double, b: Double, op: String): Double = when (op) {
    "+"  -> a + b
    "−"  -> a - b
    "×"  -> a * b
    "÷"  -> if (b != 0.0) a / b else Double.NaN
    "xʸ" -> a.pow(b)
    else -> b
}
fun formatear(valor: Double): String {
    if (valor.isNaN()) return "Error"
    if (valor.isInfinite()) return "∞"
    return if (valor == floor(valor) && abs(valor) < 1e12)
        valor.toLong().toString()
    else "%.10f".format(valor).trimEnd('0').trimEnd('.').replace(".", ",")
}
fun factorial(n: Int): Long = if (n <= 1) 1L else n * factorial(n - 1)
private fun toRad(v: Double, grados: Boolean) = if (grados) Math.toRadians(v) else v
private fun fromRad(v: Double, grados: Boolean) = if (grados) Math.toDegrees(v) else v