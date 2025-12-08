
package com.example.nexus

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val description: String = "",
    val imageResId: Int = 0
)
