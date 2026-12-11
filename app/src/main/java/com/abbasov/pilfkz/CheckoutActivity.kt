package com.abbasov.pilfkz

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CheckoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        val etCity = findViewById<EditText>(R.id.etCity)
        val etAddress = findViewById<EditText>(R.id.etAddress)
        val etCardNumber = findViewById<EditText>(R.id.etCardNumber)
        val etCardExpiry = findViewById<EditText>(R.id.etCardExpiry)
        val etCardCvv = findViewById<EditText>(R.id.etCardCvv)
        val tvPayAmount = findViewById<TextView>(R.id.tvPayAmount)

        setupCardNumberFormatting(etCardNumber)
        setupExpiryFormatting(etCardExpiry)

        val total = CartStorage.totalPrice()
        tvPayAmount.text = "К оплате: $total ₸"

        findViewById<TextView>(R.id.btnCheckoutBack).setOnClickListener { finish() }

        findViewById<Button>(R.id.btnPay).setOnClickListener {
            val city = etCity.text.toString().trim()
            val address = etAddress.text.toString().trim()
            val cardDigits = etCardNumber.text.toString().replace(" ", "")
            val expiry = etCardExpiry.text.toString().trim()
            val cvv = etCardCvv.text.toString().trim()

            when {
                city.isEmpty() || address.isEmpty() ->
                    Toast.makeText(this, "Укажите город и адрес доставки", Toast.LENGTH_SHORT).show()
                cardDigits.length < 16 || expiry.length < 7 || cvv.length < 3 ->
                    Toast.makeText(this, "Проверьте данные карты", Toast.LENGTH_SHORT).show()
                else -> {
                    CartStorage.clear()
                    Toast.makeText(
                        this,
                        "Оплачено $total ₸. Доставка: $city, $address",
                        Toast.LENGTH_LONG
                    ).show()
                    finish()
                }
            }
        }
    }

    private fun setupCardNumberFormatting(editText: EditText) {
        var isFormatting = false

        editText.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                if (isFormatting || s == null) return
                isFormatting = true

                val digits = s.toString().replace(" ", "")
                val formatted = digits.chunked(4).joinToString(" ")

                editText.setText(formatted)
                editText.setSelection(formatted.length)
                isFormatting = false
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    private fun setupExpiryFormatting(editText: EditText) {
        var isFormatting = false

        editText.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                if (isFormatting || s == null) return
                isFormatting = true

                val digits = s.toString().replace("/", "")
                val formatted = if (digits.length > 2) {
                    val month = digits.substring(0, 2)
                    val year = digits.substring(2)
                    "$month/$year"
                } else {
                    digits
                }

                editText.setText(formatted)
                editText.setSelection(formatted.length)
                isFormatting = false
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }
}
