package com.example.groceryapp.data.repository

import androidx.lifecycle.LiveData
import com.example.groceryapp.data.local.CartDao
import com.example.groceryapp.data.local.CartItem

class CartRepository(private val cartDao: CartDao) {
    val cartItems: LiveData<List<CartItem>> = cartDao.getCartItems()

    suspend fun addToCart(item: CartItem) {
        val existingItem = cartDao.getCartItemById(item.id)
        if (existingItem != null) {
            existingItem.quantity += 1
            cartDao.insertOrUpdate(existingItem)
        } else {
            cartDao.insertOrUpdate(item.apply { quantity = 1 })
        }
    }

    suspend fun decreaseQuantity(productId: Int) {
        val existingItem = cartDao.getCartItemById(productId)
        if (existingItem != null) {
            if (existingItem.quantity > 1) {
                existingItem.quantity -= 1
                cartDao.insertOrUpdate(existingItem)
            } else {
                cartDao.deleteById(productId)
            }
        }
    }

    suspend fun increaseQuantity(productId: Int) {
        val existingItem = cartDao.getCartItemById(productId)
        if (existingItem != null) {
            existingItem.quantity += 1
            cartDao.insertOrUpdate(existingItem)
        }
    }

    suspend fun removeFromCart(productId: Int) {
        cartDao.deleteById(productId)
    }

    suspend fun clearCart() {
        cartDao.clearCart()
    }
}
