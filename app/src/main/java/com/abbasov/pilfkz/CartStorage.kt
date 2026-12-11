package com.abbasov.pilfkz

object CartStorage {
    val items = mutableListOf<Product>()

    fun add(product: Product) {
        items.add(product)
    }

    fun clear() {
        items.clear()
    }

    fun totalCount(): Int = items.size

    fun totalPrice(): Int = items.sumOf { it.price }
}
