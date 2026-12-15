package com.officework.ecom.domain.model

data class Enquiry(
    val productId: Int,
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val message: String = "",
)
