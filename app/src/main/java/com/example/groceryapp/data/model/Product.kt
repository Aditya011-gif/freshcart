package com.example.groceryapp.data.model

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val imageResId: Int,
    val category: String,
    val emoji: String = "🛒",
    val weight: String = ""
)
