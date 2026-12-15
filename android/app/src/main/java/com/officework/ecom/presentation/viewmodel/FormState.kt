package com.officework.ecom.presentation.viewmodel

import com.officework.ecom.domain.model.Enquiry

data class FormState(
    val draft: Enquiry,
    val errors: Map<String, String> = emptyMap(),
    val sending: Boolean = false,
    val done: Boolean = false,
    val failure: String? = null,
)
