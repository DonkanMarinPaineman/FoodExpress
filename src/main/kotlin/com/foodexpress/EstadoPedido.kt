package com.foodexpress

sealed class EstadoPedido {
    data object Pendiente : EstadoPedido()
    data object EnPreparacion : EstadoPedido()
    data object Listo : EstadoPedido()
    data class Error(val mensaje: String) : EstadoPedido()
}