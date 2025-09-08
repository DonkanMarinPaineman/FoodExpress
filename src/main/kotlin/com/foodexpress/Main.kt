package com.foodexpress
import kotlinx.coroutines.runBlocking
import javax.swing.ComponentInputMap

fun main() = runBlocking {
    println("- - - - - F O O D E X P R E S S - - - - -")

    val catalogo = GestorPedidos.catalogoInicial()
    println("Catalogo Disponible:")
    catalogo.forEachIndexed { idx, p -> println("${idx + 1}. $p") }
    print("Seleccione productos (separados por coma) :")
    val indicesInput = readlnOrNull().orEmpty()
    val elegidos = parsearIndices(indicesInput, catalogo)
    if (elegidos.isEmpty()) {
        println("No se selecciono nada.")
        return@runBlocking
    }

    print("Tipo de cliente (regular/vip/premium):")
    val tipoStr = readlnOrNull().orEmpty().trim().lowercase()
    val tipo = when (tipoStr) {
        "vip"       -> TipoCliente.VIP
        "premium"   -> TipoCliente.PREMIUM
        else        -> TipoCliente.REGULAR
    }

    println("Procesando pedido...")
    GestorPedidos.procesarPedido(elegidos) { estado ->
        when (estado) {
            is EstadoPedido.Pendiente   -> println("Estado: Pendiente")
            is EstadoPedido.EnPreparacion -> println("Estado: En preparacion")
            is EstadoPedido.Listo       -> println(resumen(elegidos, tipo))
            is EstadoPedido.Error      -> println("Estado: Error - ${estado.mensaje}")

        }
    }

}

fun parsearIndices(input: String, catalogo: List<Producto>): List<Producto> = input
    .split(",")
    .mapNotNull { it.trim().toIntOrNull() }
    .mapNotNull { idx -> catalogo.getOrNull(idx - 1) }

fun resumen(items: List<Producto>, tipo: TipoCliente): String {
    val sb = StringBuilder()
    sb.appendLine("- - - - - RESUMEN DEL PEDIDO - - - - -")
    items.forEach { p ->
        sb.appendLine("- ${p.nombre}${detalleExtra(p)}: ${Formateo.clp(p.precioFinal())}")

    }
    val sub     = GestorPedidos.subtotal(items)
    val desc    = GestorPedidos.descuento(sub, tipo)
    val base    = sub - desc
    val iva     = GestorPedidos.iva(base)
    val total = GestorPedidos.total(sub, desc, iva)
    sb.appendLine("Subtotal: ${Formateo.clp(sub)}")
    sb.appendLine("Descuento ${tipo.name} (${tipo.descuentoPorc}%): -${Formateo.clp(desc)}")
    sb.appendLine("IVA (19%): ${Formateo.clp(iva)}")
    sb.appendLine("TOTAL: ${Formateo.clp(total)}")
    sb.append("Estado final: Listo")
    return sb.toString()
}

fun detalleExtra(p: Producto): String = when (p) {
    is Comida -> if (p.premium) "(Premium)" else ""
    is Bebida -> "(${p.tamano.name.lowercase().replaceFirstChar { it.uppercase() }})"
    else -> ""
}
















