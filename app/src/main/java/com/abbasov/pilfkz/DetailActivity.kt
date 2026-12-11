package com.abbasov.pilfkz

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val product = Product(
            id = intent.getIntExtra("id", 0),
            title = intent.getStringExtra("title") ?: "",
            category = intent.getStringExtra("category") ?: "",
            price = intent.getIntExtra("price", 0),
            rating = intent.getDoubleExtra("rating", 0.0),
            imageRes = intent.getIntExtra("imageRes", android.R.drawable.ic_menu_gallery),
            description = intent.getStringExtra("description") ?: ""
        )

        findViewById<TextView>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<ImageView>(R.id.ivDetailImage).setImageResource(product.imageRes)
        findViewById<TextView>(R.id.tvDetailCategory).text = product.category
        findViewById<TextView>(R.id.tvDetailTitle).text = product.title
        findViewById<TextView>(R.id.tvDetailRating).text = "★ ${product.rating}"
        findViewById<TextView>(R.id.tvDetailPrice).text = "${product.price} ₸"
        findViewById<TextView>(R.id.tvDetailDesc).text = product.description

        findViewById<Button>(R.id.btnDetailAdd).setOnClickListener {
            CartStorage.add(product)
            Toast.makeText(this, "Добавлено в корзину", Toast.LENGTH_SHORT).show()
        }
    }
}
