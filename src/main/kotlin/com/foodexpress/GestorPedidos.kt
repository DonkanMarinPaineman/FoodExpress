package com.foodexpress
import kotlinx.coroutines.delay

object GestorPedidos {
    const val IVA_PORC = 19

    //CATALOGO
    fun catalogoInicial(): List<Producto> = listOf(
        Comida("Hamburguesa",8990, premium = false , tiempoPrepSeg = 180),
        Comida("Salmon Grillado", 15990, premium = true, tiempoPrepSeg = 240),
        Bebida("CocaCola", 1990, tamano = Tamano.MEDIANO, tiempoPrepSeg = 0),
        Bebida("Jugo", 2990, tamano = Tamano.GRANDE, tiempoPrepSeg = 0)
    )

    //Calculos
    fun subtotal(items: List<Producto>): Int =items.sumOf { it.precioFinal() }

    fun descuento(subtotal: Int, tipo: TipoCliente): Int =
        (subtotal * tipo.descuentoPorc) / 100

    fun iva(montoDespuesDescuento: Int): Int =
        (montoDespuesDescuento * IVA_PORC) / 100

    fun total(subtotal: Int , descuento: Int, iva: Int): Int =
        subtotal - descuento + iva

    // Simulación asíncrona del pedido (3s aprox)
    suspend fun procesarPedido(
        items: List<Producto>,
        onEstado: (EstadoPedido) -> Unit
    ) {
        try {
            // Validaciones mínimas (ejemplo)
            require(items.isNotEmpty()) { "El pedido no contiene productos." }

            onEstado(EstadoPedido.Pendiente)
            onEstado(EstadoPedido.EnPreparacion)

            // Simular preparación (3s)
            delay(3000)

            onEstado(EstadoPedido.Listo)
        } catch (e: Exception) {
            onEstado(EstadoPedido.Error(e.message ?: "Error desconocido"))
        }
    }
}