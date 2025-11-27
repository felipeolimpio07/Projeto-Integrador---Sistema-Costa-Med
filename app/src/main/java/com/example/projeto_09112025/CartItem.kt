package com.example.projeto_09112025

data class CartItem(
    val id: Long,
    val name: String,
    val unitPrice: Double,
    var quantity: Int,
    val imageUrl: String? = null // MUDANÇA: Agora aceita o caminho da imagem como String
) {
    fun subtotal(): Double = unitPrice * quantity
}