package com.foodexpress
import kotlin.math.roundToInt

open class Producto(
    val nombre: String,
    val precioBase: Int,
    val categoria: String,
    val tiempoPrepSeg: Int
) {
    init { require(precioBase >= 0) { "Precio negativo para $nombre" } }
    open fun precioFinal(): Int = precioBase
    override fun toString(): String = "$nombre - ${Formateo.clp(precioFinal())}"
}

enum class Tamano{ PEQUENO, MEDIANO, GRANDE }

class Comida(
    nombre: String,
    precioBase: Int,
    val premium: Boolean = false,
    tiempoPrepSeg: Int
) : Producto(nombre, precioBase, "Comida", tiempoPrepSeg) {
    override fun precioFinal(): Int {
        val factor = if (premium) 1.15 else 1.0
        return (precioBase * factor).roundToInt()
    }
    override fun toString(): String =
        if (premium) "$nombre (Premium) - ${Formateo.clp(precioFinal())}"
        else super.toString()
}

class Bebida(
    nombre: String,
    precioBase: Int,
    val tamano: Tamano,
    tiempoPrepSeg: Int
) : Producto(nombre, precioBase, "Bebida", tiempoPrepSeg) {
    override fun precioFinal(): Int {
        val factor = when (tamano) {
            Tamano.PEQUENO -> 0.90
            Tamano.MEDIANO -> 1.15
            Tamano.GRANDE -> 1.30
        }
        return (precioBase * factor).roundToInt()
    }

    override fun toString(): String =
        "$nombre ${tamano.name.lowercase().replaceFirstChar { it.uppercase() }} - ${Formateo.clp(precioFinal())}"
}

object Formateo {
    fun clp(n: Int): String {
        val nf = java.text.NumberFormat.getCurrencyInstance(java.util.Locale("es", "CL"))
        nf.maximumFractionDigits = 0
        return nf.format(n)
    }
}

enum class TipoCliente(val descuentoPorc: Int) { REGULAR(5), VIP(10), PREMIUM(15) }









