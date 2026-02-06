package com.example.fig_app

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.fig_app.databinding.ActivityProductDetailBinding

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductDetailBinding
    private var quantity = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get product info from intent
        val productName = intent.getStringExtra("product_name") ?: "Sitron Sofa"
        val productPrice = intent.getStringExtra("product_price") ?: "510"

        binding.tvProductName.text = productName
        binding.tvPrice.text = "$ $productPrice"

        // Back button
        binding.btnBack.setOnClickListener {
            finish()
        }

        // Quantity controls
        binding.btnPlus.setOnClickListener {
            quantity++
            binding.tvQuantity.text = quantity.toString()
        }

        binding.btnMinus.setOnClickListener {
            if (quantity > 1) {
                quantity--
                binding.tvQuantity.text = quantity.toString()
            }
        }

        // Buy Now
        binding.btnBuyNow.setOnClickListener {
            Toast.makeText(this, "Order placed for $productName!", Toast.LENGTH_SHORT).show()
        }

        // Add to bag
        binding.btnAddToBag.setOnClickListener {
            CartManager.addItem(
                CartItem(productName, productPrice.toIntOrNull() ?: 0, quantity)
            )
            Toast.makeText(this, "$productName added to bag", Toast.LENGTH_SHORT).show()
        }

        // Wishlist
        binding.btnWishlist.setOnClickListener {
            Toast.makeText(this, "$productName added to wishlist", Toast.LENGTH_SHORT).show()
        }
    }
}
