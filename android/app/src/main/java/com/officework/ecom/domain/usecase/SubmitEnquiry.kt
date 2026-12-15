package com.officework.ecom.domain.usecase

import com.officework.ecom.domain.model.*
import com.officework.ecom.domain.repository.EnquiryRepository
import javax.inject.Inject

class SubmitEnquiry @Inject constructor(private val repo: EnquiryRepository) {
    fun errors(f: Enquiry) = buildMap {
        if (f.name.trim().length !in 2..100) put("Name", "Enter 2–100 characters")
        if (!Regex("""[^@\s]+@[^@\s.]+(?:\.[^@\s.]+)+""").matches(f.email.trim()))
            put("Email", "Enter a valid email address")
        if (
            f.phone.isNotBlank() &&
                !Regex("""[+]?\d{7,15}""").matches(f.phone.filterNot { it in " ()-." })
        )
            put("Phone", "Enter 7–15 digits")
        if (f.message.length > 1000) put("Message", "Maximum 1,000 characters")
    }

    suspend operator fun invoke(f: Enquiry) {
        require(errors(f).isEmpty())
        repo.send(f.copy(name = f.name.trim(), email = f.email.trim(), phone = f.phone.trim()))
    }
}
