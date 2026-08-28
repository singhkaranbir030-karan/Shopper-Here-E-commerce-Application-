package com.example.shoppers_here.data.model

import com.google.gson.annotations.SerializedName

data class ProductResponse(
    val products: List<Product>,
    val total: Int,
    val skip: Int,
    val limit: Int
)

data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val discountPercentage: Double,
    val rating: Double,
    val stock: Int,
    val brand: String?,
    val category: String,
    @SerializedName("thumbnail")
    val image: String,
    val images: List<String>
)
