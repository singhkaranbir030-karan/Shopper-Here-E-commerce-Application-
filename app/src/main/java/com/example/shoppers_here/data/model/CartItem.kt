package com.example.shoppers_here.data.model

data class CartItem(
    val product: Product,
    val quantity: Int = 1
)
