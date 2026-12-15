package com.officework.ecom.domain.usecase

import com.officework.ecom.domain.repository.CatalogueRepository
import javax.inject.Inject

class GetProduct @Inject constructor(private val repository: CatalogueRepository) {
    suspend operator fun invoke(id: Int) = repository.product(id)
}
