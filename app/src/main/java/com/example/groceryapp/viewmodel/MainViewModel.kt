package com.example.groceryapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.groceryapp.data.local.AppDatabase
import com.example.groceryapp.data.local.CartItem
import com.example.groceryapp.data.model.Product
import com.example.groceryapp.data.repository.CartRepository
import com.example.groceryapp.data.repository.ProductRepository
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val productRepository = ProductRepository()
    private val cartRepository: CartRepository

    val cartItems: LiveData<List<CartItem>>
    
    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> get() = _products

    private val _categories = MutableLiveData<List<String>>()
    val categories: LiveData<List<String>> get() = _categories

    var currentCategory = "All"
    var currentQuery = ""

    init {
        val cartDao = AppDatabase.getDatabase(application).cartDao()
        cartRepository = CartRepository(cartDao)
        cartItems = cartRepository.cartItems

        _categories.value = productRepository.getCategories()
        loadProducts()
    }

    private fun loadProducts() {
        var list = productRepository.getProducts()
        if (currentCategory != "All") {
            list = list.filter { it.category == currentCategory }
        }
        if (currentQuery.isNotBlank()) {
            list = list.filter { it.name.contains(currentQuery, ignoreCase = true) }
        }
        _products.value = list
    }

    fun filterByCategory(category: String) {
        currentCategory = category
        loadProducts()
    }

    fun search(query: String) {
        currentQuery = query
        loadProducts()
    }

    fun addToCart(product: Product) {
        viewModelScope.launch {
            val cartItem = CartItem(
                id = product.id,
                name = product.name,
                price = product.price,
                imageResId = product.imageResId,
                quantity = 1,
                emoji = product.emoji
            )
            cartRepository.addToCart(cartItem)
        }
    }

    fun increaseQuantity(productId: Int) {
        viewModelScope.launch {
            cartRepository.increaseQuantity(productId)
        }
    }

    fun decreaseQuantity(productId: Int) {
        viewModelScope.launch {
            cartRepository.decreaseQuantity(productId)
        }
    }

    fun removeFromCart(productId: Int) {
        viewModelScope.launch {
            cartRepository.removeFromCart(productId)
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            cartRepository.clearCart()
        }
    }
}
