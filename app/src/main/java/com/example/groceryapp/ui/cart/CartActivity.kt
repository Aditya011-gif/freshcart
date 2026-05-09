package com.example.groceryapp.ui.cart

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.groceryapp.databinding.ActivityCartBinding
import com.example.groceryapp.ui.checkout.CheckoutActivity
import com.example.groceryapp.viewmodel.MainViewModel

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private val viewModel: MainViewModel by viewModels()
    private lateinit var cartAdapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { finish() }

        setupRecyclerView()
        setupObservers()

        binding.btnCheckout.setOnClickListener {
            startActivity(Intent(this, CheckoutActivity::class.java))
        }
    }

    private fun setupRecyclerView() {
        cartAdapter = CartAdapter(
            onIncrease = { viewModel.increaseQuantity(it.id) },
            onDecrease = { viewModel.decreaseQuantity(it.id) }
        )
        binding.rvCartItems.adapter = cartAdapter
    }

    private fun setupObservers() {
        viewModel.cartItems.observe(this) { items ->
            cartAdapter.submitList(items)

            if (items.isEmpty()) {
                binding.tvEmptyCart.visibility = View.VISIBLE
                binding.bottomCheckoutBar.visibility = View.GONE
                binding.cardBillSummary.visibility = View.GONE
            } else {
                binding.tvEmptyCart.visibility = View.GONE
                binding.bottomCheckoutBar.visibility = View.VISIBLE
                binding.cardBillSummary.visibility = View.VISIBLE

                val total = items.sumOf { it.price * it.quantity }
                binding.tvItemTotal.text = "₹${"%.1f".format(total)}"
                binding.tvGrandTotal.text = "₹${"%.1f".format(total)}"
            }
        }
    }
}
