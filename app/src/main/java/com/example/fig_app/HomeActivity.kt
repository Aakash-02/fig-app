package com.example.fig_app

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fig_app.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    private val popularImages = listOf(
        R.drawable.img_popular1,
        R.drawable.img_popular2,
        R.drawable.img_popular3,
        R.drawable.img_popular4,
        R.drawable.img_popular5,
        R.drawable.img_popular6,
        R.drawable.img_popular7,
        R.drawable.img_popular8
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupPopularGrid()
        setupBottomNav()
    }

    private fun setupPopularGrid() {
        binding.rvPopular.layoutManager = GridLayoutManager(this, 2)
        binding.rvPopular.adapter = PopularAdapter(popularImages) { position ->
            val intent = Intent(this, ProductDetailActivity::class.java)
            intent.putExtra("product_image", popularImages[position])
            startActivity(intent)
        }
    }

    private fun setupBottomNav() {
        val bottomNav = binding.bottomNav.root

        bottomNav.findViewById<View>(R.id.navHome).setOnClickListener {
            // Already on home
        }

        bottomNav.findViewById<View>(R.id.navBag).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
    }

    class PopularAdapter(
        private val images: List<Int>,
        private val onClick: (Int) -> Unit
    ) : RecyclerView.Adapter<PopularAdapter.ViewHolder>() {

        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val imgProduct: ImageView = view.findViewById(R.id.imgProduct)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_popular, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            holder.imgProduct.setImageResource(images[position])
            holder.itemView.setOnClickListener { onClick(position) }
        }

        override fun getItemCount() = images.size
    }
}
