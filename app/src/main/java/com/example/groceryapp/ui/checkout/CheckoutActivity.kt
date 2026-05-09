package com.example.groceryapp.ui.checkout

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.groceryapp.databinding.ActivityCheckoutBinding
import com.example.groceryapp.ui.success.OrderSuccessActivity
import com.example.groceryapp.viewmodel.MainViewModel

class CheckoutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCheckoutBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCheckoutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { finish() }

        binding.btnPlaceOrder.setOnClickListener {
            val address = binding.etAddress.editText?.text.toString()
            if (address.trim().isEmpty()) {
                binding.etAddress.error = "Please enter delivery address"
                return@setOnClickListener
            }

            // Clear the cart on successful order
            viewModel.clearCart()

            val intent = Intent(this, OrderSuccessActivity::class.java)
            startActivity(intent)
            finishAffinity() // Clear all previous activities
        }
    }
}
