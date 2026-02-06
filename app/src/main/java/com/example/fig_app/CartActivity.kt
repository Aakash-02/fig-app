package com.example.fig_app

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fig_app.databinding.ActivityCartBinding
import java.text.NumberFormat
import java.util.Locale

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private lateinit var adapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        updateTotal()

        // Bottom navigation
        binding.navHome.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }

        binding.navBag.setOnClickListener { /* Already on Cart */ }
        binding.navHeart.setOnClickListener { /* Wishlist placeholder */ }
        binding.navProfile.setOnClickListener { /* Profile placeholder */ }
        binding.navSettings.setOnClickListener { /* Settings placeholder */ }

        // Checkout
        binding.btnCheckout.setOnClickListener {
            Toast.makeText(this, "Checkout successful!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupRecyclerView() {
        adapter = CartAdapter(
            CartManager.items,
            onQuantityChanged = { updateTotal() },
            onItemDeleted = { position ->
                CartManager.removeItem(position)
                adapter.notifyItemRemoved(position)
                adapter.notifyItemRangeChanged(position, CartManager.items.size)
                updateTotal()
            }
        )
        binding.rvCartItems.layoutManager = LinearLayoutManager(this)
        binding.rvCartItems.adapter = adapter
    }

    private fun updateTotal() {
        val total = CartManager.getTotal()
        val formatter = NumberFormat.getNumberInstance(Locale.US)
        binding.tvTotal.text = "Rs. ${formatter.format(total)}"
    }
}
