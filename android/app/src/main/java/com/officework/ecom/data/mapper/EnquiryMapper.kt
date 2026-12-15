package com.officework.ecom.data.mapper

import com.officework.ecom.data.dto.EnquiryDto
import com.officework.ecom.domain.model.Enquiry
import javax.inject.Inject

class EnquiryMapper @Inject constructor() {
    fun toDto(form: Enquiry) = with(form) {
        EnquiryDto(productId, name, email, phone.takeIf { it.isNotBlank() }, message.takeIf { it.isNotBlank() })
    }
}
