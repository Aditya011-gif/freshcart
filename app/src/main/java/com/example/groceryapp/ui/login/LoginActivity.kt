package com.example.groceryapp.ui.login

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.WindowManager
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import com.example.groceryapp.databinding.ActivityLoginBinding
import com.example.groceryapp.ui.main.MainActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Check if already logged in
        val sharedPrefs = getSharedPreferences("app_prefs", MODE_PRIVATE)
        if (sharedPrefs.getBoolean("is_logged_in", false)) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            return
        }

        // Edge-to-edge for immersive gradient header
        WindowCompat.setDecorFitsSystemWindows(window, false)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            window.statusBarColor = android.graphics.Color.TRANSPARENT
        }

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val phone = binding.etPhone.editText?.text.toString()
            val otp = binding.etOtp.editText?.text.toString()

            if (phone.length < 10) {
                binding.etPhone.error = "Enter valid mobile number"
                return@setOnClickListener
            } else {
                binding.etPhone.error = null
            }

            if (otp != "1234") {
                binding.etOtp.error = "Invalid OTP. Use 1234"
                return@setOnClickListener
            } else {
                binding.etOtp.error = null
            }

            // Fake login success
            sharedPrefs.edit().putBoolean("is_logged_in", true).apply()

            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
