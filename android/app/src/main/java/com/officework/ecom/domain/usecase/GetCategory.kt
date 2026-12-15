package com.officework.ecom.domain.usecase

import com.officework.ecom.domain.repository.CatalogueRepository
import javax.inject.Inject

class GetCategory @Inject constructor(private val repository: CatalogueRepository) {
    suspend operator fun invoke(id: String) = repository.category(id)
}
