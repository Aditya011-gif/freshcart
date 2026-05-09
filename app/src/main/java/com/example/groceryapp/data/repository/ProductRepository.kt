package com.example.groceryapp.data.repository

import com.example.groceryapp.R
import com.example.groceryapp.data.model.Product

class ProductRepository {
    // Fake data with emojis and weights
    fun getProducts(): List<Product> {
        return listOf(
            Product(1, "Fresh Apple", 120.0, R.drawable.ic_launcher_foreground, "Fruits", "🍎", "1 kg"),
            Product(2, "Banana", 60.0, R.drawable.ic_launcher_foreground, "Fruits", "🍌", "1 dozen"),
            Product(3, "Amul Milk", 66.0, R.drawable.ic_launcher_foreground, "Dairy", "🥛", "1 litre"),
            Product(4, "Bread", 40.0, R.drawable.ic_launcher_foreground, "Bakery", "🍞", "400 gm"),
            Product(5, "Eggs", 45.0, R.drawable.ic_launcher_foreground, "Dairy", "🥚", "6 pcs"),
            Product(6, "Potato", 30.0, R.drawable.ic_launcher_foreground, "Vegetables", "🥔", "1 kg"),
            Product(7, "Onion", 40.0, R.drawable.ic_launcher_foreground, "Vegetables", "🧅", "1 kg"),
            Product(8, "Tomato", 50.0, R.drawable.ic_launcher_foreground, "Vegetables", "🍅", "1 kg"),
            Product(9, "Atta", 220.0, R.drawable.ic_launcher_foreground, "Pantry", "🌾", "5 kg"),
            Product(10, "Rice", 80.0, R.drawable.ic_launcher_foreground, "Pantry", "🍚", "1 kg"),
            Product(11, "Orange", 90.0, R.drawable.ic_launcher_foreground, "Fruits", "🍊", "1 kg"),
            Product(12, "Grapes", 110.0, R.drawable.ic_launcher_foreground, "Fruits", "🍇", "500 gm"),
            Product(13, "Carrot", 35.0, R.drawable.ic_launcher_foreground, "Vegetables", "🥕", "500 gm"),
            Product(14, "Cheese", 95.0, R.drawable.ic_launcher_foreground, "Dairy", "🧀", "200 gm"),
            Product(15, "Butter", 55.0, R.drawable.ic_launcher_foreground, "Dairy", "🧈", "100 gm"),
            Product(16, "Cake", 180.0, R.drawable.ic_launcher_foreground, "Bakery", "🎂", "500 gm")
        )
    }

    fun getCategories(): List<String> {
        return listOf("All", "Fruits", "Vegetables", "Dairy", "Bakery", "Pantry")
    }
}
