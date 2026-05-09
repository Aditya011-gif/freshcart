package com.example.groceryapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class CartItem(
    @PrimaryKey val id: Int,
    val name: String,
    val price: Double,
    val imageResId: Int,
    var quantity: Int,
    val emoji: String = "🛒"
)
