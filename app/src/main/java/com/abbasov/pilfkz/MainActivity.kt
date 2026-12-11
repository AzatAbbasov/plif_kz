package com.abbasov.pilfkz

import android.content.Intent
import android.os.Bundle
import android.graphics.Color
import android.view.View
import android.widget.TextView
import android.widget.EditText
import android.widget.Toast
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val allProducts = listOf(
        Product(
            1,
            "Книга «Чистый код» Р. Мартин",
            "Книги", 7490, 4.9,
            R.drawable.book,
            "Практическое руководство по написанию читаемого, понятного и поддерживаемого кода на примерах реальных проектов."
        ),
        Product(
            2,
            "Беспроводные наушники TWS",
            "Электроника", 12990, 4.7,
            R.drawable.headphones,
            "Bluetooth 5.3, до 24 часов работы с зарядным кейсом, встроенный микрофон и защита от влаги IPX4."
        ),
        Product(
            3,
            "Термокружка 500 мл",
            "Дом и кухня", 4500, 4.8,
            R.drawable.thermos,
            "Двойные стенки из нержавеющей стали. Сохраняет напиток горячим до 6 часов и холодным до 12 часов."
        ),
        Product(
            4,
            "Рюкзак для ноутбука 15.6\"",
            "Аксессуары", 15200, 4.6,
            R.drawable.backpack,
            "Влагозащитная ткань, мягкое отделение для ноутбука до 15.6 дюймов и ортопедическая спинка."
        ),
        Product(
            5,
            "Ежедневник недатированный А5",
            "Канцтовары", 2300, 4.9,
            R.drawable.notebook,
            "Твердая обложка, 160 листов кремовой бумаги плотностью 80 г/м², закладка-ляссе."
        ),
        Product(
            6,
            "Сетевое зарядное устройство Type-C 30W",
            "Электроника", 5990, 4.8,
            R.drawable.charger,
            "Быстрая зарядка, компактный корпус и защита от перегрева и скачков напряжения."
        )
    )

    private lateinit var tvCartInfo: TextView
    private var selectedCategory: String = "Все"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showMainScreen()
    }

    private fun showMainScreen() {
        window.statusBarColor = Color.WHITE
        window.navigationBarColor = Color.WHITE
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR or
                    View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR

        setContentView(R.layout.activity_main)

        tvCartInfo = findViewById(R.id.tvCartInfo)
        val etSearch = findViewById<EditText>(R.id.etSearch)
        val rvProducts = findViewById<RecyclerView>(R.id.rvProducts)

        tvCartInfo.enablePressMotion()

        tvCartInfo.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
        val btnAbout = findViewById<TextView>(R.id.btnAbout)
        btnAbout.enablePressMotion()
        btnAbout.setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }

        val adapter = ProductAdapter(
            items = allProducts,
            showAddButton = true,

            onItemClick = { product ->
                val intent = Intent(this, DetailActivity::class.java).apply {
                    putExtra("id", product.id)
                    putExtra("title", product.title)
                    putExtra("category", product.category)
                    putExtra("price", product.price)
                    putExtra("rating", product.rating)
                    putExtra("imageRes", product.imageRes)
                    putExtra("description", product.description)
                }

                startActivity(intent)
            },

            onAddClick = { product ->
                CartStorage.add(product)
                updateCartHeader()

                Toast.makeText(
                    this,
                    "Добавлено: ${product.title}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        )

        rvProducts.layoutManager = GridLayoutManager(this, 2)
        rvProducts.adapter = adapter

        fun applyFilter() {
            val query = etSearch.text.toString().trim().lowercase()

            val filtered = allProducts.filter { product ->
                val matchesCategory = selectedCategory == "Все" ||
                        product.category.equals(selectedCategory, ignoreCase = true)
                val matchesQuery = query.isEmpty() ||
                        product.title.lowercase().contains(query) ||
                        product.category.lowercase().contains(query)
                matchesCategory && matchesQuery
            }

            adapter.updateList(filtered)
        }

        val categoryButtons = listOf(
            findViewById<TextView>(R.id.btnCatAll) to "Все",
            findViewById<TextView>(R.id.btnCatElectronics) to "Электроника",
            findViewById<TextView>(R.id.btnCatBooks) to "Книги",
            findViewById<TextView>(R.id.btnCatHome) to "Дом и кухня",
            findViewById<TextView>(R.id.btnCatAccessories) to "Аксессуары",
            findViewById<TextView>(R.id.btnCatStationery) to "Канцтовары"
        )

        fun updateCategoryStyles() {
            val activeTextColor = ContextCompat.getColor(this, R.color.white)
            val inactiveTextColor = ContextCompat.getColor(this, R.color.text_dark)

            categoryButtons.forEach { (button, categoryName) ->
                val isSelected = selectedCategory == categoryName
                button.setBackgroundResource(
                    if (isSelected) R.drawable.bg_category_active
                    else R.drawable.bg_category_inactive
                )
                button.setTextColor(if (isSelected) activeTextColor else inactiveTextColor)
            }
        }

        categoryButtons.forEach { (button, categoryName) ->
            button.enablePressMotion()
            button.setOnClickListener {
                selectedCategory = categoryName
                updateCategoryStyles()
                applyFilter()
            }
        }

        updateCategoryStyles()

        etSearch.addTextChangedListener(object : TextWatcher {

            override fun afterTextChanged(s: Editable?) {
                applyFilter()
            }

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {}
        })

        updateCartHeader()
    }

    override fun onResume() {
        super.onResume()

        if (::tvCartInfo.isInitialized) {
            updateCartHeader()
        }
    }

    private fun updateCartHeader() {
        tvCartInfo.text =
            "Корзина: ${CartStorage.totalCount()} (${CartStorage.totalPrice()} ₸)"
    }
}
