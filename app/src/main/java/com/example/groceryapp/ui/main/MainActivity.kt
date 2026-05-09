package com.example.groceryapp.ui.main

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.groceryapp.databinding.ActivityMainBinding
import com.example.groceryapp.ui.cart.CartActivity
import com.example.groceryapp.viewmodel.MainViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    private lateinit var productAdapter: ProductAdapter
    private lateinit var categoryAdapter: CategoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerViews()
        setupObservers()
        setupListeners()
    }

    private fun setupRecyclerViews() {
        productAdapter = ProductAdapter { product ->
            viewModel.addToCart(product)
            Toast.makeText(this, "${product.emoji} ${product.name} added!", Toast.LENGTH_SHORT).show()
        }
        binding.rvProducts.adapter = productAdapter

        categoryAdapter = CategoryAdapter { category ->
            viewModel.filterByCategory(category)
        }
        binding.rvCategories.adapter = categoryAdapter
    }

    private fun setupObservers() {
        viewModel.products.observe(this) {
            productAdapter.submitList(it)
        }

        viewModel.categories.observe(this) {
            categoryAdapter.submitList(it, viewModel.currentCategory)
        }

        viewModel.cartItems.observe(this) { items ->
            val totalQty = items.sumOf { it.quantity }
            if (totalQty > 0) {
                binding.fabCart.text = "Cart ($totalQty)"
                binding.fabCart.show()
            } else {
                binding.fabCart.text = "Cart (0)"
            }
        }
    }

    private fun setupListeners() {
        binding.fabCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                viewModel.search(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }
}
