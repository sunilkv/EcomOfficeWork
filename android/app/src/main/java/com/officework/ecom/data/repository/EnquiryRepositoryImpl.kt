package com.officework.ecom.data.repository

import com.officework.ecom.data.api.AisleApi
import com.officework.ecom.data.mapper.EnquiryMapper
import com.officework.ecom.domain.repository.EnquiryRepository
import com.officework.ecom.domain.model.Enquiry
import javax.inject.Inject

class EnquiryRepositoryImpl @Inject constructor(
    private val api: AisleApi,
    private val mapper: EnquiryMapper,
) : EnquiryRepository {
    override suspend fun send(form: Enquiry) {
        check(api.send(mapper.toDto(form)).status == "accepted")
    }
}
