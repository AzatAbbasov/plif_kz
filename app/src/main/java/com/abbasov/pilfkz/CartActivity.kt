package com.abbasov.pilfkz

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.content.Intent

class CartActivity : AppCompatActivity() {

    private lateinit var adapter: ProductAdapter
    private lateinit var tvCartTotal: TextView
    private lateinit var tvEmptyCart: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        tvCartTotal = findViewById(R.id.tvCartTotal)
        tvEmptyCart = findViewById(R.id.tvEmptyCart)
        val rvCart = findViewById<RecyclerView>(R.id.rvCart)

        adapter = ProductAdapter(
            items = CartStorage.items.toList(),
            showAddButton = false,
            onItemClick = {}
        )

        rvCart.layoutManager = LinearLayoutManager(this)
        rvCart.adapter = adapter

        findViewById<TextView>(R.id.btnCartBack).setOnClickListener { finish() }

        findViewById<TextView>(R.id.btnClearCart).setOnClickListener {
            CartStorage.clear()
            refreshCart()
        }

        findViewById<Button>(R.id.btnOrder).setOnClickListener {
            if (CartStorage.items.isEmpty()) {
                Toast.makeText(this, "Корзина пуста", Toast.LENGTH_SHORT).show()
            } else {
                startActivity(Intent(this, CheckoutActivity::class.java))
            }
        }

        refreshCart()
    }

    override fun onResume() {
        super.onResume()
        refreshCart()
    }


    private fun refreshCart() {
        adapter.updateList(CartStorage.items.toList())
        tvCartTotal.text = "Итого: ${CartStorage.totalPrice()} ₸"
        tvEmptyCart.visibility = if (CartStorage.items.isEmpty()) View.VISIBLE else View.GONE
    }
}
