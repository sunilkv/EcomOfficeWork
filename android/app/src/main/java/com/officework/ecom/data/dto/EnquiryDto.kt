package com.officework.ecom.data.dto

data class EnquiryDto(
    val productId: Int,
    val name: String,
    val email: String,
    val phone: String?,
    val message: String?,
)
