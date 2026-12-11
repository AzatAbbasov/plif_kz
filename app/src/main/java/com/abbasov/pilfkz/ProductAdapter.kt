package com.abbasov.pilfkz

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProductAdapter(
    private var items: List<Product>,
    private val showAddButton: Boolean = true,
    private val onItemClick: (Product) -> Unit,
    private val onAddClick: (Product) -> Unit = {}
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivProduct: ImageView = view.findViewById(R.id.ivProduct)
        val tvCategory: TextView = view.findViewById(R.id.tvCategory)
        val tvTitle: TextView = view.findViewById(R.id.tvTitle)
        val tvRating: TextView = view.findViewById(R.id.tvRating)
        val tvPrice: TextView = view.findViewById(R.id.tvPrice)
        val btnAdd: Button = view.findViewById(R.id.btnAddToCart)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = items[position]
        holder.ivProduct.setImageResource(product.imageRes)
        holder.tvCategory.text = product.category
        holder.tvTitle.text = product.title
        holder.tvRating.text = "★ ${product.rating}"
        holder.tvPrice.text = "${product.price} ₸"

        holder.itemView.setOnClickListener { onItemClick(product) }

        if (showAddButton) {
            holder.btnAdd.visibility = View.VISIBLE
            holder.btnAdd.setOnClickListener { onAddClick(product) }
        } else {
            holder.btnAdd.visibility = View.GONE
        }
    }

    override fun getItemCount(): Int = items.size

    fun updateList(newList: List<Product>) {
        items = newList
        notifyDataSetChanged()
    }
}
