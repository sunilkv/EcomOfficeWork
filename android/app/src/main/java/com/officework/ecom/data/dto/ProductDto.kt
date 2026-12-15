package com.officework.ecom.data.dto

data class ProductDto(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val category: String,
    val rating: RatingDto,
    val imageUrl: String,
)
