package com.example.projeto_09112025

object CartManager {

    private val items = mutableListOf<CartItem>()

    fun addItem(
        id: Long,
        name: String,
        unitPrice: Double,
        quantity: Int,
        imageUrl: String? = null // MUDANÇA: Recebe o caminho da imagem
    ) {
        if (quantity <= 0) return

        val existing = items.firstOrNull { it.id == id }

        if (existing != null) {
            existing.quantity += quantity
        } else {
            items.add(
                CartItem(
                    id = id,
                    name = name,
                    unitPrice = unitPrice,
                    quantity = quantity,
                    imageUrl = imageUrl // Passa o caminho para a classe CartItem
                )
            )
        }
    }

    fun getItems(): MutableList<CartItem> = items

    fun clear() {
        items.clear()
    }

    fun totalItemsQuantity(): Int = items.sumOf { it.quantity }

    fun totalAmount(): Double = items.sumOf { it.subtotal() }
}