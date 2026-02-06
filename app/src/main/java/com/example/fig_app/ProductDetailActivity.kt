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

        // Set product image from intent
        val imageRes = intent.getIntExtra("product_image", R.drawable.img_product_sofa)
        binding.imgProduct.setImageResource(imageRes)

        binding.btnBack.setOnClickListener {
            finish()
        }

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

        binding.btnBuyNow.setOnClickListener {
            Toast.makeText(this, "Added to cart!", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, CartActivity::class.java))
        }

        binding.btnAddToBag.setOnClickListener {
            Toast.makeText(this, "Added to bag!", Toast.LENGTH_SHORT).show()
        }

        binding.btnFavorite.setOnClickListener {
            Toast.makeText(this, "Added to favorites!", Toast.LENGTH_SHORT).show()
        }

        // Tab switching
        binding.tabDescription.setOnClickListener {
            binding.tabDescription.setBackgroundResource(R.drawable.bg_tab_selected)
            binding.tabDescription.setTextColor(resources.getColor(R.color.white, null))
            binding.tabMaterials.setBackgroundColor(0)
            binding.tabMaterials.setTextColor(resources.getColor(R.color.gray_medium, null))
            binding.tabReviews.setBackgroundColor(0)
            binding.tabReviews.setTextColor(resources.getColor(R.color.gray_medium, null))
            binding.tvDescription.text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua."
        }

        binding.tabMaterials.setOnClickListener {
            binding.tabMaterials.setBackgroundResource(R.drawable.bg_tab_selected)
            binding.tabMaterials.setTextColor(resources.getColor(R.color.white, null))
            binding.tabDescription.setBackgroundColor(0)
            binding.tabDescription.setTextColor(resources.getColor(R.color.gray_medium, null))
            binding.tabReviews.setBackgroundColor(0)
            binding.tabReviews.setTextColor(resources.getColor(R.color.gray_medium, null))
            binding.tvDescription.text = "High quality cotton fabric with premium wood frame. Durable and comfortable for everyday use."
        }

        binding.tabReviews.setOnClickListener {
            binding.tabReviews.setBackgroundResource(R.drawable.bg_tab_selected)
            binding.tabReviews.setTextColor(resources.getColor(R.color.white, null))
            binding.tabDescription.setBackgroundColor(0)
            binding.tabDescription.setTextColor(resources.getColor(R.color.gray_medium, null))
            binding.tabMaterials.setBackgroundColor(0)
            binding.tabMaterials.setTextColor(resources.getColor(R.color.gray_medium, null))
            binding.tvDescription.text = "Great quality product! Exactly as described. Very comfortable and looks amazing in my living room. Highly recommended!"
        }
    }
}
