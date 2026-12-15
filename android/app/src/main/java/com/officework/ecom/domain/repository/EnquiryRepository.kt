package com.officework.ecom.domain.repository

import com.officework.ecom.domain.model.*

fun interface EnquiryRepository {
    suspend fun send(form: Enquiry)
}
