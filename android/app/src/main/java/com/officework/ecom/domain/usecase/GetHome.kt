package com.officework.ecom.domain.usecase

import com.officework.ecom.domain.repository.CatalogueRepository
import javax.inject.Inject

class GetHome @Inject constructor(private val repository: CatalogueRepository) {
    suspend operator fun invoke() = repository.home()
}
