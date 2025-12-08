// CartManager.kt
package com.example.nexus

object CartManager {
    private val cartItems = mutableListOf<Product>()

    // Колбэк для уведомления об изменениях
    var onChange: (() -> Unit)? = null

    fun addProduct(product: Product) {
        cartItems.add(product)
        onChange?.invoke() // Уведомляем об изменении
    }

    fun removeProduct(productId: Int) {
        cartItems.removeAll { it.id == productId }
        onChange?.invoke() // Уведомляем об изменении
    }

    fun getProducts(): List<Product> = cartItems.toList()

    fun getTotalPrice(): Double = cartItems.sumOf { it.price }

    fun getItemCount(): Int = cartItems.size

    fun clearCart() {
        cartItems.clear()
        onChange?.invoke() // Уведомляем об изменении
    }
}