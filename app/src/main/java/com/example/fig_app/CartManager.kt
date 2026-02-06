package com.example.fig_app

data class CartItem(
    val name: String,
    val price: Int,
    var quantity: Int
)

object CartManager {
    val items = mutableListOf<CartItem>()

    init {
        // Pre-populate with sample items from the Figma design
        items.add(CartItem("Sitron Sofa", 510, 2))
        items.add(CartItem("Shark Watch", 300, 1))
        items.add(CartItem("Calleen Bag", 250, 1))
    }

    fun addItem(item: CartItem) {
        val existing = items.find { it.name == item.name }
        if (existing != null) {
            existing.quantity += item.quantity
        } else {
            items.add(item)
        }
    }

    fun removeItem(position: Int) {
        if (position in items.indices) {
            items.removeAt(position)
        }
    }

    fun getTotal(): Int {
        return items.sumOf { it.price * it.quantity }
    }
}
