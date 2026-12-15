package com.officework.ecom.domain.model

data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val category: String,
    val stars: Double,
    val reviews: Int,
    val image: String,
)
