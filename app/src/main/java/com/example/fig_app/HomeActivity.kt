package com.example.fig_app

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.fig_app.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Product clicks - navigate to product detail
        binding.product1.setOnClickListener {
            navigateToProduct("Sitron Sofa", "510")
        }

        binding.product2.setOnClickListener {
            navigateToProduct("Shark Watch", "300")
        }

        binding.product3.setOnClickListener {
            navigateToProduct("HP Computer", "1200")
        }

        binding.product4.setOnClickListener {
            navigateToProduct("Sony Phone", "800")
        }

        // Bottom navigation
        binding.navBag.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        // Other nav items are placeholders (current screen is Home)
        binding.navHome.setOnClickListener { /* Already on Home */ }
        binding.navHeart.setOnClickListener { /* Wishlist placeholder */ }
        binding.navProfile.setOnClickListener { /* Profile placeholder */ }
        binding.navSettings.setOnClickListener { /* Settings placeholder */ }
    }

    private fun navigateToProduct(name: String, price: String) {
        val intent = Intent(this, ProductDetailActivity::class.java)
        intent.putExtra("product_name", name)
        intent.putExtra("product_price", price)
        startActivity(intent)
    }
}
