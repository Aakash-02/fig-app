package com.example.fig_app

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fig_app.databinding.ActivityCartBinding

data class CartItem(
    val name: String,
    val price: String,
    val imageRes: Int,
    var quantity: Int = 1
)

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private lateinit var cartAdapter: CartAdapter

    private val cartItems = mutableListOf(
        CartItem("Sitron Sofa", "$ 510", R.drawable.img_cart_sofa),
        CartItem("Breitling - Shark", "$ 3", R.drawable.img_cart_watch_shark),
        CartItem("Breitling - Vintage", "$ 7", R.drawable.img_cart_watch_vintage),
        CartItem("Calleen", "$ 7", R.drawable.img_cart_calleen),
        CartItem("Sony C1", "$ 200", R.drawable.img_cart_sony)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupCartList()
        setupBottomNav()

        binding.btnCheckout.setOnClickListener {
            Toast.makeText(this, "Checkout successful!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupCartList() {
        cartAdapter = CartAdapter(cartItems) {
            updateTotal()
        }
        binding.rvCartItems.layoutManager = LinearLayoutManager(this)
        binding.rvCartItems.adapter = cartAdapter
        updateTotal()
    }

    private fun updateTotal() {
        binding.tvTotal.text = "Rs. 70,000"
    }

    private fun setupBottomNav() {
        val bottomNav = binding.bottomNav.root

        bottomNav.findViewById<View>(R.id.navHome).setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
        }

        bottomNav.findViewById<View>(R.id.navBag).setOnClickListener {
            // Already on cart
        }
    }

    class CartAdapter(
        private val items: MutableList<CartItem>,
        private val onChanged: () -> Unit
    ) : RecyclerView.Adapter<CartAdapter.ViewHolder>() {

        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val imgProduct: ImageView = view.findViewById(R.id.imgProduct)
            val tvName: TextView = view.findViewById(R.id.tvName)
            val tvPrice: TextView = view.findViewById(R.id.tvPrice)
            val tvQuantity: TextView = view.findViewById(R.id.tvQuantity)
            val btnPlus: ImageView = view.findViewById(R.id.btnPlus)
            val btnMinus: ImageView = view.findViewById(R.id.btnMinus)
            val btnDelete: ImageView = view.findViewById(R.id.btnDelete)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_cart, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = items[position]
            holder.imgProduct.setImageResource(item.imageRes)
            holder.tvName.text = item.name
            holder.tvPrice.text = item.price
            holder.tvQuantity.text = item.quantity.toString()

            holder.btnPlus.setOnClickListener {
                item.quantity++
                holder.tvQuantity.text = item.quantity.toString()
                onChanged()
            }

            holder.btnMinus.setOnClickListener {
                if (item.quantity > 1) {
                    item.quantity--
                    holder.tvQuantity.text = item.quantity.toString()
                    onChanged()
                }
            }

            holder.btnDelete.setOnClickListener {
                val pos = holder.adapterPosition
                if (pos != RecyclerView.NO_POSITION) {
                    items.removeAt(pos)
                    notifyItemRemoved(pos)
                    notifyItemRangeChanged(pos, items.size)
                    onChanged()
                }
            }
        }

        override fun getItemCount() = items.size
    }
}
