package com.example.fig_app

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.fig_app.databinding.ItemCartBinding

class CartAdapter(
    private val items: MutableList<CartItem>,
    private val onQuantityChanged: () -> Unit,
    private val onItemDeleted: (Int) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    // Map product names to their drawable resources
    private val imageMap = mapOf(
        "Sitron Sofa" to R.drawable.cart_sofa,
        "Shark Watch" to R.drawable.cart_watch_shark,
        "Vintage Watch" to R.drawable.cart_watch_vintage,
        "Calleen Bag" to R.drawable.cart_calleen,
        "Sony Phone" to R.drawable.cart_sony
    )

    inner class CartViewHolder(val binding: ItemCartBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = ItemCartBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvName.text = item.name
        holder.binding.tvPrice.text = "$ ${item.price}"
        holder.binding.tvQuantity.text = item.quantity.toString()

        // Set product image
        val imageRes = imageMap[item.name] ?: R.drawable.cart_sofa
        holder.binding.ivProduct.setImageResource(imageRes)

        holder.binding.btnPlus.setOnClickListener {
            item.quantity++
            holder.binding.tvQuantity.text = item.quantity.toString()
            onQuantityChanged()
        }

        holder.binding.btnMinus.setOnClickListener {
            if (item.quantity > 1) {
                item.quantity--
                holder.binding.tvQuantity.text = item.quantity.toString()
                onQuantityChanged()
            }
        }

        holder.binding.btnDelete.setOnClickListener {
            val pos = holder.adapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                onItemDeleted(pos)
            }
        }
    }

    override fun getItemCount(): Int = items.size
}
