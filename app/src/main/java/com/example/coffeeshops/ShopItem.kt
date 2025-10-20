package com.example.coffeeshops

data class ShopItem(
    val name: String,
    val imageResId: Int,
    val address: String,
    var rating: Float = 0f
) {
}